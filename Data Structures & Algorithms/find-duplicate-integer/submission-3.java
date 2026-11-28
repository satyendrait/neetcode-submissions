class Solution {
    public int findDuplicate(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int idx = nums[i] - 1;
            if(idx<0) continue;
            if (nums[idx] == -1) {
                return nums[i];
            } else {
                nums[idx] = -1;
            }
        }
        return 0;
    }
}