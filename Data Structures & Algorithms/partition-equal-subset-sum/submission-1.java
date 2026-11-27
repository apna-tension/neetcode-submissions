class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        if (sum % 2 != 0) return false;

        int target = sum / 2;
        boolean[][] dp = new boolean[nums.length+1][target+1];

        return isPossible(nums, 0, target, dp);
    }

    private boolean isPossible(int[] nums, int i, int target, boolean[][] dp) {
        if (target == 0) return true;
        if (target < 0 || i  >= nums.length) return false;
        
        if (dp[i][target]) return true;
        
        return dp[i][target] = isPossible(nums, i+1, target-nums[i], dp) || isPossible(nums, i+1, target, dp);    
    }
}
