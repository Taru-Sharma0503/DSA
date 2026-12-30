class Solution {
    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        List<Integer> redGraph[] = new ArrayList[n];
        List<Integer> blueGraph[] = new ArrayList[n];
        Queue<Integer> queue = new ArrayDeque<>();
        int path[] = new int[n];
        // visited[node][0] = arrived by red, visited[node][1] = arrived by blue
        boolean visited[][] = new boolean[n][2];
        Arrays.fill(path, Integer.MAX_VALUE);
        path[0] = 0;

        for (int i = 0; i < n; i++) {
            redGraph[i] = new ArrayList<>();
            blueGraph[i] = new ArrayList<>();
        }

        for (int[] edge : redEdges) {
            int x = edge[0];
            int y = edge[1];

            redGraph[x].add(y);
        }

        for (int[] edge : blueEdges) {
            int x = edge[0];
            int y = edge[1];

            blueGraph[x].add(y);
        }

        // Pass 1: start with red
        queue.add(0);
        boolean exploreRed = true;
        int pathSize = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            pathSize++;
            for (int i = 0; i < size; i++) {
                int src = queue.poll();
                if (exploreRed) {
                    for (int nbr : redGraph[src]) {
                        if (visited[nbr][0]) continue;
                        path[nbr] = Math.min(path[nbr], pathSize);
                        queue.add(nbr);
                        visited[nbr][0] = true;
                    }
                } else {
                    for (int nbr : blueGraph[src]) {
                        if (visited[nbr][1]) continue;
                        path[nbr] = Math.min(path[nbr], pathSize);
                        queue.add(nbr);
                        visited[nbr][1] = true;
                    }
                }
            }
            exploreRed = !exploreRed;
        }

        // Pass 2: start with blue
        visited = new boolean[n][2];
        queue.add(0);
        exploreRed = false;
        pathSize = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            pathSize++;
            for (int i = 0; i < size; i++) {
                int src = queue.poll();
                if (exploreRed) {
                    for (int nbr : redGraph[src]) {
                        if (visited[nbr][0]) continue;
                        path[nbr] = Math.min(path[nbr], pathSize);
                        queue.add(nbr);
                        visited[nbr][0] = true;
                    }
                } else {
                    for (int nbr : blueGraph[src]) {
                        if (visited[nbr][1]) continue;
                        path[nbr] = Math.min(path[nbr], pathSize);
                        queue.add(nbr);
                        visited[nbr][1] = true;
                    }
                }
            }
            exploreRed = !exploreRed;
        }

        for (int i = 0; i < n; i++) {
            if (path[i] == Integer.MAX_VALUE)
                path[i] = -1;
        }

        return path;
    }
}