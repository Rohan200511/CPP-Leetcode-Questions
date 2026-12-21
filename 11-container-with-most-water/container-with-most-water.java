class Solution {
    public int maxArea(int[] height) {
        int n = height.length;

        int ans = Integer.MIN_VALUE;

        int i = 0;
        int j = n - 1;

        while(i < j){
            int width = j - i;
            int heightt = (height[i] < height[j]) ? height[i] : height[j];

            ans = Integer.max(ans , width * heightt);

            if(height[i] < height[j]){
                i++;
            }
            else j--;
        }

        return ans;
    }
}