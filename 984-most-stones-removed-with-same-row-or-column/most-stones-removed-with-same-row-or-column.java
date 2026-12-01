class Solution {
    public int removeStones(int[][] stones) {
        int n = stones.length, uniqueParents = 0;
        int parent[] = new int[n];
        int size[] = new int[n];

        HashMap<Integer, Integer> rowMap = new HashMap<>();
        HashMap<Integer, Integer> colMap = new HashMap<>();

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (int i = 0; i < n; i++) {
            int row = stones[i][0];
            int col = stones[i][1];

            if (rowMap.containsKey(row)) {
                union(stones, i, rowMap.get(row), parent, size);
            } else {
                rowMap.put(row, i);
            }

            if (colMap.containsKey(col)) {
                union(stones, i, colMap.get(col), parent, size);
            } else {
                colMap.put(col, i);
            }
        }

        for (int i = 0; i < n; i++) {
            if (find(i, parent) == i)
                uniqueParents++;
        }

        return n - uniqueParents;
    }

    public boolean union(int[][] stones, int a, int b, int parent[], int[] size) {
        int rootA = find(a, parent);
        int rootB = find(b, parent);

        if (rootA == rootB)
            return false;

        if (size[rootA] <= size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        } else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }

        return true;
    }

    public int find(int i, int[] parent) {
        if (parent[i] != i)
            parent[i] = find(parent[i], parent);
        return parent[i];
    }
}
