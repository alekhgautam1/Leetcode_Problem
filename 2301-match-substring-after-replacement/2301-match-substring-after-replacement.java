class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        
   
        boolean[][] canReplace = new boolean[128][128];
        
         for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        
       for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
     
        char[] sArr = s.toCharArray();
        char[] subArr = sub.toCharArray();
        
       for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && canReplace[subArr[j]][sArr[i + j]]) {
                j++;
            }
            if (j == m) {
                return true;
            }
        }
        
        return false;
    }
}