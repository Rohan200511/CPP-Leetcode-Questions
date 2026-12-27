class Solution {

    int[][] dp;

    public int solve(int[] coins , int amt , int i){
        if(amt == 0) return 0;
        if(i >= coins.length || amt < 0) return (int)1e9;

        if(dp[i][amt] != -1) return dp[i][amt];

        int take = Integer.MAX_VALUE;

        if(coins[i] <= amt){
            take = 1 + solve(coins , amt - coins[i] , i);
        }

        int skip = solve(coins , amt  , i + 1);

        return dp[i][amt] = Math.min(take , skip);

    }

    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        dp = new int[n + 1][amount + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        int ans = solve(coins , amount , 0);

        return (ans == (int)1e9) ? -1 : ans;
    }
}