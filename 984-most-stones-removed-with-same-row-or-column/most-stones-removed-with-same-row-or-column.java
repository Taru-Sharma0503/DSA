class Solution {
    public int removeStones(int[][] stones) {
        int n=stones.length,uniqueParents=0;
        int parent[]=new int[n];
        int size[]=new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }

        for(int i=1;i<n;i++){
            int row1=stones[i][0];
            int col1=stones[i][1];
            for(int j=0;j<i;j++){
                int row2=stones[j][0];
                int col2=stones[j][1];

                if(row1==row2 || col1==col2){
                    union(stones,i,j,parent,size);
                }
            }
        }

        for(int i=0;i<n;i++){
            if(parent[i]==i)
                uniqueParents++;
        }

        return n-uniqueParents;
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