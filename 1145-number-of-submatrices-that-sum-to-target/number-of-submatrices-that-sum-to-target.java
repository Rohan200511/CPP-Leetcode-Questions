class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int[][] pref = new int[n][m];

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                pref[i][j] = matrix[i][j];

                if(i > 0) pref[i][j] += pref[i - 1][j];
                if(j > 0) pref[i][j] += pref[i][j - 1];
                if(i > 0 && j > 0) pref[i][j] -= pref[i - 1][j - 1];
            }
        }

        int ans = 0;

        for(int r1 = 0 ; r1 < n ; r1++){
            for(int c1 = 0 ; c1 < m ; c1++){
                for(int r2 = r1 ; r2 < n ; r2++){
                    for(int c2 = c1 ; c2 < m ; c2++){
                        int sum = pref[r2][c2];

                        if(r1 > 0) sum -= pref[r1 - 1][c2];
                        if(c1 > 0) sum -= pref[r2][c1 - 1];
                        if(r1 > 0 && c1 > 0) sum += pref[r1 - 1][c1 - 1];

                        if(sum == target) ans++;
                    }
                }
            }
        }
        return ans;
    }
}