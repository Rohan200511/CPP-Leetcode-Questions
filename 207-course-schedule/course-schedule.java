class Solution {

    boolean isCycle(int src , int n , int[][] prerequisites , boolean[] vis , boolean[] recPath){
        vis[src] = true;
        recPath[src] = true;

        for(int[] req : prerequisites){
            int u = req[1];
            int v = req[0];

            if(u == src){
                if(!vis[v]){
                    if(isCycle(v , n , prerequisites , vis , recPath)) return true;
                }
                else if(recPath[v]) return true;
            }
        }
        recPath[src] = false;
        return false;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int n = numCourses;

        boolean[] vis = new boolean[n];
        boolean[] recPath = new boolean[n];

        for(int i = 0 ; i < n ; i++){
            if(!vis[i]){
                if(isCycle(i , n , prerequisites , vis , recPath)) return false;;
            }
        }
        return true;
    }
}