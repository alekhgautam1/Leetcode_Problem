import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;
        
       int[] nodes = new int[2 * m];
        for (int i = 0; i < m; i++) {
            nodes[2 * i] = pairs[i][0];
            nodes[2 * i + 1] = pairs[i][1];
        }
        Arrays.sort(nodes);
        
       int v = 0;
        for (int i = 0; i < 2 * m; i++) {
            if (i == 0 || nodes[i] != nodes[i - 1]) {
                nodes[v++] = nodes[i];
            }
        }
        
       int[] head = new int[v];
        Arrays.fill(head, -1);
        int[] to = new int[m];
        int[] next = new int[m];
        int[] outDeg = new int[v];
        int[] inDeg = new int[v];
        
        for (int i = 0; i < m; i++) {
            int u = Arrays.binarySearch(nodes, 0, v, pairs[i][0]);
            int w = Arrays.binarySearch(nodes, 0, v, pairs[i][1]);
            to[i] = w;
            next[i] = head[u];
            head[u] = i;
            outDeg[u]++;
            inDeg[w]++;
        }
    
        int startNode = 0;
        for (int i = 0; i < v; i++) {
            if (outDeg[i] - inDeg[i] == 1) {
                startNode = i;
                break;
            }
        }
        
       int[] stack = new int[m + 1];
        int top = 0;
        stack[top++] = startNode;
        
        int[] path = new int[m + 1];
        int pathIdx = 0;
        
        while (top > 0) {
            int curr = stack[top - 1];
            int edge = head[curr];
            if (edge != -1) {
                head[curr] = next[edge];
                stack[top++] = to[edge];
            } else {
            
                path[pathIdx++] = nodes[curr];
                top--;
            }
        }
        
       int[][] result = new int[m][2];
        for (int i = 0; i < m; i++) {
            result[i][0] = path[m - i];
            result[i][1] = path[m - i - 1];
        }
        
        return result;
    }
}