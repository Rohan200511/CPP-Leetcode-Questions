class Solution {

    int[] parent;
    int[] rank;

    public int find(int u){
        if(parent[u] == u) return u;

        return parent[u] = find(parent[u]);
    }

    public void unite(int u , int v){
        int uP = find(u);
        int vP = find(v);

        if(uP == vP) return;

        if(rank[uP] < rank[vP]) parent[uP] = vP;
        else if(rank[vP] < rank[uP]) parent[vP] = uP;

        else{
            rank[uP]++;
            parent[vP] = uP;
        }

    }

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int m = edges[0].length;

        parent = new int[n + 1];
        rank = new int[n + 1];

        for(int i = 1 ; i <= n ; i++){
            parent[i] = i;
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            int uP = find(u);
            int vP = find(v);

            if(uP != vP){
                unite(uP , vP);
            }
            else return new int[]{u , v};
        }

        return new int[]{-1 , -1};
    }
}