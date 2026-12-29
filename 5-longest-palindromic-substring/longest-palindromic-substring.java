class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();

        boolean[][] dp = new boolean[n + 1][n + 1];

        for(int i = 0 ; i < n ; i++){
            dp[i][i] = true;
        }

        int start = 0;
        int maxLen = 1;

        for(int len = 2 ; len <= n ; len++){
            for(int i = 0 ; i + len - 1 < n ; i++){
                int j = i + len - 1;

                if(len == 2 && s.charAt(i) == s.charAt(j)){
                    dp[i][j] = true;
                    if(len > maxLen){
                        start = i;
                        maxLen = len;
                    }
                }

                else if(len >= 3 && s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1]){
                    dp[i][j] = true;

                    if(len > maxLen){
                        start = i;
                        maxLen = len;
                    }
                }
            }
        }

        return s.substring(start , start + maxLen);

    }
}