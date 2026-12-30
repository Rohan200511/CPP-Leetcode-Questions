class Solution {
    public int findShortestCycle(int n, int[][] edges) {

        List<List<Integer>>adj = new ArrayList<>();

        for(int i = 0 ; i < n ; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int ans = Integer.MAX_VALUE;

        for(int node = 0 ; node < n ; node++){
            Queue<int[]>q = new LinkedList<>();
            int[] dist = new int[n];
            Arrays.fill(dist , -1);

            q.offer(new int[]{node , -1});
            dist[node] = 0;

            while(!q.isEmpty()){
                int[] it = q.poll();
                int curr = it[0];
                int par = it[1];

                for(int nei : adj.get(curr)){
                    if(dist[nei] != -1 && nei != par){
                        ans = Math.min(ans , dist[curr] + dist[nei] + 1);
                    }
                    else if(dist[nei] == -1){
                        dist[nei] = dist[curr] + 1;
                        q.offer(new int[]{nei , curr});
                    }
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}