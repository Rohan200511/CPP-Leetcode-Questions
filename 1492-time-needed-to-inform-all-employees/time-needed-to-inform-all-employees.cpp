class Solution {
public:
    int numOfMinutes(int n, int headID, vector<int>& manager, vector<int>& informTime) {
        unordered_map<int , vector<int>>adj(n + 1);

        for(int i = 0 ; i < n ; i++){
            if(manager[i] == -1) continue;

            adj[manager[i]].push_back(i);
        }

        queue<pair<int , int>>q;
        q.push({headID , informTime[headID]});
        int ans = informTime[headID];

        while(!q.empty()){
            auto [node , time] = q.front();
            q.pop();

            if(!adj[node].empty()){
                for(int it : adj[node]){
                    int newTime = time + informTime[it];
                    ans = max(ans , newTime);

                    q.push({it , newTime});
                }
            }
        }
        return ans;
    }
};