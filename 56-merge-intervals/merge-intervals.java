class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;

        Deque<int[]> ans = new ArrayDeque<>();

        Arrays.sort(intervals , 
            (a , b) -> Integer.compare(a[0] , b[0])
        );

        for(int[] interval : intervals){
            if(ans.isEmpty() || ans.peekLast()[1] < interval[0]){
                ans.offer(interval);
            }
            else{
                ans.peekLast()[1] = Math.max(interval[1] , ans.peekLast()[1]);
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}