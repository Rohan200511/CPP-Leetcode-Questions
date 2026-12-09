class Solution {
public:
    int maxSideLength(vector<vector<int>>& mat, int threshold) {
        int n = mat.size();
        int m = mat[0].size();

        vector<vector<int>>pref(n , vector<int>(m , 0));

        for(int i = 0; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                int sum = mat[i][j];

                if(i > 0) sum += pref[i - 1][j];
                if(j > 0) sum += pref[i][j - 1];
                if(i > 0 && j > 0) sum -= pref[i - 1][j - 1];
                pref[i][j] = sum;
            }
        }

        int ans = 0;

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                int k = i;
                int l = j;

                while(k < n && l < m){
                    int sum = pref[k][l];

                    if(i > 0) sum -= pref[i - 1][l];
                    if(j > 0) sum -= pref[k][j - 1];

                    if(i > 0 && j > 0) sum += pref[i - 1][j - 1];

                    if(sum <= threshold) ans = max(ans , k - i + 1);
                    else break;

                    l++;
                    k++;
                }
            }
        }
        return ans;
    }
};