class Solution {

    void solve(String digits , List<String>ans , int i , int n , String[] mp , StringBuilder curr){

        if(i == n){
            ans.add(curr.toString());
            return;
        }

        int ch = digits.charAt(i) - '0';

        for (char c : mp[ch].toCharArray()) {

            curr.append(c);

            solve(digits, ans, i + 1, n, mp, curr);

            curr.deleteCharAt(curr.length() - 1);
        }
    
    }

    public List<String> letterCombinations(String digits) {
        List<String>ans = new ArrayList<>();
        int n = digits.length();
        String[] mp = {"" , "" , "abc" , "def" , "ghi" , "jkl" , "mno" , "pqrs" , "tuv" , "wxyz"};
        StringBuilder curr = new StringBuilder();

        solve(digits , ans , 0 , n , mp , curr);
        return ans;
    }
}