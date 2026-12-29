class Solution {
    
    void solve(int[] nums , int i , List<List<Integer>>ans , List<Integer>curr , int n){
        if(i >= n){
            ans.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[i]);
        solve(nums , i + 1 , ans , curr , n);
        curr.remove(curr.size() - 1);

        solve(nums , i + 1 , ans , curr , n);
    }

    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;

        List<List<Integer>>ans = new ArrayList<>();

        List<Integer>curr = new ArrayList<>();

        solve(nums , 0 , ans , curr , n);

        return ans;
    }
}