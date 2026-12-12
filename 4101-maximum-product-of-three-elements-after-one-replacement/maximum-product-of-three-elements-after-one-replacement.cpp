class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        int n = nums.size();

        long long ans = 0;

        long long largest = 0 , second_largest = 0;

        for(int num : nums){
            if(abs(num) >= abs(largest)) {
                second_largest = largest;
                largest = num;
            }
            else if(abs(num) > abs(second_largest) && abs(num) <= abs(largest)){
                second_largest = num;
            }
        }

        ans = (long long)largest * second_largest;

        if(ans > 0) ans *= 1e5;
        else ans *= -1e5;

        return ans;
    }
};