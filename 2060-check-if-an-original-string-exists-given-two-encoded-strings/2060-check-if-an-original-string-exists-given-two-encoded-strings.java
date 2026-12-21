class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        int n1 = c1.length, n2 = c2.length;
        // diff ranges from -999 to +999, shifted by +1000 to fit in [0, 2000]
        boolean[][][] visited = new boolean[n1 + 1][n2 + 1][2001];
        return dfs(0, 0, 0, c1, c2, visited);
    }

    private boolean dfs(int i, int j, int diff, char[] c1, char[] c2, boolean[][][] visited) {
        int n1 = c1.length, n2 = c2.length;
        // Base case: both strings finished and lengths match
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        // If already explored this state and didn't return true, prune it
        if (visited[i][j][diff + 1000]) {
            return false;
        }
        visited[i][j][diff + 1000] = true;

        // 1. If s1[i] is a digit, expand all possible numbers (up to 3 digits)
        if (i < n1 && Character.isDigit(c1[i])) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(c1[k]); k++) {
                val = val * 10 + (c1[k] - '0');
                if (dfs(k + 1, j, diff - val, c1, c2, visited)) {
                    return true;
                }
            }
            return false;
        }

        // 2. If s2[j] is a digit, expand all possible numbers (up to 3 digits)
        if (j < n2 && Character.isDigit(c2[j])) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(c2[k]); k++) {
                val = val * 10 + (c2[k] - '0');
                if (dfs(i, k + 1, diff + val, c1, c2, visited)) {
                    return true;
                }
            }
            return false;
        }

        // 3. Neither current char is a digit: match using diff
        if (diff == 0) {
            if (i < n1 && j < n2 && c1[i] == c2[j]) {
                return dfs(i + 1, j + 1, 0, c1, c2, visited);
            }
        } else if (diff < 0) {
            // s1 has extra wildcard length; consume one letter from s2
            if (j < n2) {
                return dfs(i, j + 1, diff + 1, c1, c2, visited);
            }
        } else {
            // s2 has extra wildcard length; consume one letter from s1
          if (i < n1) {
                return dfs(i + 1, j, diff - 1, c1, c2, visited);
            }
        }

        return false;
    }
}