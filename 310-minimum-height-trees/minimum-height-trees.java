class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer> graph[] = new ArrayList[n];
        List<Integer> ans = new ArrayList<>();
        int degree[] = new int[n];

        if (n == 1) {
            ans.add(0);
            return ans;
        }
        
        for (int i = 0; i < n; i++)
            graph[i] = new ArrayList<>();

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            graph[u].add(v);
            graph[v].add(u);
            degree[u]++;
            degree[v]++;
        }

        Queue<Integer> que = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (degree[i] == 1)
                que.add(i);
        }

        int remainingNodes = n;

        while (remainingNodes > 2) {
            int size = que.size();
            remainingNodes -= size;

            for (int i = 0; i < size; i++) {
                int node = que.poll();

                for (int nbr : graph[node]) {
                    degree[nbr]--;

                    if (degree[nbr] == 1)
                        que.add(nbr);
                }
            }
        }

        ans.addAll(que);
        return ans;
    }
}