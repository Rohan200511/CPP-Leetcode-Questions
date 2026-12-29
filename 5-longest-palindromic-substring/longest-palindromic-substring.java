class Solution {

    String[][] dp;

    public boolean isPalindrome(String s , int i , int j){
        while(i <= j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    public String solve(String s , int i , int j){
        if(i > j) return "";

        if(dp[i][j] != null) return dp[i][j];

        if(isPalindrome(s , i , j)){
            return dp[i][j] = s.substring(i , j + 1);
        }

        String left = solve(s , i + 1 , j);
        String right = solve(s , i , j - 1);

        return dp[i][j] = (left.length() > right.length()) ? left : right;
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        dp = new String[n][n];
        return solve(s , 0 , n - 1);
    }
}