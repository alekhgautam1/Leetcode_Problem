import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

       List<Integer>[] itemGraph = new ArrayList[n];
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        List<Integer>[] groupGraph = new ArrayList[totalGroups];
        int[] groupInDegree = new int[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
               itemGraph[prev].add(curr);
                itemInDegree[curr]++;

            
                int prevGroup = group[prev];
                if (prevGroup != currGroup) {
                    groupGraph[prevGroup].add(currGroup);
                    groupInDegree[currGroup]++;
                }
            }
        }

       int[] sortedGroups = topoSort(groupGraph, groupInDegree, totalGroups);
        if (sortedGroups.length == 0) return new int[0];

        int[] sortedItems = topoSort(itemGraph, itemInDegree, n);
        if (sortedItems.length == 0) return new int[0];

     
        List<Integer>[] groupedItems = new ArrayList[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupedItems[i] = new ArrayList<>();
        }
        for (int item : sortedItems) {
            groupedItems[group[item]].add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            for (int item : groupedItems[g]) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private int[] topoSort(List<Integer>[] graph, int[] inDegree, int count) {
        int[] queue = new int[count];
        int head = 0, tail = 0;

        for (int i = 0; i < count; i++) {
            if (inDegree[i] == 0) {
                queue[tail++] = i;
            }
        }

        int[] order = new int[count];
        int idx = 0;

        while (head < tail) {
            int curr = queue[head++];
            order[idx++] = curr;

            for (int next : graph[curr]) {
                if (--inDegree[next] == 0) {
                    queue[tail++] = next;
                }
            }
        }

       return idx == count ? order : new int[0];
    }
}