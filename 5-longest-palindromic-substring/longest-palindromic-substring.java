class Solution {

    public boolean isPalindrome(String s , int i , int j){
        while(i <= j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    public String longestPalindrome(String s) {
        int n = s.length();

        int start = -1;
        int maxLen = 0;

        for(int i = 0 ; i < n ; i++){
            for(int j = i ; j < n ; j++){
                int len = j - i + 1;

                if(isPalindrome(s, i ,j)){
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