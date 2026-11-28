class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        int[] res = new int[k];
        res[0] = nums[nums.length - 1];
        for (int i = nums.length - 1, j = 0; i > 0; i--) {
            if (j < k - 1 && res[j] > nums[i]) {
                j++;
                res[j] = nums[i];
            }
        }
        return res;
    }
}
