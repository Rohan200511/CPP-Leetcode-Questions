class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < times.length; i++){
            int u = times[i][0];
            int v = times[i][1];
            int wt = times[i][2];

            adj.get(u).add(new int[]{v, wt});
        }

        PriorityQueue<int[]>pq = new PriorityQueue<>((a , b) -> Integer.compare(a[0] , b[0]));
        int[] dist = new int[n + 1];
        Arrays.fill(dist , Integer.MAX_VALUE);

        pq.offer(new int[]{0 , k});
        dist[k] = 0;

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int u = curr[1];
            int d = curr[0];

            if(dist[u] < d) continue;

            for(int[] nei : adj.get(u)){
                int v = nei[0];
                int wt = nei[1];

                if(d + wt < dist[v]){
                    dist[v] = d + wt;
                    pq.offer(new int[]{dist[v] , v});
                }
            }
        }

        int ans = -1;

        for(int i = 1; i <= n; i++){
            if(dist[i] == Integer.MAX_VALUE) return -1;
            ans = Math.max(ans, dist[i]);
        }

        return ans;

    }
}