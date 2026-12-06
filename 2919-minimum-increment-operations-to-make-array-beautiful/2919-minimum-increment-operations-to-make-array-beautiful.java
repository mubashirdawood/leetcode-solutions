class Solution {
    public long minIncrementOperations(int[] nums, int k) {
        long dp0 = Math.max(0, k - nums[0]);
        long dp1 = Math.max(0, k - nums[1]);
        long dp2 = Math.max(0, k - nums[2]);

        for (int i = 3; i < nums.length; i++) {
            long cur = Math.max(0, k - nums[i]) + Math.min(dp0, Math.min(dp1, dp2));
            dp0 = dp1;
            dp1 = dp2;
            dp2 = cur;
        }

        return Math.min(dp0, Math.min(dp1, dp2));
    }
}