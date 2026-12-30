class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;

        List<List<int[]>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        // Create undirected weighted graph
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){

                int wt = Math.abs(points[i][0] - points[j][0])
                       + Math.abs(points[i][1] - points[j][1]);

                adj.get(i).add(new int[]{j, wt});
                adj.get(j).add(new int[]{i, wt});
            }
        }

        // Prim's Algorithm
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        boolean[] vis = new boolean[n];

        pq.offer(new int[]{0, 0}); // {weight, node}

        int ans = 0;
        int count = 0;

        while(!pq.isEmpty() && count < n){

            int[] curr = pq.poll();

            int wt = curr[0];
            int u = curr[1];

            if(vis[u]) continue;

            vis[u] = true;
            ans += wt;
            count++;

            for(int[] edge : adj.get(u)){

                int v = edge[0];
                int cost = edge[1];

                if(!vis[v]){
                    pq.offer(new int[]{cost, v});
                }
            }
        }

        return ans;
    }
}