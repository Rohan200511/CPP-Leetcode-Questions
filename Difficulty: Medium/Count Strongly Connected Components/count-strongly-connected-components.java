class Solution {

    public void dfsOrder(int u, ArrayList<ArrayList<Integer>> adj,
                         boolean[] vis, Stack<Integer> st) {

        vis[u] = true;

        for(int v : adj.get(u)){
            if(!vis[v]){
                dfsOrder(v, adj, vis, st);
            }
        }

        st.push(u);
    }

    public void dfs(int u, boolean[] vis,
                    ArrayList<ArrayList<Integer>> revAdj) {

        vis[u] = true;

        for(int v : revAdj.get(u)){
            if(!vis[v]){
                dfs(v, vis, revAdj);
            }
        }
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();

        for(int i = 0; i < V; i++){
            revAdj.add(new ArrayList<>());
        }

        // Reverse the graph
        for(int u = 0; u < V; u++){
            for(int v : adj.get(u)){
                revAdj.get(v).add(u);
            }
        }

        boolean[] vis = new boolean[V];
        Stack<Integer> st = new Stack<>();

        // Store DFS finishing order
        for(int i = 0; i < V; i++){
            if(!vis[i]){
                dfsOrder(i, adj, vis, st);
            }
        }

        Arrays.fill(vis, false);
        int count = 0;

        // DFS on reversed graph
        while(!st.isEmpty()){
            int node = st.pop();

            if(!vis[node]){
                dfs(node, vis, revAdj);
                count++;
            }
        }

        return count;
    }
}