class Solution {
    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        boolean blocked[][] = new boolean[m][n];
        boolean occupied[][] = new boolean[m][n];

        for (int[] guard : guards) {
            int r = guard[0];
            int c = guard[1];
            blocked[r][c] = true;
            occupied[r][c] = true;
        }

        for (int[] wall : walls) {
            int r = wall[0];
            int c = wall[1];
            blocked[r][c] = true;
            occupied[r][c] = true;
        }

        for (int[] guard : guards) {
            int r = guard[0];
            int c = guard[1];

            occupy(m, n, r, c + 1, 0, 1, occupied, blocked);
            occupy(m, n, r, c - 1, 0, -1, occupied, blocked);
            occupy(m, n, r + 1, c, 1, 0, occupied, blocked);
            occupy(m, n, r - 1, c, -1, 0, occupied, blocked);
        }

        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!occupied[i][j] && !blocked[i][j])
                    ans++;
            }
        }

        return ans;
    }

    public void occupy(int m, int n, int r, int c, int dr, int dc, boolean[][] occupied, boolean[][] blocked) {
        if (r >= m || r < 0 || c >= n || c < 0 || blocked[r][c])
            return;
        occupied[r][c] = true;
        occupy(m, n, r + dr, c + dc, dr, dc, occupied, blocked);
    }
}