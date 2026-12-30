class Solution {
    public int findCheapestPrice(int n, int[][] flights,
                                 int src, int dst, int k) {

        List<List<int[]>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : flights){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new int[]{v, wt});
        }

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{src, 0});
        dist[src] = 0;

        int level = 0;

        while(!q.isEmpty() && level <= k){

            int size = q.size();

            while(size-- > 0){

                int[] curr = q.poll();
                int u = curr[0];
                int cost = curr[1];

                for(int[] nei : adj.get(u)){
                    int v = nei[0];
                    int wt = nei[1];

                    if(cost + wt < dist[v]){
                        dist[v] = cost + wt;
                        q.offer(new int[]{v, dist[v]});
                    }
                }
            }

            level++;
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}