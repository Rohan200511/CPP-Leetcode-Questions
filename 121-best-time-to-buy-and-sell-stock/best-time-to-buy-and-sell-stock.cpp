class Solution {
public:
    int maxProfit(vector<int>& prices) {
        int n = prices.size();
        int buyP = prices[0];
        int maxP = INT_MIN;

        for(int i = 1 ; i < n ; i++){
            buyP = min(buyP , prices[i]);
            maxP = max(maxP , prices[i] - buyP);
        }

        return maxP == INT_MIN ? 0 : maxP;
    }
};