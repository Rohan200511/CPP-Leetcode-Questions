class Solution {
public:
    vector<int> arrayChange(vector<int>& nums, vector<vector<int>>& operations) {
        int n = nums.size();

        unordered_map<int , int>mp;

        for(int i = 0 ; i < n ; i++){
            mp[nums[i]] = i;
        }

        for(auto& it : operations){
            int a = it[0];
            int b = it[1];

            int ind = mp[a];
            mp.erase(a);
            mp[b] = ind;
        }

        vector<int>ans(n);

        for(auto& it : mp){
            int ele = it.first;
            int ind = it.second;

            ans[ind] = ele;
        }

        return ans;
    }
};