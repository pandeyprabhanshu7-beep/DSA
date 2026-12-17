import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/** Dependency-free Java 17 contracts for bounded, scoped conversation memory. */
public final class ChatMemoryBoundaryContracts {
    record Principal(String subject, Set<String> tenants) {
        Principal {
            requireText(subject, "subject");
            tenants = Set.copyOf(tenants);
            if (tenants.isEmpty() || tenants.stream().anyMatch(ChatMemoryBoundaryContracts::blank)) {
                throw new IllegalArgumentException("principal needs verified tenant membership");
            }
        }
    }

    record ConversationKey(String tenant, String owner, String conversation) {
        ConversationKey {
            requireText(tenant, "tenant");
            requireText(owner, "owner");
            requireText(conversation, "conversation");
        }
    }

    record Message(String role, String content) {
        Message {
            if (!Set.of("user", "assistant").contains(role) || blank(content)) {
                throw new IllegalArgumentException("complete user/assistant message required");
            }
        }
    }

    record Turn(Message user, Message assistant) {
        Turn {
            if (!"user".equals(user.role()) || !"assistant".equals(assistant.role())) {
                throw new IllegalArgumentException("turn must be one complete user/assistant pair");
            }
        }
    }

    record Reservation(ConversationKey key, String operationId, long expectedVersion,
                       String userText, List<Message> candidateContext) {
        Reservation {
            requireText(operationId, "operationId");
            requireText(userText, "userText");
            candidateContext = List.copyOf(candidateContext);
        }
    }

    record Start(Reservation reservation, String replayAnswer) {
        Start {
            if ((reservation == null) == (replayAnswer == null)) {
                throw new IllegalArgumentException("start is exactly one of reserved or replayed");
            }
        }
        boolean replayed() { return replayAnswer != null; }
    }

    record Outcome(String userText, String answer) {
        Outcome {
            requireText(userText, "userText");
            requireText(answer, "answer");
        }
    }

    static final class Session {
        long version;
        List<Turn> turns = List.of();
        Reservation pending;
        final LinkedHashMap<String, Outcome> completed = new LinkedHashMap<>();
    }

    static final class Store {
        private final int maxSessions;
        private final int maxTurns;
        private final Map<ConversationKey, Session> sessions = new HashMap<>();

        Store(int maxSessions, int maxTurns) {
            if (maxSessions < 1 || maxTurns < 1) {
                throw new IllegalArgumentException("positive limits required");
            }
            this.maxSessions = maxSessions;
            this.maxTurns = maxTurns;
        }

        synchronized Start begin(ConversationKey key, String operationId, String userText) {
            requireText(operationId, "operationId");
            requireText(userText, "userText");
            Session session = sessions.get(key);
            if (session != null && session.completed.containsKey(operationId)) {
                Outcome outcome = session.completed.get(operationId);
                requireSameBody(operationId, outcome.userText(), userText);
                return new Start(null, outcome.answer());
            }
            if (session != null && session.pending != null) {
                if (session.pending.operationId().equals(operationId)) {
                    requireSameBody(operationId, session.pending.userText(), userText);
                    return new Start(session.pending, null);
                }
                throw new IllegalStateException("conversation already has an in-flight turn");
            }
            if (session == null) {
                if (sessions.size() >= maxSessions) {
                    throw new IllegalStateException("session capacity reached");
                }
                session = new Session();
                sessions.put(key, session);
            }

            List<Message> context = new ArrayList<>();
            int first = Math.max(0, session.turns.size() - (maxTurns - 1));
            for (int i = first; i < session.turns.size(); i++) {
                context.add(session.turns.get(i).user());
                context.add(session.turns.get(i).assistant());
            }
            context.add(new Message("user", userText));
            Reservation reservation = new Reservation(
                    key, operationId, session.version, userText, context);
            session.pending = reservation;
            return new Start(reservation, null);
        }

        synchronized String complete(Reservation reservation, String answer) {
            requireText(answer, "answer");
            Session session = sessions.get(reservation.key());
            requireCurrent(session, reservation);

            List<Turn> next = new ArrayList<>(session.turns);
            next.add(new Turn(new Message("user", reservation.userText()),
                    new Message("assistant", answer)));
            while (next.size() > maxTurns) next.remove(0);
            session.turns = List.copyOf(next);
            session.version++;
            session.pending = null;
            session.completed.put(reservation.operationId(),
                    new Outcome(reservation.userText(), answer));
            while (session.completed.size() > 32) {
                session.completed.remove(session.completed.keySet().iterator().next());
            }
            return answer;
        }

        synchronized void fail(Reservation reservation) {
            Session session = sessions.get(reservation.key());
            requireCurrent(session, reservation);
            session.pending = null;
            if (session.turns.isEmpty() && session.completed.isEmpty()) {
                sessions.remove(reservation.key());
            }
        }

        synchronized List<Message> history(ConversationKey key) {
            Session session = sessions.get(key);
            if (session == null) return List.of();
            List<Message> result = new ArrayList<>();
            for (Turn turn : session.turns) {
                result.add(turn.user());
                result.add(turn.assistant());
            }
            return List.copyOf(result);
        }

        synchronized long version(ConversationKey key) {
            Session session = sessions.get(key);
            return session == null ? 0 : session.version;
        }

        synchronized boolean delete(ConversationKey key) {
            return sessions.remove(key) != null;
        }

        synchronized int sessionCount() { return sessions.size(); }

        private static void requireSameBody(String operationId, String first, String retry) {
            if (!first.equals(retry)) {
                throw new IllegalArgumentException(
                        "operationId " + operationId + " is already bound to another request body");
            }
        }

        private static void requireCurrent(Session session, Reservation reservation) {
            if (session == null || session.pending == null ||
                    session.version != reservation.expectedVersion() ||
                    !session.pending.operationId().equals(reservation.operationId())) {
                throw new IllegalStateException("reservation is stale or no longer owned");
            }
        }
    }

    static ConversationKey authorize(Principal principal, String tenant, String conversation) {
        requireText(tenant, "tenant");
        requireText(conversation, "conversation");
        if (!principal.tenants().contains(tenant)) {
            throw new SecurityException("principal is not a member of the requested tenant");
        }
        return new ConversationKey(tenant, principal.subject(), conversation);
    }

    private static long checks;

    private static void check(boolean condition, String message) {
        checks++;
        if (!condition) throw new AssertionError(message);
    }

    private static void expect(Class<? extends Throwable> type, Runnable action, String message) {
        checks++;
        try {
            action.run();
        } catch (Throwable thrown) {
            if (type.isInstance(thrown)) return;
            throw new AssertionError(message + ": wrong exception " + thrown, thrown);
        }
        throw new AssertionError(message + ": expected " + type.getSimpleName());
    }

    private static void exampleRememberedContext() {
        Store store = new Store(10, 3);
        ConversationKey key = authorize(new Principal("maya", Set.of("acme")), "acme", "demo");
        Reservation first = store.begin(key, "op-1", "My name is Maya").reservation();
        check(first.candidateContext().equals(List.of(new Message("user", "My name is Maya"))),
                "first request has no invented history");
        store.complete(first, "Hello Maya");
        Reservation second = store.begin(key, "op-2", "What name did I tell you?").reservation();
        check(second.candidateContext().equals(List.of(
                new Message("user", "My name is Maya"),
                new Message("assistant", "Hello Maya"),
                new Message("user", "What name did I tell you?"))),
                "second request receives one complete prior turn");
        store.complete(second, "Maya");
        check(store.history(key).size() == 4 && store.version(key) == 2,
                "two successful turns commit as two pairs");
    }

    private static void exampleScopedIdentity() {
        Store store = new Store(10, 2);
        Principal alice = new Principal("alice", Set.of("tenant-a"));
        Principal bob = new Principal("bob", Set.of("tenant-a"));
        ConversationKey a = authorize(alice, "tenant-a", "demo");
        ConversationKey b = authorize(bob, "tenant-a", "demo");
        store.complete(store.begin(a, "a-1", "private A").reservation(), "answer A");
        store.complete(store.begin(b, "b-1", "private B").reservation(), "answer B");
        check(!a.equals(b) && store.history(a).get(0).content().equals("private A") &&
                store.history(b).get(0).content().equals("private B"),
                "same public slug stays isolated by server-derived owner");
        expect(SecurityException.class, () -> authorize(alice, "tenant-b", "demo"),
                "tenant selector is not authorization proof");
    }

    private static void exampleFailureAndReplay() {
        Store store = new Store(2, 3);
        ConversationKey key = new ConversationKey("t", "owner", "c");
        Reservation first = store.begin(key, "op-1", "committed").reservation();
        store.complete(first, "answer-1");
        List<Message> before = store.history(key);
        Reservation failed = store.begin(key, "op-2", "must not persist").reservation();
        store.fail(failed);
        check(store.history(key).equals(before), "provider failure does not mutate committed history");
        Reservation retry = store.begin(key, "op-2", "retry safely").reservation();
        store.complete(retry, "answer-2");
        Start replay = store.begin(key, "op-2", "retry safely");
        check(replay.replayed() && replay.replayAnswer().equals("answer-2") &&
                store.history(key).size() == 4, "completed operation replays without duplicate turn");
        expect(IllegalArgumentException.class,
                () -> store.begin(key, "op-2", "different body"),
                "one operation id cannot authorize two request bodies");
    }

    private static void exampleConcurrencyAndTrimming() {
        Store store = new Store(4, 3);
        ConversationKey a = new ConversationKey("t", "a", "chat");
        ConversationKey b = new ConversationKey("t", "b", "chat");
        Reservation a1 = store.begin(a, "a-1", "a1").reservation();
        Reservation b1 = store.begin(b, "b-1", "b1").reservation();
        expect(IllegalStateException.class, () -> store.begin(a, "a-2", "races a1"),
                "same-conversation overlap is explicit");
        store.complete(b1, "B1");
        store.complete(a1, "A1");
        for (int i = 2; i <= 4; i++) {
            Reservation next = store.begin(a, "a-" + i, "a" + i).reservation();
            store.complete(next, "A" + i);
        }
        List<Message> history = store.history(a);
        check(store.history(b).size() == 2 && history.size() == 6,
                "different conversations progress independently and memory stays bounded");
        check(history.get(0).content().equals("a2") && history.get(1).content().equals("A2"),
                "trimming removes only the oldest complete pair");
    }

    private static void seededTraces() {
        Random random = new Random(0xC4A7_2026L);
        int trials = 10_000;
        for (int trial = 0; trial < trials; trial++) {
            int limit = 1 + random.nextInt(5);
            Store store = new Store(2, limit);
            ConversationKey key = new ConversationKey("tenant", "owner", "c" + trial);
            List<Turn> expected = new ArrayList<>();
            String lastCompletedOperation = null;
            String lastCompletedUser = null;
            String lastAnswer = null;
            int operations = 1 + random.nextInt(20);
            for (int i = 0; i < operations; i++) {
                String operation = "op-" + i;
                String user = "q-" + trial + "-" + i;
                Start start = store.begin(key, operation, user);
                check(!start.replayed(), "new seeded operation must reserve");
                if (random.nextInt(4) == 0) {
                    List<Message> before = store.history(key);
                    store.fail(start.reservation());
                    check(store.history(key).equals(before), "seeded failure preserves history");
                } else {
                    String answer = "a-" + trial + "-" + i;
                    store.complete(start.reservation(), answer);
                    expected.add(new Turn(new Message("user", user), new Message("assistant", answer)));
                    while (expected.size() > limit) expected.remove(0);
                    lastCompletedOperation = operation;
                    lastCompletedUser = user;
                    lastAnswer = answer;
                }
                check(store.history(key).equals(flatten(expected)), "seeded whole-pair oracle");
            }
            if (lastCompletedOperation != null) {
                List<Message> before = store.history(key);
                Start replay = store.begin(key, lastCompletedOperation, lastCompletedUser);
                check(replay.replayed() && replay.replayAnswer().equals(lastAnswer),
                        "seeded replay returns prior answer");
                check(store.history(key).equals(before), "seeded replay does not mutate history");
                String completedOperation = lastCompletedOperation;
                expect(IllegalArgumentException.class,
                        () -> store.begin(key, completedOperation, "different body"),
                        "seeded replay binds operation id to request body");
            }
        }
        System.out.println("Chat memory contracts passed: 4 examples + " + trials +
                " seeded traces (" + checks + " checks)");
    }

    private static List<Message> flatten(List<Turn> turns) {
        List<Message> result = new ArrayList<>();
        for (Turn turn : turns) {
            result.add(turn.user());
            result.add(turn.assistant());
        }
        return List.copyOf(result);
    }

    private static boolean blank(String value) {
        return value == null || value.isBlank();
    }

    private static void requireText(String value, String name) {
        if (blank(value)) throw new IllegalArgumentException(name + " is required");
    }

    public static void main(String[] args) {
        exampleRememberedContext();
        exampleScopedIdentity();
        exampleFailureAndReplay();
        exampleConcurrencyAndTrimming();
        seededTraces();
    }
}
