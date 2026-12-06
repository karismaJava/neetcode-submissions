class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> sum = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int remainingValue = target - nums[i];
            if (sum.containsKey(remainingValue)) {
                return new int[] {sum.get(remainingValue), i};
            }
            sum.put(nums[i], i);
        }
        return null;
    }
}
