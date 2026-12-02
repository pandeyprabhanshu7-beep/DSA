import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/** Executable contracts and independent oracles for G-18 Bipartite Graph using DFS. */
public final class GraphBipartiteDfsContracts {
    private static final class Frame {
        final int vertex;
        int nextNeighbor;

        Frame(int vertex) {
            this.vertex = vertex;
        }
    }

    /** Returns whether every component of a validated simple undirected graph is bipartite. */
    static boolean isBipartite(int[][] graph) {
        validate(graph);
        int[] color = new int[graph.length];
        Arrays.fill(color, -1);
        Deque<Frame> stack = new ArrayDeque<>();

        for (int start = 0; start < graph.length; start++) {
            if (color[start] != -1) continue;
            color[start] = 0;
            stack.push(new Frame(start));

            while (!stack.isEmpty()) {
                Frame frame = stack.peek();
                if (frame.nextNeighbor == graph[frame.vertex].length) {
                    stack.pop();
                    continue;
                }

                int neighbor = graph[frame.vertex][frame.nextNeighbor++];
                if (color[neighbor] == -1) {
                    color[neighbor] = color[frame.vertex] ^ 1;
                    stack.push(new Frame(neighbor));
                } else if (color[neighbor] == color[frame.vertex]) {
                    return false;
                }
            }
        }
        return true;
    }

    private static void validate(int[][] graph) {
        if (graph == null) throw new IllegalArgumentException("graph must be non-null");
        Set<Long> arcs = new HashSet<>();
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (graph[vertex] == null) {
                throw new IllegalArgumentException("adjacency rows must be non-null");
            }
            for (int neighbor : graph[vertex]) {
                if (neighbor < 0 || neighbor >= graph.length) {
                    throw new IllegalArgumentException("neighbor outside 0..V-1");
                }
                if (neighbor == vertex) {
                    throw new IllegalArgumentException("simple graph cannot contain a self-loop");
                }
                if (!arcs.add(code(vertex, neighbor))) {
                    throw new IllegalArgumentException("duplicate neighbor in one adjacency row");
                }
            }
        }
        for (int vertex = 0; vertex < graph.length; vertex++) {
            for (int neighbor : graph[vertex]) {
                if (!arcs.contains(code(neighbor, vertex))) {
                    throw new IllegalArgumentException("adjacency must be symmetric");
                }
            }
        }
    }

    private static long code(int from, int to) {
        return ((long) from << 32) ^ (to & 0xffffffffL);
    }

    /** Independent oracle: enumerate every two-color assignment for small graphs. */
    private static boolean exhaustiveColoringOracle(int[][] graph) {
        if (graph.length >= Long.SIZE) throw new IllegalArgumentException("oracle graph too large");
        long assignments = 1L << graph.length;
        for (long mask = 0; mask < assignments; mask++) {
            boolean valid = true;
            for (int vertex = 0; vertex < graph.length && valid; vertex++) {
                for (int neighbor : graph[vertex]) {
                    if (vertex < neighbor
                            && ((mask >>> vertex) & 1L) == ((mask >>> neighbor) & 1L)) {
                        valid = false;
                        break;
                    }
                }
            }
            if (valid) return true;
        }
        return false;
    }

    /** Independent oracle: enforce opposite-parity constraints with parity DSU. */
    private static boolean parityDsuOracle(int[][] graph) {
        ParityDsu dsu = new ParityDsu(graph.length);
        for (int vertex = 0; vertex < graph.length; vertex++) {
            for (int neighbor : graph[vertex]) {
                if (vertex < neighbor && !dsu.requireOpposite(vertex, neighbor)) return false;
            }
        }
        return true;
    }

    private static final class ParityDsu {
        private final int[] parent;
        private final int[] rank;
        private final int[] xorToParent;

        ParityDsu(int size) {
            parent = new int[size];
            rank = new int[size];
            xorToParent = new int[size];
            for (int vertex = 0; vertex < size; vertex++) parent[vertex] = vertex;
        }

        private int find(int vertex) {
            if (parent[vertex] == vertex) return vertex;
            int oldParent = parent[vertex];
            parent[vertex] = find(oldParent);
            xorToParent[vertex] ^= xorToParent[oldParent];
            return parent[vertex];
        }

        boolean requireOpposite(int left, int right) {
            int leftRoot = find(left);
            int leftParity = xorToParent[left];
            int rightRoot = find(right);
            int rightParity = xorToParent[right];
            if (leftRoot == rightRoot) return (leftParity ^ rightParity) == 1;

            if (rank[leftRoot] > rank[rightRoot]) {
                int rootSwap = leftRoot;
                leftRoot = rightRoot;
                rightRoot = rootSwap;
                int paritySwap = leftParity;
                leftParity = rightParity;
                rightParity = paritySwap;
            }
            parent[leftRoot] = rightRoot;
            xorToParent[leftRoot] = leftParity ^ rightParity ^ 1;
            if (rank[leftRoot] == rank[rightRoot]) rank[rightRoot]++;
            return true;
        }
    }

    private static int[][] graph(int vertices, int[][] edges) {
        List<List<Integer>> lists = new ArrayList<>(vertices);
        for (int vertex = 0; vertex < vertices; vertex++) lists.add(new ArrayList<>());
        for (int[] edge : edges) {
            lists.get(edge[0]).add(edge[1]);
            lists.get(edge[1]).add(edge[0]);
        }
        int[][] answer = new int[vertices][];
        for (int vertex = 0; vertex < vertices; vertex++) {
            answer[vertex] = lists.get(vertex).stream().mapToInt(Integer::intValue).toArray();
        }
        return answer;
    }

    private static int[][] relabel(int[][] graph, Random random) {
        int[] newLabel = new int[graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) newLabel[vertex] = vertex;
        for (int index = graph.length - 1; index > 0; index--) {
            int swapWith = random.nextInt(index + 1);
            int temporary = newLabel[index];
            newLabel[index] = newLabel[swapWith];
            newLabel[swapWith] = temporary;
        }
        int[] degree = new int[graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            degree[newLabel[vertex]] = graph[vertex].length;
        }
        int[][] relabeled = new int[graph.length][];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            relabeled[vertex] = new int[degree[vertex]];
        }
        int[] next = new int[graph.length];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            int newVertex = newLabel[vertex];
            for (int neighbor : graph[vertex]) {
                relabeled[newVertex][next[newVertex]++] = newLabel[neighbor];
            }
        }
        return relabeled;
    }

    private static int[][] deepCopy(int[][] graph) {
        if (graph == null) return null;
        int[][] copy = new int[graph.length][];
        for (int vertex = 0; vertex < graph.length; vertex++) {
            copy[vertex] = graph[vertex] == null ? null
                    : Arrays.copyOf(graph[vertex], graph[vertex].length);
        }
        return copy;
    }

    private static void assertResult(boolean expected, int[][] graph, String label) {
        boolean actual = isBipartite(graph);
        if (expected != actual) {
            throw new AssertionError(label + " expected=" + expected + " actual=" + actual);
        }
    }

    private static void expectFailure(int[][] graph, String label) {
        try {
            isBipartite(graph);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertResult(true, new int[0][], "empty extension"); groups++;
        assertResult(true, graph(1, new int[0][]), "singleton"); groups++;
        assertResult(true, graph(2, new int[][]{{0, 1}}), "one edge"); groups++;
        assertResult(true, graph(4, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}}),
                "four cycle"); groups++;
        assertResult(false, graph(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}),
                "triangle"); groups++;
        assertResult(false, graph(6, new int[][]{{0, 1}, {3, 4}, {4, 5}, {5, 3}}),
                "disconnected odd component"); groups++;
        assertResult(true, graph(7, new int[][]{{0, 1}, {2, 3}, {3, 4}, {4, 5}, {5, 2}}),
                "disconnected even components"); groups++;
        assertResult(true, graph(6, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 5}}),
                "path"); groups++;
        assertResult(true, graph(6, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 5},
                {5, 0}}), "six cycle"); groups++;
        int[][] completeBipartite = new int[12][2];
        int edge = 0;
        for (int left = 0; left < 3; left++) {
            for (int right = 3; right < 7; right++) completeBipartite[edge++] = new int[]{left, right};
        }
        assertResult(true, graph(7, completeBipartite), "K3,4"); groups++;
        assertResult(true, graph(5, new int[][]{{1, 2}}), "isolated vertices"); groups++;
        expectFailure(null, "null graph"); groups++;
        expectFailure(new int[][]{null}, "null row"); groups++;
        expectFailure(new int[][]{{1}, {0, 2}}, "endpoint outside range"); groups++;
        expectFailure(new int[][]{{0}}, "self loop"); groups++;
        expectFailure(new int[][]{{1, 1}, {0}}, "duplicate adjacency"); groups++;
        expectFailure(new int[][]{{1}, {}}, "asymmetric adjacency"); groups++;

        int[][] longPath = new int[50_000][];
        longPath[0] = new int[]{1};
        for (int vertex = 1; vertex < longPath.length - 1; vertex++) {
            longPath[vertex] = new int[]{vertex - 1, vertex + 1};
        }
        longPath[longPath.length - 1] = new int[]{longPath.length - 2};
        assertResult(true, longPath, "explicit-stack long path"); groups++;

        int[][] triangle = graph(3, new int[][]{{0, 1}, {1, 2}, {2, 0}});
        assertResult(false, relabel(triangle, new Random(18)), "relabeling"); groups++;
        int[][] ownership = graph(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}});
        int[][] before = deepCopy(ownership);
        if (!isBipartite(ownership) || !isBipartite(ownership)
                || !Arrays.deepEquals(before, ownership)) {
            throw new AssertionError("nonmutation or repeatability");
        }
        groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xD15B1A17EL);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int vertices = random.nextInt(9);
            List<int[]> edges = new ArrayList<>();
            for (int left = 0; left < vertices; left++) {
                for (int right = left + 1; right < vertices; right++) {
                    if (random.nextInt(100) < 35) edges.add(new int[]{left, right});
                }
            }
            int[][] candidate = graph(vertices, edges.toArray(int[][]::new));
            int[][] before = deepCopy(candidate);
            boolean actual = isBipartite(candidate);
            if (actual != exhaustiveColoringOracle(candidate)) {
                throw new AssertionError("exhaustive trial=" + trial);
            }
            checks++;
            if (actual != parityDsuOracle(candidate)) {
                throw new AssertionError("parity DSU trial=" + trial);
            }
            checks++;
            if (!Arrays.deepEquals(before, candidate)) {
                throw new AssertionError("mutation trial=" + trial);
            }
            checks++;
            if (actual != isBipartite(relabel(candidate, random))) {
                throw new AssertionError("relabel trial=" + trial);
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphBipartiteDfsContracts groups=20 trials=20000 checks="
                + checks);
    }
}
