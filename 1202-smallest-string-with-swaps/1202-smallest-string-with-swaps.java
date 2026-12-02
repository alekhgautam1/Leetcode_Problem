import java.util.List;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        if (pairs == null || pairs.isEmpty()) {
            return s;
        }

        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

       for (List<Integer> pair : pairs) {
            union(parent, size, pair.get(0), pair.get(1));
        }

  
        char[] chars = s.toCharArray();
        int[][] counts = new int[n][26];
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            counts[root][chars[i] - 'a']++;
        }

      int[] nextChar = new int[n]; 
        char[] result = new char[n];

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            
            while (counts[root][nextChar[root]] == 0) {
                nextChar[root]++;
            }
            result[i] = (char) ('a' + nextChar[root]);
            counts[root][nextChar[root]]--;
        }

        return new String(result);
    }

    private int find(int[] parent, int i) {
        while (parent[i] != i) {
            parent[i] = parent[parent[i]]; 
            i = parent[i];
        }
        return i;
    }

    private void union(int[] parent, int[] size, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);
        if (rootA != rootB) {
            if (size[rootA] < size[rootB]) {
                parent[rootA] = rootB;
                size[rootB] += size[rootA];
            } else {
                parent[rootB] = rootA;
                size[rootA] += size[rootB];
            }
        }
    }
}