class Solution {
public:
    int longestOnes(vector<int>& nums, int k) {
        int n = nums.size();

        int left = 0;
        int maxLen = 0;
        int zeroes = 0;

        for(int r = 0 ; r < n ; r++){
            if(nums[r] == 0) zeroes++;

            while(zeroes > k){
                if(nums[left] == 0) zeroes--;
                left++;
            }

            maxLen = max(maxLen , r - left + 1);
        }

        return maxLen;
    }
};