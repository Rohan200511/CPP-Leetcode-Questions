class Solution {
public:
    string replaceDigits(string s) {
        int n = s.length();

        for(int i = 0 ; i < n ; i++){
            if(isdigit(s[i])){
                char c = s[i - 1];
                int jump = s[i] - '0';

                s[i] = c + jump;
            }
        }
        return s;
    }
};