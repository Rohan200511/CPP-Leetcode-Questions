class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int m = graph[0].length;

        int[] indegree = new int[n];
        Map<Integer , List<Integer>>adj = new HashMap<>();

        for(int i = 0 ; i < n ; i++){
            for(int node : graph[i]){
                adj.computeIfAbsent(node , k -> new ArrayList<>()).add(i);
            }
            indegree[i] = graph[i].length;
        }

        Queue<Integer>q = new ArrayDeque<>();
        List<Integer>ans = new ArrayList<>();

        for(int i = 0 ; i < n ; i++){
            if(indegree[i] == 0){
                q.offer(i);
                ans.add(i);
            }
        }

        while(!q.isEmpty()){
            int u = q.poll();

            for(int v : adj.getOrDefault(u, Collections.emptyList())){
                indegree[v]--;

                if(indegree[v] == 0){
                    q.offer(v);
                    ans.add(v);
                }
            }
        }
        Collections.sort(ans);

        return ans;
    }
}