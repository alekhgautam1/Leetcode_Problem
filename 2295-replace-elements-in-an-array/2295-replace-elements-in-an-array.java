class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       int[] indexMap = new int[1000001];
        
        for (int i = 0; i < nums.length; i++) {
            indexMap[nums[i]] = i;
        }
        
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
           int idx = indexMap[oldVal];
            
            nums[idx] = newVal;
            indexMap[newVal] = idx;
        }
        
        return nums;
    }
}