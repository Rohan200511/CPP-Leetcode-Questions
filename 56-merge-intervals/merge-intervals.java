class Solution {
    public int[][] merge(int[][] intervals) {
        
        int n = intervals.length;

        Arrays.sort(intervals , (a , b) -> Integer.compare(a[0] , b[0]));

        Deque<int[]>ans = new ArrayDeque<>();

        for(int[] it : intervals){
            if(ans.isEmpty()|| ans.peekLast()[1] < it[0]) ans.offer(it);

            ans.getLast()[1] = Math.max(it[1] , ans.getLast()[1]);
        }

        return ans.toArray(new int[ans.size()][]);
    }
}