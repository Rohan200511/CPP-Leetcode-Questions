class Solution {
public:

    void solve(string& digits , int i , int n , vector<string>& mp , vector<string>& ans , string curr){

        if(i == n){
            ans.push_back(curr);
            return;
        }

        int ch = digits[i] - '0';

        for(char c : mp[ch]){
            curr += c;
            solve(digits , i + 1 , n , mp , ans , curr);
            curr.pop_back();
        }

    }

    vector<string> letterCombinations(string digits) {
        int n = digits.length();
        vector<string>ans;

        vector<string>mp = {"" , "" , "abc" , "def" , "ghi" , "jkl" , "mno" , "pqrs" , "tuv" , "wxyz"};

        solve(digits , 0 , n , mp , ans , "");

        return ans;
    }
};