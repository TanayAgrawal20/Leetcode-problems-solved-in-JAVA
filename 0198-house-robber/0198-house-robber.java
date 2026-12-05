class Solution {
    public int rob(int[] nums) {
        int [] dp = new int[nums.length + 1];
        Arrays.fill(dp, -1);

        int result = solve(dp, nums, nums.length-1);
        return result;
    }

    private int solve(int [] dp, int [] nums, int idx){
        if(idx == 0)  return nums[idx];
        if(idx < 0) return 0;

        if(dp[idx] != -1)  return dp[idx];

        int pick = nums[idx] + solve(dp, nums, idx - 2);
        int notPick = solve(dp, nums, idx-1);

        return dp[idx] = Math.max(pick, notPick);
    }
}