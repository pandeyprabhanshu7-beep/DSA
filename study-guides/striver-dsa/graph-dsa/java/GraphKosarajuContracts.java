import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable adjacency-list contract and independent reachability oracle for G-54 Kosaraju. */
public final class GraphKosarajuContracts {
    private GraphKosarajuContracts() {}

    private record Frame(int vertex, int nextNeighbor) {}

    public static int kosaraju(int vertexCount, List<List<Integer>> adjacency) {
        validate(vertexCount, adjacency);
        boolean[] seen = new boolean[vertexCount];
        List<Integer> finishOrder = new ArrayList<>(vertexCount);

        for (int start = 0; start < vertexCount; start++) {
            if (seen[start]) continue;
            Deque<Frame> frames = new ArrayDeque<>();
            seen[start] = true;
            frames.push(new Frame(start, 0));
            while (!frames.isEmpty()) {
                Frame frame = frames.pop();
                List<Integer> neighbors = adjacency.get(frame.vertex());
                if (frame.nextNeighbor() == neighbors.size()) {
                    finishOrder.add(frame.vertex());
                    continue;
                }

                frames.push(new Frame(frame.vertex(), frame.nextNeighbor() + 1));
                int next = neighbors.get(frame.nextNeighbor());
                if (!seen[next]) {
                    seen[next] = true;
                    frames.push(new Frame(next, 0));
                }
            }
        }

        List<List<Integer>> transpose = emptyGraph(vertexCount);
        for (int from = 0; from < vertexCount; from++) {
            for (int to : adjacency.get(from)) transpose.get(to).add(from);
        }

        java.util.Arrays.fill(seen, false);
        int components = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int index = finishOrder.size() - 1; index >= 0; index--) {
            int start = finishOrder.get(index);
            if (seen[start]) continue;
            components++;
            seen[start] = true;
            stack.push(start);
            while (!stack.isEmpty()) {
                int current = stack.pop();
                for (int next : transpose.get(current)) {
                    if (!seen[next]) {
                        seen[next] = true;
                        stack.push(next);
                    }
                }
            }
        }
        return components;
    }

    private static void validate(int vertexCount, List<List<Integer>> adjacency) {
        if (vertexCount < 1 || vertexCount > 5000) {
            throw new IllegalArgumentException("vertex count must be inside 1..5000");
        }
        if (adjacency == null || adjacency.size() != vertexCount) {
            throw new IllegalArgumentException("adjacency must contain exactly V rows");
        }
        for (List<Integer> neighbors : adjacency) {
            if (neighbors == null) throw new IllegalArgumentException("adjacency rows must be non-null");
            for (Integer next : neighbors) {
                if (next == null || next < 0 || next >= vertexCount) {
                    throw new IllegalArgumentException("neighbor must be inside 0..V-1");
                }
            }
        }
    }

    private static List<List<Integer>> emptyGraph(int vertexCount) {
        List<List<Integer>> graph = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) graph.add(new ArrayList<>());
        return graph;
    }

    private static List<List<Integer>> graph(int vertexCount, int[][] edges) {
        List<List<Integer>> graph = emptyGraph(vertexCount);
        for (int[] edge : edges) graph.get(edge[0]).add(edge[1]);
        return graph;
    }

    private static List<List<Integer>> copy(List<List<Integer>> graph) {
        if (graph == null) return null;
        List<List<Integer>> result = new ArrayList<>(graph.size());
        for (List<Integer> row : graph) result.add(row == null ? null : new ArrayList<>(row));
        return result;
    }

    /** Independent oracle: BFS from every vertex, then count mutual-reachability classes. */
    private static int reachabilityOracle(List<List<Integer>> graph) {
        int n = graph.size();
        boolean[][] reachable = new boolean[n][n];
        Deque<Integer> queue = new ArrayDeque<>();
        for (int start = 0; start < n; start++) {
            reachable[start][start] = true;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int current = queue.removeFirst();
                for (int next : graph.get(current)) {
                    if (!reachable[start][next]) {
                        reachable[start][next] = true;
                        queue.addLast(next);
                    }
                }
            }
        }

        boolean[] assigned = new boolean[n];
        int components = 0;
        for (int first = 0; first < n; first++) {
            if (assigned[first]) continue;
            components++;
            for (int second = 0; second < n; second++) {
                if (reachable[first][second] && reachable[second][first]) assigned[second] = true;
            }
        }
        return components;
    }

    private static List<List<Integer>> relabel(List<List<Integer>> graph, int[] newLabel) {
        List<List<Integer>> result = emptyGraph(graph.size());
        for (int from = 0; from < graph.size(); from++) {
            for (int to : graph.get(from)) result.get(newLabel[from]).add(newLabel[to]);
        }
        return result;
    }

    private static List<List<Integer>> shuffledRows(List<List<Integer>> graph, Random random) {
        List<List<Integer>> result = copy(graph);
        for (List<Integer> row : result) Collections.shuffle(row, random);
        return result;
    }

    private static List<List<Integer>> withSelfLoop(List<List<Integer>> graph, int vertex) {
        List<List<Integer>> result = copy(graph);
        result.get(vertex).add(vertex);
        return result;
    }

    private static void expectEquals(String label, int expected, int actual) {
        if (expected != actual) {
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
        expectEquals("two SCCs", 2, kosaraju(4, graph(4,
                new int[][]{{0, 1}, {1, 0}, {1, 2}, {2, 3}, {3, 2}}))); groups++;
        expectEquals("DAG", 4, kosaraju(4, graph(4,
                new int[][]{{0, 1}, {1, 2}, {2, 3}}))); groups++;
        expectEquals("one cycle", 1, kosaraju(4, graph(4,
                new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}}))); groups++;
        expectEquals("mixed disconnected", 3, kosaraju(4, graph(4,
                new int[][]{{0, 1}, {1, 0}, {3, 3}}))); groups++;
        expectEquals("singleton", 1, kosaraju(1, graph(1, new int[][]{}))); groups++;
        expectEquals("singleton self-loop", 1, kosaraju(1, graph(1, new int[][]{{0, 0}}))); groups++;
        expectEquals("complete directed", 1, kosaraju(4, graph(4, new int[][]{
                {0, 1}, {0, 2}, {0, 3}, {1, 0}, {1, 2}, {1, 3},
                {2, 0}, {2, 1}, {2, 3}, {3, 0}, {3, 1}, {3, 2}}))); groups++;
        expectEquals("parallel arcs", 1, kosaraju(2, graph(2,
                new int[][]{{0, 1}, {0, 1}, {1, 0}}))); groups++;
        expectEquals("five isolated", 5, kosaraju(5, graph(5, new int[][]{}))); groups++;

        expectThrows("zero vertices", () -> kosaraju(0, List.of())); groups++;
        expectThrows("above vertex maximum", () -> kosaraju(5001, List.of())); groups++;
        expectThrows("null adjacency", () -> kosaraju(1, null)); groups++;
        expectThrows("row count mismatch", () -> kosaraju(2, List.of(List.of()))); groups++;
        List<List<Integer>> nullRow = new ArrayList<>();
        nullRow.add(null);
        expectThrows("null row", () -> kosaraju(1, nullRow)); groups++;
        expectThrows("null neighbor", () -> kosaraju(1,
                Collections.singletonList(Collections.singletonList(null)))); groups++;
        expectThrows("negative neighbor", () -> kosaraju(1, List.of(List.of(-1)))); groups++;
        expectThrows("neighbor above maximum", () -> kosaraju(1, List.of(List.of(1)))); groups++;

        List<List<Integer>> chain = emptyGraph(5000);
        for (int vertex = 0; vertex + 1 < chain.size(); vertex++) chain.get(vertex).add(vertex + 1);
        expectEquals("5000-vertex chain", 5000, kosaraju(5000, chain)); groups++;
        List<List<Integer>> bidirectionalChain = copy(chain);
        for (int vertex = 1; vertex < bidirectionalChain.size(); vertex++) {
            bidirectionalChain.get(vertex).add(vertex - 1);
        }
        expectEquals("5000-vertex strongly connected chain", 1,
                kosaraju(5000, bidirectionalChain)); groups++;
        List<List<Integer>> readOnly = graph(4,
                new int[][]{{0, 1}, {1, 0}, {1, 2}, {2, 3}, {3, 2}});
        List<List<Integer>> snapshot = copy(readOnly);
        kosaraju(4, readOnly);
        if (!snapshot.equals(readOnly)) throw new AssertionError("read-only deterministic input");
        groups++;

        if (groups != 20) throw new AssertionError("expected 20 deterministic groups, got " + groups);
        System.out.println("PASS deterministic groups=" + groups);
    }

    private static List<List<Integer>> randomGraph(Random random) {
        int n = 1 + random.nextInt(7);
        List<List<Integer>> graph = emptyGraph(n);
        int edges = random.nextInt(n * n * 2 + 1);
        for (int edge = 0; edge < edges; edge++) {
            graph.get(random.nextInt(n)).add(random.nextInt(n));
        }
        return graph;
    }

    private static int[] randomPermutation(int size, Random random) {
        int[] permutation = new int[size];
        for (int index = 0; index < size; index++) permutation[index] = index;
        for (int index = size - 1; index > 0; index--) {
            int other = random.nextInt(index + 1);
            int temporary = permutation[index];
            permutation[index] = permutation[other];
            permutation[other] = temporary;
        }
        return permutation;
    }

    private static void randomizedChecks() {
        Random random = new Random(0x54C05A2AL);
        int datasets = 20_000;
        long assertions = 0;
        for (int trial = 0; trial < datasets; trial++) {
            List<List<Integer>> graph = randomGraph(random);
            List<List<Integer>> snapshot = copy(graph);
            int actual = kosaraju(graph.size(), graph);
            expectEquals("oracle trial " + trial, reachabilityOracle(graph), actual); assertions++;
            if (!snapshot.equals(graph)) throw new AssertionError("mutation trial " + trial);
            assertions++;
            expectEquals("relabel trial " + trial, actual,
                    kosaraju(graph.size(), relabel(graph, randomPermutation(graph.size(), random)))); assertions++;
            expectEquals("row-order trial " + trial, actual,
                    kosaraju(graph.size(), shuffledRows(graph, random))); assertions++;
            expectEquals("self-loop trial " + trial, actual,
                    kosaraju(graph.size(), withSelfLoop(graph, random.nextInt(graph.size())))); assertions++;
        }
        if (assertions != 100_000) throw new AssertionError("unexpected randomized assertion count");
        System.out.println("PASS randomized datasets=" + datasets + " metamorphic assertions=" + assertions);
    }

    public static void main(String[] args) {
        deterministicChecks();
        randomizedChecks();
    }
}
