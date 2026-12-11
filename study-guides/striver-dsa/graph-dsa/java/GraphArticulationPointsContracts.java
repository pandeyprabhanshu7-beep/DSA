import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable multigraph articulation-point contract and vertex-deletion oracle for G-56. */
public final class GraphArticulationPointsContracts {
    private GraphArticulationPointsContracts() {}

    private record Edge(int to, int id) {}

    private static final class Frame {
        private final int vertex;
        private final int parent;
        private final int parentEdge;
        private int nextIndex;
        private int childCount;

        private Frame(int vertex, int parent, int parentEdge) {
            this.vertex = vertex;
            this.parent = parent;
            this.parentEdge = parentEdge;
        }
    }

    /**
     * Returns articulation vertices in ascending order. The input is an undirected edge-occurrence
     * table; disconnected components, loops and parallel edges are accepted and input is read-only.
     */
    public static List<Integer> findArticulationPoints(int vertexCount, int[][] edges) {
        validate(vertexCount, edges);
        List<List<Edge>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
        for (int id = 0; id < edges.length; id++) {
            int first = edges[id][0];
            int second = edges[id][1];
            graph.get(first).add(new Edge(second, id));
            graph.get(second).add(new Edge(first, id));
        }

        int[] discovery = new int[vertexCount];
        int[] low = new int[vertexCount];
        boolean[] cut = new boolean[vertexCount];
        Arrays.fill(discovery, -1);
        int timer = 0;
        Deque<Frame> stack = new ArrayDeque<>();

        for (int start = 0; start < vertexCount; start++) {
            if (discovery[start] != -1) continue;
            discovery[start] = low[start] = timer++;
            stack.push(new Frame(start, -1, -1));

            while (!stack.isEmpty()) {
                Frame frame = stack.peek();
                List<Edge> neighbors = graph.get(frame.vertex);
                if (frame.nextIndex < neighbors.size()) {
                    Edge edge = neighbors.get(frame.nextIndex++);
                    if (edge.id() == frame.parentEdge) continue;

                    int next = edge.to();
                    if (discovery[next] == -1) {
                        frame.childCount++;
                        discovery[next] = low[next] = timer++;
                        stack.push(new Frame(next, frame.vertex, edge.id()));
                    } else {
                        low[frame.vertex] = Math.min(low[frame.vertex], discovery[next]);
                    }
                    continue;
                }

                stack.pop();
                if (frame.parent == -1) {
                    if (frame.childCount > 1) cut[frame.vertex] = true;
                } else {
                    Frame parent = stack.peek();
                    low[frame.parent] = Math.min(low[frame.parent], low[frame.vertex]);
                    if (parent.parent != -1 && low[frame.vertex] >= discovery[frame.parent]) {
                        cut[frame.parent] = true;
                    }
                }
            }
        }

        List<Integer> answer = new ArrayList<>();
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            if (cut[vertex]) answer.add(vertex);
        }
        return List.copyOf(answer);
    }

    private static void validate(int vertexCount, int[][] edges) {
        if (vertexCount < 1 || vertexCount > 100_000) {
            throw new IllegalArgumentException("vertex count must be inside 1..100000");
        }
        if (edges == null || edges.length > 200_000) {
            throw new IllegalArgumentException("edge table must be non-null with at most 200000 rows");
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("every edge must contain two endpoints");
            }
            if (edge[0] < 0 || edge[0] >= vertexCount || edge[1] < 0 || edge[1] >= vertexCount) {
                throw new IllegalArgumentException("endpoints must be inside 0..V-1");
            }
        }
    }

    /** Independent oracle: compare component count before and after deleting each vertex. */
    private static List<Integer> deletionOracle(int vertexCount, int[][] edges) {
        int baseline = components(vertexCount, edges, -1);
        List<Integer> answer = new ArrayList<>();
        for (int removed = 0; removed < vertexCount; removed++) {
            if (components(vertexCount, edges, removed) > baseline) answer.add(removed);
        }
        return List.copyOf(answer);
    }

    private static int components(int vertexCount, int[][] edges, int removed) {
        List<List<Integer>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            if (edge[0] == removed || edge[1] == removed) continue;
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        boolean[] seen = new boolean[vertexCount];
        Deque<Integer> queue = new ArrayDeque<>();
        int count = 0;
        for (int start = 0; start < vertexCount; start++) {
            if (start == removed || seen[start]) continue;
            count++;
            seen[start] = true;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int current = queue.removeFirst();
                for (int next : graph.get(current)) {
                    if (!seen[next]) {
                        seen[next] = true;
                        queue.addLast(next);
                    }
                }
            }
        }
        return count;
    }

    private static int[][] copy(int[][] edges) {
        if (edges == null) return null;
        int[][] result = new int[edges.length][];
        for (int index = 0; index < edges.length; index++) {
            result[index] = edges[index] == null ? null : edges[index].clone();
        }
        return result;
    }

    private static int[][] shuffled(int[][] edges, Random random) {
        int[][] result = copy(edges);
        for (int index = result.length - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int[] temporary = result[index];
            result[index] = result[other];
            result[other] = temporary;
        }
        return result;
    }

    private static int[][] reversedOrientations(int[][] edges) {
        int[][] result = copy(edges);
        for (int[] edge : result) {
            int temporary = edge[0];
            edge[0] = edge[1];
            edge[1] = temporary;
        }
        return result;
    }

    private static int[][] withSelfLoop(int[][] edges, int vertex) {
        int[][] result = Arrays.copyOf(copy(edges), edges.length + 1);
        result[result.length - 1] = new int[]{vertex, vertex};
        return result;
    }

    private static int[][] relabel(int[][] edges, int[] labels) {
        int[][] result = new int[edges.length][2];
        for (int index = 0; index < edges.length; index++) {
            result[index][0] = labels[edges[index][0]];
            result[index][1] = labels[edges[index][1]];
        }
        return result;
    }

    private static int[] randomPermutation(int size, Random random) {
        int[] result = new int[size];
        for (int index = 0; index < size; index++) result[index] = index;
        for (int index = size - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int temporary = result[index];
            result[index] = result[other];
            result[other] = temporary;
        }
        return result;
    }

    private static List<Integer> relabeledAnswer(List<Integer> answer, int[] labels) {
        List<Integer> result = new ArrayList<>();
        for (int vertex : answer) result.add(labels[vertex]);
        result.sort(Integer::compareTo);
        return List.copyOf(result);
    }

    private static void expectEquals(String label, List<Integer> expected, List<Integer> actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void expectThrows(String label, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(label + ": expected IllegalArgumentException");
    }

    private static void deterministicChecks() {
        int groups = 0;
        expectEquals("tree center", List.of(1), findArticulationPoints(4,
                new int[][]{{0, 1}, {1, 2}, {1, 3}})); groups++;
        expectEquals("cycle", List.of(), findArticulationPoints(4,
                new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}})); groups++;
        expectEquals("root star", List.of(0), findArticulationPoints(4,
                new int[][]{{0, 1}, {0, 2}, {0, 3}})); groups++;
        expectEquals("triangle and tail", List.of(1, 3), findArticulationPoints(5,
                new int[][]{{0, 1}, {1, 2}, {2, 0}, {1, 3}, {3, 4}})); groups++;
        expectEquals("chain", List.of(1, 2), findArticulationPoints(4,
                new int[][]{{0, 1}, {1, 2}, {2, 3}})); groups++;
        expectEquals("parallel parent occurrence", List.of(1), findArticulationPoints(3,
                new int[][]{{0, 1}, {0, 1}, {1, 2}})); groups++;
        expectEquals("disconnected", List.of(4), findArticulationPoints(6,
                new int[][]{{0, 1}, {1, 2}, {2, 0}, {3, 4}, {4, 5}})); groups++;
        expectEquals("self-loop", List.of(1), findArticulationPoints(3,
                new int[][]{{0, 0}, {0, 1}, {1, 2}})); groups++;
        expectEquals("singleton", List.of(), findArticulationPoints(1, new int[][]{})); groups++;

        expectThrows("zero vertices", () -> findArticulationPoints(0, new int[][]{})); groups++;
        expectThrows("above vertex maximum", () -> findArticulationPoints(100_001, new int[][]{})); groups++;
        expectThrows("null edges", () -> findArticulationPoints(1, null)); groups++;
        expectThrows("too many edges", () -> findArticulationPoints(1, new int[200_001][2])); groups++;
        expectThrows("null edge", () -> findArticulationPoints(1, new int[][]{null})); groups++;
        expectThrows("bad edge shape", () -> findArticulationPoints(1, new int[][]{{0}})); groups++;
        expectThrows("negative endpoint", () -> findArticulationPoints(1, new int[][]{{-1, 0}})); groups++;
        expectThrows("endpoint above maximum", () -> findArticulationPoints(1, new int[][]{{0, 1}})); groups++;

        int[][] chain = new int[99_999][2];
        for (int vertex = 0; vertex < chain.length; vertex++) chain[vertex] = new int[]{vertex, vertex + 1};
        if (findArticulationPoints(100_000, chain).size() != 99_998) {
            throw new AssertionError("deep chain boundary");
        }
        groups++;
        int[][] cycle = Arrays.copyOf(chain, 100_000);
        cycle[cycle.length - 1] = new int[]{99_999, 0};
        expectEquals("large cycle boundary", List.of(), findArticulationPoints(100_000, cycle)); groups++;
        int[][] readOnly = {{0, 1}, {1, 2}, {2, 0}, {1, 3}};
        int[][] snapshot = copy(readOnly);
        findArticulationPoints(4, readOnly);
        if (!Arrays.deepEquals(snapshot, readOnly)) throw new AssertionError("read-only deterministic input");
        groups++;

        if (groups != 20) throw new AssertionError("expected 20 deterministic groups, got " + groups);
        System.out.println("PASS deterministic groups=" + groups);
    }

    private static int[][] randomEdges(int vertexCount, Random random) {
        int count = random.nextInt(vertexCount * vertexCount * 2 + 1);
        int[][] edges = new int[count][2];
        for (int index = 0; index < count; index++) {
            edges[index][0] = random.nextInt(vertexCount);
            edges[index][1] = random.nextInt(vertexCount);
        }
        return edges;
    }

    private static void randomizedChecks() {
        Random random = new Random(0x56A71C0L);
        int datasets = 20_000;
        long assertions = 0;
        for (int trial = 0; trial < datasets; trial++) {
            int vertexCount = 1 + random.nextInt(8);
            int[][] edges = randomEdges(vertexCount, random);
            int[][] snapshot = copy(edges);
            List<Integer> actual = findArticulationPoints(vertexCount, edges);
            expectEquals("oracle trial " + trial, deletionOracle(vertexCount, edges), actual); assertions++;
            if (!Arrays.deepEquals(snapshot, edges)) throw new AssertionError("mutation trial " + trial);
            assertions++;
            expectEquals("edge-order trial " + trial, actual,
                    findArticulationPoints(vertexCount, shuffled(edges, random))); assertions++;
            expectEquals("orientation trial " + trial, actual,
                    findArticulationPoints(vertexCount, reversedOrientations(edges))); assertions++;
            expectEquals("self-loop trial " + trial, actual,
                    findArticulationPoints(vertexCount, withSelfLoop(edges, random.nextInt(vertexCount))));
            assertions++;
            int[] labels = randomPermutation(vertexCount, random);
            expectEquals("relabel trial " + trial, relabeledAnswer(actual, labels),
                    findArticulationPoints(vertexCount, relabel(edges, labels))); assertions++;
        }
        if (assertions != 120_000) throw new AssertionError("unexpected randomized assertion count");
        System.out.println("PASS randomized datasets=" + datasets + " metamorphic assertions=" + assertions);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
