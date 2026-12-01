class Solution {
public:

    vector<int>parent , rank;

    int find(int u){
        if(u == parent[u]) return u;

        return parent[u] = find(parent[u]);
    }

    
    void unite(int u, int v) {
        int uP = find(u);
        int vP = find(v);

        if (uP == vP) return;

        if (rank[uP] < rank[vP]) {
            parent[uP] = vP;
        }
        else if (rank[vP] < rank[uP]) {
            parent[vP] = uP;
        }
        else {
            parent[vP] = uP;
            rank[uP]++;
        }
    }


    vector<bool> friendRequests(int n, vector<vector<int>>& restrictions, vector<vector<int>>& requests) {

        parent.resize(n);
        rank.resize(n , 0);

        for(int i = 0 ; i < n ; i++) parent[i] = i;

        int m = requests.size();

        vector<bool>ans;

        for(auto& it : requests){
            int u = it[0];
            int v = it[1];

            int uP = find(u);
            int vP = find(v);

            if(uP == vP){
                ans.push_back(true);
                continue;
            }

            bool can = true;

            for(auto& r : restrictions){
                int a = find(r[0]);
                int b = find(r[1]);

                if((uP == a && vP == b) || (uP == b && vP == a)){
                    can = false;
                    break;
                }
            }

            if(can){
                unite(u , v);
                ans.push_back(true);
            }
            else ans.push_back(false);
            
        }
        return ans;
    }
};