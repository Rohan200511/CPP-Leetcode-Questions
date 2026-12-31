class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] arr = new int[nums.length + 2];
        arr[0] = 1;
        arr[arr.length - 1] = 1;

        for (int i = 0; i < nums.length; i++) {
            arr[i + 1] = nums[i];
        }
        

        int[][] dp = new int[n + 2][n + 2];

        for(int len = 1 ; len <= n ; len++){
            for(int i = 1 ; i + len - 1 <= n ; i++){
                int j = i + len - 1;

                dp[i][j] = Integer.MIN_VALUE;

                for(int k = i ; k <= j ; k++){
                    int coins = dp[i][k - 1] + dp[k + 1][j] + arr[i - 1] * arr[k] * arr[j + 1];
                    dp[i][j] = Math.max(coins , dp[i][j]);
                }
            }
        }

        return dp[1][n];
    }
}