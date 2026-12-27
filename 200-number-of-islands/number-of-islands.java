class Solution {

    public void dfs(char[][] grid , int i , int j , boolean[][] vis , int n , int m){
        if(i >= n || i < 0 || j >= m || j < 0 || vis[i][j] || grid[i][j] == '0') return;
        vis[i][j] = true;

        dfs(grid , i + 1 , j , vis , n , m);
        dfs(grid , i , j + 1 , vis , n , m);
        dfs(grid , i - 1 , j , vis , n , m);
        dfs(grid , i , j - 1 , vis , n , m);

    }

    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];

        int ans = 0;

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(vis[i][j] == false && grid[i][j] == '1'){
                    dfs(grid , i , j , vis , n , m);
                    ans++;
                }
            }
        }
        return ans;
    }
}