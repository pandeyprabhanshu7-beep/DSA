import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/** Executable contracts and independent oracles for G-28 unit-weight shortest paths. */
public final class GraphUnitWeightShortestPathContracts {
    /** Returns minimum edge counts from source; -1 marks vertices outside its component. */
    static int[] unitWeightDistances(int vertices, int[][] edges, int source) {
        validate(vertices, edges, source);
        List<List<Integer>> graph = adjacency(vertices, edges);
        int[] distance = new int[vertices];
        Arrays.fill(distance, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        distance[source] = 0;
        queue.addLast(source);
        while (!queue.isEmpty()) {
            int vertex = queue.removeFirst();
            for (int neighbor : graph.get(vertex)) {
                if (distance[neighbor] != -1) continue;
                distance[neighbor] = distance[vertex] + 1;
                queue.addLast(neighbor);
            }
        }
        return distance;
    }

    private static void validate(int vertices, int[][] edges, int source) {
        if (vertices <= 0) throw new IllegalArgumentException("vertices must be positive");
        if (source < 0 || source >= vertices) throw new IllegalArgumentException("invalid source");
        if (edges == null) throw new IllegalArgumentException("edges must be non-null");
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("edge must be [u,v]");
            }
            if (edge[0] < 0 || edge[0] >= vertices || edge[1] < 0 || edge[1] >= vertices) {
                throw new IllegalArgumentException("endpoint outside 0..V-1");
            }
        }
    }

    private static List<List<Integer>> adjacency(int vertices, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>(vertices);
        for (int vertex = 0; vertex < vertices; vertex++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        return graph;
    }

    /** Independent small-graph oracle: all-pairs dynamic programming. */
    private static int[] floydWarshallOracle(int vertices, int[][] edges, int source) {
        int infinity = vertices + 1;
        int[][] distance = new int[vertices][vertices];
        for (int from = 0; from < vertices; from++) {
            Arrays.fill(distance[from], infinity);
            distance[from][from] = 0;
        }
        for (int[] edge : edges) {
            distance[edge[0]][edge[1]] = Math.min(distance[edge[0]][edge[1]], 1);
            distance[edge[1]][edge[0]] = Math.min(distance[edge[1]][edge[0]], 1);
        }
        for (int middle = 0; middle < vertices; middle++) {
            for (int from = 0; from < vertices; from++) {
                for (int to = 0; to < vertices; to++) {
                    distance[from][to] = Math.min(distance[from][to],
                            distance[from][middle] + distance[middle][to]);
                }
            }
        }
        int[] result = Arrays.copyOf(distance[source], vertices);
        for (int vertex = 0; vertex < vertices; vertex++) {
            if (result[vertex] >= infinity) result[vertex] = -1;
        }
        return result;
    }

    /** Checks local shortest-distance certificates without rerunning BFS. */
    private static void assertCertificate(int vertices, int[][] edges, int source,
                                          int[] distance, String label) {
        if (distance.length != vertices || distance[source] != 0) {
            throw new AssertionError(label + " source/length certificate");
        }
        List<List<Integer>> graph = adjacency(vertices, edges);
        for (int[] edge : edges) {
            int left = distance[edge[0]], right = distance[edge[1]];
            if (left != -1 && right != -1 && Math.abs(left - right) > 1) {
                throw new AssertionError(label + " edge Lipschitz certificate");
            }
        }
        for (int vertex = 0; vertex < vertices; vertex++) {
            if (vertex == source || distance[vertex] == -1) continue;
            boolean predecessor = false;
            for (int neighbor : graph.get(vertex)) {
                if (distance[neighbor] == distance[vertex] - 1) {
                    predecessor = true;
                    break;
                }
            }
            if (!predecessor) throw new AssertionError(label + " predecessor certificate");
        }
    }

    private static int[][] randomGraph(int vertices, Random random) {
        List<int[]> edges = new ArrayList<>();
        for (int left = 0; left < vertices; left++) {
            for (int right = left; right < vertices; right++) {
                if (random.nextInt(100) < 27) {
                    edges.add(new int[]{left, right});
                    if (random.nextInt(100) < 12) edges.add(new int[]{left, right});
                }
            }
        }
        for (int index = edges.size() - 1; index > 0; index--) {
            int swap = random.nextInt(index + 1);
            int[] temporary = edges.get(index);
            edges.set(index, edges.get(swap));
            edges.set(swap, temporary);
        }
        return edges.toArray(int[][]::new);
    }

    private static int[] permutation(int length, Random random) {
        int[] result = new int[length];
        for (int index = 0; index < length; index++) result[index] = index;
        for (int index = length - 1; index > 0; index--) {
            int swap = random.nextInt(index + 1);
            int temporary = result[index];
            result[index] = result[swap];
            result[swap] = temporary;
        }
        return result;
    }

    private static int[][] relabel(int[][] edges, int[] newLabel) {
        int[][] result = deepCopy(edges);
        for (int[] edge : result) {
            edge[0] = newLabel[edge[0]];
            edge[1] = newLabel[edge[1]];
        }
        return result;
    }

    private static int[][] deepCopy(int[][] edges) {
        if (edges == null) return null;
        int[][] copy = new int[edges.length][];
        for (int index = 0; index < edges.length; index++) {
            copy[index] = edges[index] == null ? null : Arrays.copyOf(edges[index], edges[index].length);
        }
        return copy;
    }

    private static void assertDistances(int[] expected, int vertices, int[][] edges,
                                        int source, String label) {
        int[] actual = unitWeightDistances(vertices, edges, source);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + " expected=" + Arrays.toString(expected)
                    + " actual=" + Arrays.toString(actual));
        }
    }

    private static void expectFailure(int vertices, int[][] edges, int source, String label) {
        try {
            unitWeightDistances(vertices, edges, source);
            throw new AssertionError(label + " should fail");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deterministicChecks() {
        int groups = 0;
        assertDistances(new int[]{0}, 1, new int[0][], 0, "singleton"); groups++;
        int[][] official = {{0, 1}, {0, 3}, {1, 2}, {3, 4}, {4, 5},
                {2, 6}, {5, 6}, {6, 7}, {6, 8}, {7, 8}};
        assertDistances(new int[]{0, 1, 2, 1, 2, 3, 3, 4, 4},
                9, official, 0, "official sample"); groups++;
        assertDistances(new int[]{1, 1, -1, 0}, 4,
                new int[][]{{0, 3}, {1, 3}}, 3, "nonzero source and unreachable"); groups++;
        assertDistances(new int[]{0, 1, 2, 2, -1, -1}, 6,
                new int[][]{{0, 0}, {0, 1}, {0, 1}, {1, 2}, {2, 3}, {1, 3}, {4, 5}},
                0, "self loop and parallel edges"); groups++;
        assertDistances(new int[]{3, 2, 2, 1, 0, 1, 2}, 7,
                new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 5}, {1, 5}, {5, 6}},
                4, "competing nonzero-source routes"); groups++;
        assertDistances(new int[]{-1, -1, 0, -1}, 4, new int[0][], 2, "edgeless"); groups++;
        int[][] complete = new int[10][2];
        int cursor = 0;
        for (int left = 0; left < 5; left++) {
            for (int right = left + 1; right < 5; right++) complete[cursor++] = new int[]{left, right};
        }
        assertDistances(new int[]{1, 1, 0, 1, 1}, 5, complete, 2, "complete graph"); groups++;
        assertDistances(new int[]{0, 1, 2, 1, 2}, 5,
                new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {3, 4}}, 0,
                "cycle shortcut"); groups++;
        int[][] reverseOrder = deepCopy(official);
        for (int left = 0, right = reverseOrder.length - 1; left < right; left++, right--) {
            int[] temporary = reverseOrder[left];
            reverseOrder[left] = reverseOrder[right];
            reverseOrder[right] = temporary;
        }
        assertDistances(unitWeightDistances(9, official, 0), 9, reverseOrder, 0,
                "edge-order independence"); groups++;

        int vertices = 50_000;
        int[][] chain = new int[vertices - 1][2];
        for (int vertex = 0; vertex + 1 < vertices; vertex++) {
            chain[vertex] = new int[]{vertex, vertex + 1};
        }
        int[] chainDistance = unitWeightDistances(vertices, chain, 0);
        if (chainDistance[vertices - 1] != vertices - 1) throw new AssertionError("long chain");
        groups++;

        int[][] owned = {{0, 1}, {1, 2}, {2, 2}};
        int[][] before = deepCopy(owned);
        unitWeightDistances(3, owned, 0);
        if (!Arrays.deepEquals(owned, before)) throw new AssertionError("input mutation");
        groups++;

        expectFailure(1, null, 0, "null edges"); groups++;
        expectFailure(0, new int[0][], 0, "zero vertices"); groups++;
        expectFailure(2, new int[0][], -1, "negative source"); groups++;
        expectFailure(2, new int[0][], 2, "source above range"); groups++;
        expectFailure(2, new int[][]{null}, 0, "null row"); groups++;
        expectFailure(2, new int[][]{{0}}, 0, "short row"); groups++;
        expectFailure(2, new int[][]{{0, 1, 1}}, 0, "long row"); groups++;
        expectFailure(2, new int[][]{{0, 2}}, 0, "endpoint above range"); groups++;
        expectFailure(2, new int[][]{{-1, 1}}, 0, "negative endpoint"); groups++;
        if (groups != 20) throw new AssertionError("group count=" + groups);
    }

    private static long randomizedChecks() {
        Random random = new Random(0xBF528L);
        long checks = 0;
        for (int trial = 0; trial < 20_000; trial++) {
            int vertices = 1 + random.nextInt(9);
            int[][] edges = randomGraph(vertices, random);
            int source = random.nextInt(vertices);
            int[][] before = deepCopy(edges);
            int[] actual = unitWeightDistances(vertices, edges, source);

            if (!Arrays.equals(actual, floydWarshallOracle(vertices, edges, source))) {
                throw new AssertionError("Floyd-Warshall trial=" + trial);
            }
            checks++;
            assertCertificate(vertices, edges, source, actual, "trial=" + trial);
            checks++;
            if (!Arrays.deepEquals(edges, before)) throw new AssertionError("mutation trial=" + trial);
            checks++;

            int[] newLabel = permutation(vertices, random);
            int[] relabeled = unitWeightDistances(vertices, relabel(edges, newLabel), newLabel[source]);
            for (int oldVertex = 0; oldVertex < vertices; oldVertex++) {
                if (actual[oldVertex] != relabeled[newLabel[oldVertex]]) {
                    throw new AssertionError("relabel trial=" + trial);
                }
            }
            checks++;
        }
        return checks;
    }

    public static void main(String[] args) {
        deterministicChecks();
        long checks = randomizedChecks();
        System.out.println("PASS GraphUnitWeightShortestPathContracts groups=20 trials=20000 checks="
                + checks);
    }
}
