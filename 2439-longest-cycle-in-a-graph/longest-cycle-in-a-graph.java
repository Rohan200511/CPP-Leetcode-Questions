class Solution {


    public int dfs(int[] edges , int n , boolean[] vis , boolean[] recPath , int[] count , int u){
        vis[u] = true;
        recPath[u] = true;

        int v = edges[u];

        int ans = -1;

        if(v != -1 && !vis[v]){
            count[v] = count[u] + 1;
            ans = Math.max(ans , dfs(edges , n , vis , recPath , count , v));
        }
        else if(v != -1 && recPath[v]){
            ans = Math.max(ans , count[u] - count[v] + 1);
        }

        recPath[u] = false;
        return ans;
    }

    public int longestCycle(int[] edges) {
        int n = edges.length;

        boolean[] vis = new boolean[n];
        boolean[] recPath = new boolean[n];
        int[] count = new int[n];

        int ans = -1;

        for(int i = 0 ; i < n ; i++){
            if(!vis[i])
                ans = Math.max(ans , dfs(edges , n , vis , recPath , count , i));
        }

        return ans;
    }
}