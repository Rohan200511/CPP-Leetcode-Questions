class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        int n = bulbs.size();

        set<int>on;

        for(int b : bulbs){
            if(on.count(b)){
                on.erase(b);
            }
            else on.insert(b);
        }

        vector<int>ans(on.begin() , on.end());

        return ans;
    }
};