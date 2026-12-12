import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Executable contracts and independent checks for Graph G-46: Disjoint Set Union. */
public final class GraphDisjointSetContracts {
    private GraphDisjointSetContracts() {}

    /**
     * A zero-based disjoint-set union with full path compression and union by size.
     * Representatives are deliberately not part of the semantic API.
     */
    static final class DisjointSet {
        private final int[] parent;
        private final int[] size;
        private int components;

        DisjointSet(int elementCount) {
            if (elementCount < 0) {
                throw new IllegalArgumentException("elementCount must be non-negative");
            }
            parent = new int[elementCount];
            size = new int[elementCount];
            components = elementCount;
            for (int element = 0; element < elementCount; element++) {
                parent[element] = element;
                size[element] = 1;
            }
        }

        int find(int element) {
            checkElement(element);
            return findValidated(element);
        }

        private int findValidated(int element) {
            int root = element;
            while (root != parent[root]) root = parent[root];

            while (element != root) {
                int next = parent[element];
                parent[element] = root;
                element = next;
            }
            return root;
        }

        boolean union(int first, int second) {
            checkElement(first);
            checkElement(second); // validate the complete request before compression mutates a path
            int firstRoot = findValidated(first);
            int secondRoot = findValidated(second);
            if (firstRoot == secondRoot) return false;

            // Size is the optimization. The smaller-root tie rule is only for reproducibility.
            if (size[firstRoot] < size[secondRoot]
                    || (size[firstRoot] == size[secondRoot] && firstRoot > secondRoot)) {
                int temporary = firstRoot;
                firstRoot = secondRoot;
                secondRoot = temporary;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
            components--;
            return true;
        }

        boolean connected(int first, int second) {
            checkElement(first);
            checkElement(second);
            return findValidated(first) == findValidated(second);
        }

        int componentSize(int element) {
            checkElement(element);
            return size[findValidated(element)];
        }

        int componentCount() {
            return components;
        }

        private void checkElement(int element) {
            if (element < 0 || element >= parent.length) {
                throw new IndexOutOfBoundsException(
                        "element " + element + " outside [0," + parent.length + ")");
            }
        }
    }

    /** Independent O(n) relabeling oracle: intentionally not a parent forest. */
    static final class RelabelOracle {
        private final int[] label;
        private int components;

        RelabelOracle(int elementCount) {
            label = new int[elementCount];
            components = elementCount;
            for (int element = 0; element < elementCount; element++) label[element] = element;
        }

        boolean union(int first, int second) {
            int firstLabel = label[first];
            int secondLabel = label[second];
            if (firstLabel == secondLabel) return false;
            int keep = Math.min(firstLabel, secondLabel);
            int replace = Math.max(firstLabel, secondLabel);
            for (int element = 0; element < label.length; element++) {
                if (label[element] == replace) label[element] = keep;
            }
            components--;
            return true;
        }

        boolean connected(int first, int second) {
            return label[first] == label[second];
        }

        int componentSize(int element) {
            int answer = 0;
            for (int candidate : label) if (candidate == label[element]) answer++;
            return answer;
        }

        int componentCount() {
            return components;
        }
    }

    public static void main(String[] args) {
        int deterministicGroups = 0;
        testZeroElements(); deterministicGroups++;
        testNegativeSizeRejected(); deterministicGroups++;
        testNegativeElementRejected(); deterministicGroups++;
        testHighElementRejected(); deterministicGroups++;
        testUnionValidationIsAtomic(); deterministicGroups++;
        testConnectedValidationIsAtomic(); deterministicGroups++;
        testSingleton(); deterministicGroups++;
        testTransitiveConnectivity(); deterministicGroups++;
        testComponentSize(); deterministicGroups++;
        testComponentCount(); deterministicGroups++;
        testDuplicateUnion(); deterministicGroups++;
        testSelfUnion(); deterministicGroups++;
        testDeterministicEqualSizeTie(); deterministicGroups++;
        testPathCompression(); deterministicGroups++;
        testQueryThroughNonRoot(); deterministicGroups++;
        testSelectedSourceExample(); deterministicGroups++;
        testThreeComponents(); deterministicGroups++;
        testIndependentInstances(); deterministicGroups++;
        testOrderIndependentPartition(); deterministicGroups++;
        testStarMerges(); deterministicGroups++;
        testLargeBoundary(); deterministicGroups++;
        long randomizedChecks = testSeededStreams(); deterministicGroups++;

        require(deterministicGroups == 22, "deterministic group count");
        require(randomizedChecks == 80_000L, "randomized check count");
        System.out.println("GraphDisjointSetContracts: 22 deterministic groups, "
                + "1,000,000-element boundary, and 20,000 seeded operation streams with "
                + "80,000 independent checks passed.");
    }

    private static void testZeroElements() {
        DisjointSet dsu = new DisjointSet(0);
        require(dsu.componentCount() == 0, "empty count");
        expect(IndexOutOfBoundsException.class, () -> dsu.find(0));
    }

    private static void testNegativeSizeRejected() {
        expect(IllegalArgumentException.class, () -> new DisjointSet(-1));
    }

    private static void testNegativeElementRejected() {
        DisjointSet dsu = new DisjointSet(2);
        expect(IndexOutOfBoundsException.class, () -> dsu.find(-1));
    }

    private static void testHighElementRejected() {
        DisjointSet dsu = new DisjointSet(2);
        expect(IndexOutOfBoundsException.class, () -> dsu.union(0, 2));
    }

    private static void testUnionValidationIsAtomic() {
        DisjointSet dsu = layeredForest();
        int[] before = dsu.parent.clone();
        expect(IndexOutOfBoundsException.class, () -> dsu.union(7, 8));
        require(java.util.Arrays.equals(before, dsu.parent),
                "invalid union must not compress its valid argument");
    }

    private static void testConnectedValidationIsAtomic() {
        DisjointSet dsu = layeredForest();
        int[] before = dsu.parent.clone();
        expect(IndexOutOfBoundsException.class, () -> dsu.connected(7, -1));
        require(java.util.Arrays.equals(before, dsu.parent),
                "invalid connected query must not compress its valid argument");
    }

    private static DisjointSet layeredForest() {
        DisjointSet dsu = new DisjointSet(8);
        dsu.union(0, 1);
        dsu.union(2, 3);
        dsu.union(0, 2);
        dsu.union(4, 5);
        dsu.union(6, 7);
        dsu.union(4, 6);
        dsu.union(0, 4);
        return dsu; // 7 still follows 7 -> 6 -> 4 -> 0 until a valid query compresses it
    }

    private static void testSingleton() {
        DisjointSet dsu = new DisjointSet(1);
        require(dsu.find(0) == 0 && dsu.componentSize(0) == 1, "singleton state");
    }

    private static void testTransitiveConnectivity() {
        DisjointSet dsu = new DisjointSet(4);
        dsu.union(0, 1);
        dsu.union(1, 2);
        require(dsu.connected(0, 2) && !dsu.connected(0, 3), "transitive connectivity");
    }

    private static void testComponentSize() {
        DisjointSet dsu = new DisjointSet(5);
        dsu.union(0, 1);
        dsu.union(3, 4);
        dsu.union(1, 4);
        require(dsu.componentSize(3) == 4, "size through a non-root");
    }

    private static void testComponentCount() {
        DisjointSet dsu = new DisjointSet(6);
        dsu.union(0, 1);
        dsu.union(2, 3);
        require(dsu.componentCount() == 4, "component count");
    }

    private static void testDuplicateUnion() {
        DisjointSet dsu = new DisjointSet(3);
        require(dsu.union(0, 1), "first union succeeds");
        int before = dsu.componentCount();
        require(!dsu.union(1, 0) && dsu.componentCount() == before, "duplicate is a no-op");
    }

    private static void testSelfUnion() {
        DisjointSet dsu = new DisjointSet(3);
        require(!dsu.union(2, 2) && dsu.componentCount() == 3, "self union");
    }

    private static void testDeterministicEqualSizeTie() {
        DisjointSet dsu = new DisjointSet(4);
        dsu.union(3, 2);
        dsu.union(1, 0);
        dsu.union(2, 0);
        require(dsu.find(3) == 0, "smaller root wins equal-size tie");
    }

    private static void testPathCompression() {
        DisjointSet dsu = new DisjointSet(8);
        dsu.union(0, 1);
        dsu.union(2, 3);
        dsu.union(0, 2);
        dsu.union(4, 5);
        dsu.union(6, 7);
        dsu.union(4, 6);
        dsu.union(0, 4);
        int root = dsu.find(7);
        require(dsu.parent[7] == root, "full compression of queried endpoint");
    }

    private static void testQueryThroughNonRoot() {
        DisjointSet dsu = new DisjointSet(6);
        dsu.union(0, 1);
        dsu.union(2, 3);
        dsu.union(0, 2);
        require(dsu.connected(1, 3), "queries find representatives first");
    }

    private static void testSelectedSourceExample() {
        DisjointSet dsu = new DisjointSet(4);
        dsu.union(1, 2);
        dsu.union(2, 3);
        require(dsu.find(1) == dsu.find(3), "selected source example");
    }

    private static void testThreeComponents() {
        DisjointSet dsu = new DisjointSet(5);
        dsu.union(0, 1);
        dsu.union(3, 4);
        require(dsu.componentCount() == 3, "three components remain");
    }

    private static void testIndependentInstances() {
        DisjointSet first = new DisjointSet(3);
        DisjointSet second = new DisjointSet(3);
        first.union(0, 1);
        require(first.connected(0, 1) && !second.connected(0, 1), "instance ownership");
    }

    private static void testOrderIndependentPartition() {
        int[][] edges = {{0, 1}, {2, 3}, {1, 2}, {4, 5}};
        DisjointSet forward = new DisjointSet(6);
        DisjointSet reverse = new DisjointSet(6);
        for (int[] edge : edges) forward.union(edge[0], edge[1]);
        for (int index = edges.length - 1; index >= 0; index--) {
            reverse.union(edges[index][0], edges[index][1]);
        }
        require(samePartition(forward, reverse, 6), "edge order changes shape, not partition");
    }

    private static void testStarMerges() {
        DisjointSet dsu = new DisjointSet(10_000);
        for (int element = 1; element < 10_000; element++) dsu.union(0, element);
        require(dsu.componentCount() == 1 && dsu.componentSize(9_999) == 10_000, "star merge");
    }

    private static void testLargeBoundary() {
        int elementCount = 1_000_000;
        DisjointSet dsu = new DisjointSet(elementCount);
        for (int element = 1; element < elementCount; element++) dsu.union(element - 1, element);
        require(dsu.componentCount() == 1 && dsu.componentSize(elementCount - 1) == elementCount,
                "million-element boundary");
    }

    private static long testSeededStreams() {
        Random random = new Random(0xD5_046L);
        long checks = 0L;
        for (int trial = 0; trial < 20_000; trial++) {
            int elementCount = 1 + random.nextInt(32);
            int operationCount = 1 + random.nextInt(64);
            List<int[]> operations = new ArrayList<>(operationCount);
            for (int operation = 0; operation < operationCount; operation++) {
                operations.add(new int[] {
                        random.nextInt(elementCount), random.nextInt(elementCount)
                });
            }

            DisjointSet dsu = new DisjointSet(elementCount);
            RelabelOracle oracle = new RelabelOracle(elementCount);
            for (int[] operation : operations) {
                boolean actual = dsu.union(operation[0], operation[1]);
                boolean expected = oracle.union(operation[0], operation[1]);
                require(actual == expected, "union result differs from relabel oracle");
            }

            int first = random.nextInt(elementCount);
            int second = random.nextInt(elementCount);
            require(dsu.connected(first, second) == oracle.connected(first, second),
                    "random connectivity oracle");
            checks++;
            require(dsu.componentSize(first) == oracle.componentSize(first), "random size oracle");
            checks++;
            require(dsu.componentCount() == oracle.componentCount(), "random count oracle");
            checks++;

            Collections.shuffle(operations, random);
            DisjointSet shuffled = new DisjointSet(elementCount);
            for (int[] operation : operations) shuffled.union(operation[0], operation[1]);
            require(samePartition(dsu, shuffled, elementCount), "operation-order metamorphism");
            checks++;
        }
        return checks;
    }

    private static boolean samePartition(DisjointSet first, DisjointSet second, int elementCount) {
        for (int left = 0; left < elementCount; left++) {
            for (int right = 0; right < elementCount; right++) {
                if (first.connected(left, right) != second.connected(left, right)) return false;
            }
        }
        return true;
    }

    private static void expect(Class<? extends Throwable> expected, Runnable action) {
        try {
            action.run();
        } catch (Throwable actual) {
            require(expected.isInstance(actual), "wrong exception: " + actual);
            return;
        }
        throw new AssertionError("expected " + expected.getSimpleName());
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
