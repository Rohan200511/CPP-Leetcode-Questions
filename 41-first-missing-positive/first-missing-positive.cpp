class Solution {
public:
    int firstMissingPositive(vector<int>& nums) {
        int n = nums.size();

        vector<bool>arr(n + 2 , false);
        arr[0] = true;

        for(int num : nums){
            if(num > 0 && num <= n){
                arr[num] = true;
            }
        }

        for(int i = 0 ; i < arr.size() ; i++){
            if(arr[i] == false) return i;
        }

        return n + 1;
    }
};