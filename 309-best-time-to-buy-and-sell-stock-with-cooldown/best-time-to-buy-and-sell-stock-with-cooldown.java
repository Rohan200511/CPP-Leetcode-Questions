class Solution {
    
    public int[][] dp = new int[5001][2];

    public int solve(int[] prices , int n , int i , boolean buy){
        if(i >= n) return 0;

        int state = buy ? 1 : 0;

        if(dp[i][state] != -1) return dp[i][state];

        int profit = 0;

        if(buy){
            int take = -prices[i] + solve(prices , n , i + 1 , !buy);
            int skip =  solve(prices , n , i + 1 , buy);
            profit = Math.max(profit , Math.max(take , skip));
        }

        else{
            int take = prices[i] + solve(prices , n , i + 2 , !buy);
            int skip = solve(prices , n , i + 1 , buy);
            profit = Math.max(profit , Math.max(take , skip));
        }

        return dp[i][state] = profit;
    }

    public int maxProfit(int[] prices) {
        int n = prices.length;

        for(int[] row : dp) Arrays.fill(row , -1);

        return solve(prices , n , 0 , true);
    }
}