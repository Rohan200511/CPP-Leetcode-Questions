class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();

        int maxLen = 0;

        Set<Character>st = new HashSet<>();

        int left = 0;

        for(int right = 0 ; right < n ; right++){

            while(st.contains(s.charAt(right))){
                st.remove(s.charAt(left));
                left++;
            }

            st.add(s.charAt(right));

            maxLen = Math.max(maxLen , right - left + 1);
        }

        return maxLen;
    }
}