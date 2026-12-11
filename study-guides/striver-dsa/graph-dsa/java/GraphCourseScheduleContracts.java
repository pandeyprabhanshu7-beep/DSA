import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable contracts and independent oracles for G-24 Course Schedule I and II. */
public final class GraphCourseScheduleContracts {
    record CoursePlan(boolean canFinish, int[] order) {}

    static CoursePlan planCourses(int numCourses, int[][] prerequisites) {
        validate(numCourses, prerequisites);
        List<List<Integer>> dependents = new ArrayList<>(numCourses);
        for (int course = 0; course < numCourses; course++) {
            dependents.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prerequisite = pair[1];
            dependents.get(prerequisite).add(course);
            indegree[course]++;
        }

        Deque<Integer> ready = new ArrayDeque<>();
        for (int course = 0; course < numCourses; course++) {
            if (indegree[course] == 0) ready.addLast(course);
        }

        int[] order = new int[numCourses];
        int written = 0;
        while (!ready.isEmpty()) {
            int prerequisite = ready.removeFirst();
            order[written++] = prerequisite;
            for (int course : dependents.get(prerequisite)) {
                if (--indegree[course] == 0) ready.addLast(course);
            }
        }
        boolean complete = written == numCourses;
        return new CoursePlan(complete, complete ? order : new int[0]);
    }

    static boolean canFinish(int numCourses, int[][] prerequisites) {
        return planCourses(numCourses, prerequisites).canFinish();
    }

    static int[] findOrder(int numCourses, int[][] prerequisites) {
        return planCourses(numCourses, prerequisites).order();
    }

    private static void validate(int numCourses, int[][] prerequisites) {
        if (numCourses < 0) throw new IllegalArgumentException("numCourses must be nonnegative");
        if (prerequisites == null) {
            throw new IllegalArgumentException("prerequisites must be non-null");
        }
        for (int[] pair : prerequisites) {
            if (pair == null || pair.length != 2) {
                throw new IllegalArgumentException("every prerequisite row must contain two courses");
            }
            if (pair[0] < 0 || pair[0] >= numCourses
                    || pair[1] < 0 || pair[1] >= numCourses) {
                throw new IllegalArgumentException("course outside 0..numCourses-1");
            }
        }
    }

    private static List<List<Integer>> dependents(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>(numCourses);
        for (int course = 0; course < numCourses; course++) graph.add(new ArrayList<>());
        for (int[] pair : prerequisites) graph.get(pair[1]).add(pair[0]);
        return graph;
    }

    private static boolean dfsCycleOracle(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = dependents(numCourses, prerequisites);
        byte[] state = new byte[numCourses];
        for (int course = 0; course < numCourses; course++) {
            if (state[course] == 0 && dfsCycleFrom(course, graph, state)) return true;
        }
        return false;
    }

    private static boolean dfsCycleFrom(int course, List<List<Integer>> graph, byte[] state) {
        state[course] = 1;
        for (int dependent : graph.get(course)) {
            if (state[dependent] == 1) return true;
            if (state[dependent] == 0 && dfsCycleFrom(dependent, graph, state)) return true;
        }
        state[course] = 2;
        return false;
    }

    private static boolean closureCycleOracle(int numCourses, int[][] prerequisites) {
        boolean[][] reaches = new boolean[numCourses][numCourses];
        for (int[] pair : prerequisites) reaches[pair[1]][pair[0]] = true;
        for (int through = 0; through < numCourses; through++) {
            for (int from = 0; from < numCourses; from++) {
                if (!reaches[from][through]) continue;
                for (int to = 0; to < numCourses; to++) {
                    reaches[from][to] |= reaches[through][to];
                }
            }
        }
        for (int course = 0; course < numCourses; course++) {
            if (reaches[course][course]) return true;
        }
        return false;
    }

    private static boolean validOrder(int numCourses, int[][] prerequisites, int[] order) {
        if (order.length != numCourses) return false;
        int[] position = new int[numCourses];
        Arrays.fill(position, -1);
        for (int index = 0; index < order.length; index++) {
            int course = order[index];
            if (course < 0 || course >= numCourses || position[course] != -1) return false;
            position[course] = index;
        }
        for (int[] pair : prerequisites) {
            if (position[pair[1]] >= position[pair[0]]) return false;
        }
        return true;
    }

    private static int[][] deepCopy(int[][] prerequisites) {
        if (prerequisites == null) return null;
        int[][] copy = new int[prerequisites.length][];
        for (int index = 0; index < prerequisites.length; index++) {
            copy[index] = prerequisites[index] == null ? null
                    : Arrays.copyOf(prerequisites[index], prerequisites[index].length);
        }
        return copy;
    }

    private static int[][] randomPrerequisites(int numCourses, Random random) {
        List<int[]> pairs = new ArrayList<>();
        for (int prerequisite = 0; prerequisite < numCourses; prerequisite++) {
            for (int course = 0; course < numCourses; course++) {
                if (random.nextInt(100) < 24) {
                    pairs.add(new int[]{course, prerequisite});
                    if (random.nextInt(100) < 8) pairs.add(new int[]{course, prerequisite});
                }
            }
        }
        return pairs.toArray(int[][]::new);
    }

    private static int[] permutation(int length, Random random) {
        int[] newLabel = new int[length];
        for (int course = 0; course < length; course++) newLabel[course] = course;
        for (int index = length - 1; index > 0; index--) {
            int swapWith = random.nextInt(index + 1);
            int temporary = newLabel[index];
            newLabel[index] = newLabel[swapWith];
            newLabel[swapWith] = temporary;
        }
        return newLabel;
    }

    private static int[][] relabel(int[][] prerequisites, int[] newLabel) {
        int[][] relabeled = new int[prerequisites.length][2];
        for (int index = 0; index < prerequisites.length; index++) {
            relabeled[index][0] = newLabel[prerequisites[index][0]];
            relabeled[index][1] = newLabel[prerequisites[index][1]];
        }
        return relabeled;
    }

    private static void assertExact(boolean canFinish, int[] order, int numCourses,
                                    int[][] prerequisites, String label) {
        CoursePlan actual = planCourses(numCourses, prerequisites);
        if (actual.canFinish() != canFinish || !Arrays.equals(actual.order(), order)) {
            throw new AssertionError(label + " expected=" + canFinish + "/"
                    + Arrays.toString(order) + " actual=" + actual.canFinish() + "/"
                    + Arrays.toString(actual.order()));
        }
        if (canFinish && !validOrder(numCourses, prerequisites, actual.order())) {
            throw new AssertionError(label + " invalid order");
        }
        if (GraphCourseScheduleContracts.canFinish(numCourses, prerequisites) != canFinish
                || !Arrays.equals(findOrder(numCourses, prerequisites), order)) {
            throw new AssertionError(label + " projection mismatch");
        }
    }

    private static void expectFailure(int numCourses, int[][] prerequisites, String label) {
        try {
            planCourses(numCourses, prerequisites);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertExact(true, new int[0], 0, new int[0][], "zero courses"); groups++;
        assertExact(true, new int[]{0}, 1, new int[0][], "singleton"); groups++;
        assertExact(true, new int[]{0, 1, 2, 3}, 4, new int[0][], "all isolated"); groups++;
        assertExact(true, new int[]{0, 1}, 2, new int[][]{{1, 0}}, "one prerequisite"); groups++;
        assertExact(true, new int[]{0, 1, 2, 3}, 4,
                new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}, "diamond"); groups++;
        assertExact(false, new int[0], 2, new int[][]{{1, 0}, {0, 1}}, "two-cycle"); groups++;
        assertExact(false, new int[0], 3,
                new int[][]{{1, 0}, {2, 1}, {0, 2}}, "triangle"); groups++;
        assertExact(false, new int[0], 1, new int[][]{{0, 0}}, "self dependency"); groups++;
        assertExact(true, new int[]{0, 2, 4, 1, 3}, 5,
                new int[][]{{1, 0}, {3, 2}}, "disconnected DAG"); groups++;
        assertExact(false, new int[0], 5,
                new int[][]{{1, 0}, {3, 2}, {2, 3}}, "disconnected cycle"); groups++;
        assertExact(true, new int[]{0, 1}, 2,
                new int[][]{{1, 0}, {1, 0}}, "duplicate row"); groups++;
        assertExact(true, new int[]{0, 1, 2, 3}, 4,
                new int[][]{{1, 0}, {2, 0}, {2, 1}, {3, 1}}, "cross dependencies"); groups++;

        int courseCount = 50_000;
        int[][] longChain = new int[courseCount - 1][2];
        for (int course = 1; course < courseCount; course++) {
            longChain[course - 1] = new int[]{course, course - 1};
        }
        CoursePlan longPlan = planCourses(courseCount, longChain);
        if (!longPlan.canFinish() || longPlan.order().length != courseCount
                || longPlan.order()[0] != 0 || longPlan.order()[courseCount - 1] != courseCount - 1) {
            throw new AssertionError("long chain");
        }
        groups++;

        int[][] longCycle = Arrays.copyOf(longChain, longChain.length + 1);
        longCycle[longCycle.length - 1] = new int[]{0, courseCount - 1};
        assertExact(false, new int[0], courseCount, longCycle, "long closing dependency"); groups++;
        expectFailure(-1, new int[0][], "negative course count"); groups++;
        expectFailure(1, null, "null prerequisites"); groups++;
        expectFailure(1, new int[][]{null}, "null row"); groups++;
        expectFailure(2, new int[][]{{1}}, "malformed row"); groups++;
        expectFailure(2, new int[][]{{-1, 0}}, "negative endpoint");
        expectFailure(2, new int[][]{{1, 2}}, "endpoint above range"); groups++;

        int[][] ownership = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        int[][] before = deepCopy(ownership);
        CoursePlan first = planCourses(4, ownership);
        CoursePlan second = planCourses(4, ownership);
        if (!first.canFinish() || !second.canFinish()
                || !Arrays.equals(first.order(), second.order())
                || !Arrays.deepEquals(before, ownership)) {
            throw new AssertionError("nonmutation or repeatability");
        }
        groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xC0A25E24L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int numCourses = random.nextInt(9);
            int[][] prerequisites = randomPrerequisites(numCourses, random);
            int[][] before = deepCopy(prerequisites);
            CoursePlan actual = planCourses(numCourses, prerequisites);
            boolean cyclic = dfsCycleOracle(numCourses, prerequisites);
            if (actual.canFinish() == cyclic
                    || (actual.canFinish() && !validOrder(numCourses, prerequisites, actual.order()))
                    || (!actual.canFinish() && actual.order().length != 0)) {
                throw new AssertionError("DFS/order trial=" + trial);
            }
            checks++;
            if (cyclic != closureCycleOracle(numCourses, prerequisites)) {
                throw new AssertionError("closure trial=" + trial);
            }
            checks++;
            if (!Arrays.deepEquals(before, prerequisites)) {
                throw new AssertionError("mutation trial=" + trial);
            }
            checks++;
            if (canFinish(numCourses, prerequisites) != actual.canFinish()) {
                throw new AssertionError("Part I projection trial=" + trial);
            }
            checks++;
            if (!Arrays.equals(findOrder(numCourses, prerequisites), actual.order())) {
                throw new AssertionError("Part II projection trial=" + trial);
            }
            checks++;
            int[][] relabeled = relabel(prerequisites, permutation(numCourses, random));
            CoursePlan relabeledPlan = planCourses(numCourses, relabeled);
            if (relabeledPlan.canFinish() != actual.canFinish()
                    || (relabeledPlan.canFinish()
                    && !validOrder(numCourses, relabeled, relabeledPlan.order()))
                    || (!relabeledPlan.canFinish() && relabeledPlan.order().length != 0)) {
                throw new AssertionError("relabel trial=" + trial);
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphCourseScheduleContracts groups=20 trials=20000 checks="
                + checks);
    }
}
