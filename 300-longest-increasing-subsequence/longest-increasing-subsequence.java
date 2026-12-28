class Solution {

    int[][] dp;

    public int solve(int[] nums , int n , int i , int prev){
        if(i >= n) return 0;

        if(prev != -1 && dp[i][prev] != -1) return dp[i][prev];

        int take = 0;

        if(prev == -1 || nums[i] > nums[prev]){
            take = 1 + solve(nums , n , i + 1 , i);
        }

        int skip = solve(nums , n , i + 1 , prev);

        if(prev != -1) dp[i][prev] = Math.max(take , skip);

        return Math.max(take , skip);
    }

    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        dp = new int[n + 1][n + 1];

        for(int[] row : dp){
            Arrays.fill(row , -1);
        }

        return solve(nums , n , 0 , -1);
    }
}