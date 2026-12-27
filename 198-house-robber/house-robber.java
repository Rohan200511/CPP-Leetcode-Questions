class Solution {

    int[] dp;

    public int solve(int[] nums , int n , int i){
        if(i >= n) return 0;
        if(dp[i] != -1) return dp[i];
        int take = solve(nums , n , i + 2) + nums[i];
        int skip = solve(nums , n , i + 1);

        return dp[i] = Math.max(take , skip);
    }
    
    public int rob(int[] nums) {
        int n = nums.length;
        dp = new int[n + 1];
        Arrays.fill(dp , -1);
        
        return solve(nums , n , 0);
    }
}