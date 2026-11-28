class Solution {
    public int findDuplicate(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int idx = Math.abs(nums[i]) - 1;
            if (nums[idx] < 0) {
                if(Math.abs(nums[idx]) == idx+1){
                    return idx+1;
                }
            } else {
                nums[idx] = -nums[idx];
            }
        }
        return 0;
    }
}