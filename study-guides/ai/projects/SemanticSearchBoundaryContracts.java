import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

/** Dependency-free Java 17 contracts for migration-safe exact semantic search. */
public final class SemanticSearchBoundaryContracts {
    enum VectorKind { LEXICAL_DEMO, MODEL_EMBEDDING }

    record EmbeddingSpec(String provider, String model, int dimensions,
                         String metric, String revision, VectorKind kind) {
        EmbeddingSpec {
            if (blank(provider) || blank(model) || dimensions < 1 ||
                    !"cosine".equals(metric) || blank(revision) || kind == null) {
                throw new IllegalArgumentException("complete cosine embedding spec required");
            }
        }
    }

    record Document(String id, String revision, String text) {
        Document {
            if (blank(id) || blank(revision) || blank(text)) {
                throw new IllegalArgumentException("document identity, revision and text required");
            }
        }
    }

    record StoredVector(String documentId, String documentRevision,
                        EmbeddingSpec spec, double[] values) {
        StoredVector {
            values = checkedCopy(values, spec.dimensions());
        }
        @Override public double[] values() { return values.clone(); }
    }

    record Hit(String id, double score) { }
    record CacheKey(String documentId, String documentRevision, EmbeddingSpec spec) { }

    static final class ExactIndex {
        private final EmbeddingSpec spec;
        private final Function<String, double[]> embed;
        private final Map<CacheKey, StoredVector> cache = new HashMap<>();

        ExactIndex(EmbeddingSpec spec, Function<String, double[]> embed) {
            this.spec = spec;
            this.embed = embed;
        }

        void seed(Document document, StoredVector stored) {
            if (!stored.documentId().equals(document.id()) ||
                    !stored.documentRevision().equals(document.revision()) ||
                    !stored.spec().equals(spec)) {
                throw new IllegalArgumentException("stored vector identity does not match index");
            }
            cache.put(key(document), stored);
        }

        List<Hit> search(String query, List<Document> documents, int limit,
                         double minimumSimilarity) {
            if (blank(query) || limit < 1 || limit > documents.size() ||
                    !Double.isFinite(minimumSimilarity) ||
                    minimumSimilarity < -1 || minimumSimilarity > 1) {
                throw new IllegalArgumentException("invalid search contract");
            }
            Set<String> ids = new HashSet<>();
            if (documents.stream().anyMatch(d -> !ids.add(d.id()))) {
                throw new IllegalArgumentException("document IDs must be unique");
            }
            double[] question = checkedCopy(embed.apply(query), spec.dimensions());
            List<Hit> hits = new ArrayList<>();
            for (Document document : documents) {
                CacheKey key = key(document);
                StoredVector stored = cache.computeIfAbsent(key, ignored ->
                        new StoredVector(document.id(), document.revision(), spec,
                                embed.apply(document.text())));
                double score = cosine(question, stored.values());
                if (score >= minimumSimilarity) hits.add(new Hit(document.id(), score));
            }
            hits.sort(Comparator.comparingDouble(Hit::score).reversed()
                    .thenComparing(Hit::id));
            return List.copyOf(hits.subList(0, Math.min(limit, hits.size())));
        }

        int cachedVectors() { return cache.size(); }
        private CacheKey key(Document d) { return new CacheKey(d.id(), d.revision(), spec); }
    }

    static double cosine(double[] left, double[] right) {
        if (left.length == 0 || left.length != right.length) {
            throw new IllegalArgumentException("vector dimensions must match and be nonzero");
        }
        double dot = 0, leftNorm = 0, rightNorm = 0;
        for (int i = 0; i < left.length; i++) {
            if (!Double.isFinite(left[i]) || !Double.isFinite(right[i])) {
                throw new IllegalArgumentException("vectors must be finite");
            }
            dot += left[i] * right[i];
            leftNorm += left[i] * left[i];
            rightNorm += right[i] * right[i];
        }
        if (leftNorm == 0 || rightNorm == 0) return 0;
        double score = dot / Math.sqrt(leftNorm) / Math.sqrt(rightNorm);
        return Math.max(-1, Math.min(1, score));
    }

    static Function<String, double[]> lexicalDemo(EmbeddingSpec spec) {
        if (spec.kind() != VectorKind.LEXICAL_DEMO) {
            throw new IllegalArgumentException("lexical fixtures require LEXICAL_DEMO spec");
        }
        return text -> {
            double[] vector = new double[spec.dimensions()];
            for (String token : text.toLowerCase(Locale.ROOT).split("[^a-z0-9]+")) {
                if (token.length() > 2) {
                    vector[Math.floorMod(token.hashCode(), vector.length)]++;
                }
            }
            return vector;
        };
    }

    private static double[] checkedCopy(double[] values, int dimensions) {
        if (values == null || values.length != dimensions) {
            throw new IllegalArgumentException("vector does not match declared dimensions");
        }
        double[] copy = values.clone();
        for (double value : copy) {
            if (!Double.isFinite(value)) throw new IllegalArgumentException("vector must be finite");
        }
        return copy;
    }

    private static boolean blank(String value) { return value == null || value.isBlank(); }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    private static void rejects(Runnable action, String message) {
        try { action.run(); throw new AssertionError(message); }
        catch (IllegalArgumentException expected) { }
    }

    public static void main(String[] args) {
        EmbeddingSpec demo = new EmbeddingSpec("local", "hashed-words", 256,
                "cosine", "demo-v1", VectorKind.LEXICAL_DEMO);
        var documents = List.of(
                new Document("D1", "r1", "Password resets require a verified account email."),
                new Document("D2", "r1", "Integration tests and a rollback plan are required for deployment."),
                new Document("D3", "r1", "Application logs are retained for fourteen days."));

        // Example 1: lexical overlap ranks the password document and creates three cached vectors.
        ExactIndex index = new ExactIndex(demo, lexicalDemo(demo));
        List<Hit> password = index.search("password reset", documents, 1, 0.000001);
        check(password.size() == 1 && password.get(0).id().equals("D1"), "example 1");
        check(index.cachedVectors() == 3, "cold cache");

        // Example 2: the demo does not pretend that synonyms are semantic evidence.
        check(index.search("forgot credentials", documents, 3, 0.000001).isEmpty(), "example 2");
        check(index.cachedVectors() == 3, "warm cache");

        // Example 3: equal scores use document ID as a deterministic tie-break.
        var tieDocs = List.of(new Document("A", "r1", "reset password"),
                new Document("B", "r1", "reset password"));
        ExactIndex ties = new ExactIndex(demo, lexicalDemo(demo));
        check(ties.search("reset password", tieDocs, 2, -1).stream().map(Hit::id).toList()
                .equals(List.of("A", "B")), "example 3");

        // Example 4: a same-sized model migration is still incompatible with the old cache.
        EmbeddingSpec liveV1 = new EmbeddingSpec("provider", "embed-a", 3,
                "cosine", "2026-01", VectorKind.MODEL_EMBEDDING);
        EmbeddingSpec liveV2 = new EmbeddingSpec("provider", "embed-b", 3,
                "cosine", "2026-12", VectorKind.MODEL_EMBEDDING);
        Document doc = new Document("D9", "r7", "migration test");
        StoredVector old = new StoredVector("D9", "r7", liveV1, new double[]{1, 0, 0});
        ExactIndex migrated = new ExactIndex(liveV2, ignored -> new double[]{0, 1, 0});
        rejects(() -> migrated.seed(doc, old), "example 4 must reject stale spec");

        rejects(() -> cosine(new double[]{1}, new double[]{1, 2}), "dimension mismatch");
        rejects(() -> cosine(new double[]{Double.NaN}, new double[]{1}), "NaN");
        rejects(() -> new StoredVector("x", "r", liveV1, new double[]{1, 2}), "stored dimension");
        double[] original = {1, 0, 0};
        StoredVector immutable = new StoredVector("D9", "r7", liveV1, original);
        original[0] = 99;
        check(Arrays.equals(immutable.values(), new double[]{1, 0, 0}), "defensive copy");

        // Seeded numerical oracle: compare the one-pass implementation with a two-pass calculation.
        Random random = new Random(20261213L);
        for (int trial = 0; trial < 10_000; trial++) {
            int n = 1 + random.nextInt(64);
            double[] a = new double[n], b = new double[n];
            for (int i = 0; i < n; i++) {
                a[i] = random.nextDouble(-4, 4);
                b[i] = random.nextDouble(-4, 4);
            }
            double expected = independentCosine(a, b);
            check(Math.abs(cosine(a, b) - expected) <= 1e-12, "seeded cosine " + trial);
            check(Math.abs(cosine(a, a) - 1) <= 1e-12, "self cosine " + trial);
        }
        System.out.println("Semantic search contracts passed: 4 examples + 10000 seeded vector pairs");
    }

    private static double independentCosine(double[] a, double[] b) {
        double left = 0, right = 0;
        for (double value : a) left = Math.hypot(left, value);
        for (double value : b) right = Math.hypot(right, value);
        if (left == 0 || right == 0) return 0;
        double total = 0;
        for (int i = 0; i < a.length; i++) total += (a[i] / left) * (b[i] / right);
        return Math.max(-1, Math.min(1, total));
    }
}
