class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;

        Set<Integer>st = new HashSet<>();

        for(int num : nums) st.add(num);

        int maxLen = 0;

        for(int num : st){
            int curr = num;
            if(!st.contains(curr - 1)){
                int len = 0;

                while(st.contains(curr)){
                    len++;
                    curr++;
                }
                maxLen = Math.max(len , maxLen);
            }
        }
        return maxLen;
    }
}