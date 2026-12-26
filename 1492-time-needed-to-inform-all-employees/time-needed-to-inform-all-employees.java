class Solution {
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        Map<Integer , List<Integer>>adj = new HashMap<>();

        for(int i = 0 ; i < n ; i++){
            adj.put(i , new ArrayList<>());
        }

        for(int i = 0 ; i < n ; i++){
            if(manager[i] == -1) continue;

            adj.get(manager[i]).add(i); 
        }

        Queue<int[]>q = new ArrayDeque<>();
        q.offer(new int[]{headID , informTime[headID]});
        int ans = informTime[headID];

        while(!q.isEmpty()){
            int[] curr = q.poll();

            for(int it : adj.get(curr[0])){
                int newTime = curr[1] + informTime[it];
                ans = Math.max(ans , newTime);

                q.offer(new int[]{it , newTime});
            }
        }
        return ans;
    }
}