class Solution {
public:
    using P = pair<int , int>;
    const long long INF = 1e18;
    using Q = pair<long long, int>;
    
    vector<long long>dijkstra(int n , int src , unordered_map<int , vector<P>>& adj){

        vector<long long>dist(n , INF);

        priority_queue<Q, vector<Q>, greater<Q>> pq;

        pq.push({0 , src});
        dist[src] = 0;

        while(!pq.empty()){
            auto [d , u] = pq.top();
            pq.pop();

            if(d > dist[u]) continue;

            for(auto& it : adj[u]){
                int v = it.first;
                int wt = it.second;

                if(d + wt < dist[v]){
                    dist[v] = d + wt;
                    pq.push({dist[v] , v});
                }
            }
        }
        return dist;
    }

    long long minimumWeight(int n, vector<vector<int>>& edges, int src1, int src2, int dest) {
        unordered_map<int , vector<P>>adj(n) , revAdj(n);

        for(auto& edge: edges){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            adj[u].push_back({v , wt});
            revAdj[v].push_back({u , wt});
        }

        vector<long long>d1 = dijkstra(n , src1 , adj);
        vector<long long>d2 = dijkstra(n , src2 , adj);
        vector<long long>d3 = dijkstra(n , dest , revAdj);

        long long ans = INF;

        for(int i = 0 ; i < n ; i++){
            if(d1[i] == INF || d2[i] == INF || d3[i] == INF) continue;

            ans = min({ans , d1[i] + d2[i] + d3[i]});
        }
        return ans == INF ? -1 : ans;
    }
};