class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

     
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

    
        int coverage = 0;
        int added = 0;
        int i = 0;

        while (i < n) {
            coverage += diff[i];
            if (coverage > 0) {
                i++;
                continue;
            }

           added++;
            int bulbPos = Math.min(n - 1, i + 1);
            int coverEnd = Math.min(n - 1, bulbPos + 1);

            int next = i + 1;
            while (next <= coverEnd) {
                coverage += diff[next];
                next++;
            }
            i = coverEnd + 1;
        }

        return added;
    }
}