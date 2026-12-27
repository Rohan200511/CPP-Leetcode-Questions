class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] vis = new boolean[n][m];

        int ans = 0;

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == 2){
                    q.offer(new int[]{i , j , 0});
                    vis[i][j] = true;
                }
            }
        }

        int[][] dirs = new int[][]{
            {-1 , 0} , {0 , -1} , {0 , 1} , {1 , 0}
        };

        while(!q.isEmpty()){
            int[] curr = q.poll();

            ans = Math.max(ans , curr[2]);

            for(int[] dir : dirs){
                int nr = curr[0] + dir[0];
                int ny = curr[1] + dir[1];
                int newTime = curr[2] + 1;

                if(nr < n && nr >= 0 && ny < m && ny >= 0 && !vis[nr][ny] && grid[nr][ny] == 1){
                    q.offer(new int[]{nr , ny , newTime});
                    vis[nr][ny] = true;
                }
            }

        }

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == 1 && !vis[i][j]) return -1;
            }
        }

        return ans;
    }
}