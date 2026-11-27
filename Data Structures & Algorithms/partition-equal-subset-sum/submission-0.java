class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        if (sum % 2 != 0) return false;

        int target = sum / 2;
        return isPossible(nums, 0, target);
    }

    private boolean isPossible(int[] nums, int i, int target) {
        if (target == 0) return true;
        if (target < 0 || i  >= nums.length) return false;

        return isPossible(nums, i+1, target-nums[i]) || isPossible(nums, i+1, target);    
    }
}
