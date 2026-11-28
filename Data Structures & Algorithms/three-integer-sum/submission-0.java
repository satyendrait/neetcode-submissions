class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList();
        Set<String> unique = new HashSet();
        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> tripplet = new ArrayList();
                        tripplet.add(nums[i]);
                        tripplet.add(nums[j]);
                        tripplet.add(nums[k]);
                        Collections.sort(tripplet);
                        if (unique.add(tripplet.toString())) {
                            res.add(tripplet);
                        }
                    }
                }
            }
        }
        return res;
    }
}
