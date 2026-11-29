class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = find(parent, requests[i][0]);
            int rootV = find(parent, requests[i][1]);

            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canConnect = true;
            for (int[] res : restrictions) {
                int rootX = find(parent, res[0]);
                int rootY = find(parent, res[1]);

                if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                    canConnect = false;
                    break;
                }
            }

            if (canConnect) {
                union(parent, rank, rootU, rootV);
                result[i] = true;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; 
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] rank, int root1, int root2) {
        if (rank[root1] < rank[root2]) {
            parent[root1] = root2;
        } else if (rank[root1] > rank[root2]) {
            parent[root2] = root1;
        } else {
            parent[root2] = root1;
            rank[root1]++;
        }
    }
}