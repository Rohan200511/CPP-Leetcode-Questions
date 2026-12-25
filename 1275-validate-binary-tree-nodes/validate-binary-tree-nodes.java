class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        
        int[] indegree = new int[n];
        
        for(int i = 0 ; i < n ; i++){
            if(leftChild[i] != -1) indegree[leftChild[i]]++;
            if(rightChild[i] != -1) indegree[rightChild[i]]++;
        }

        int root = -1;

        for(int i = 0 ; i < n ; i++){
            if(indegree[i] > 1) return false;

            if(indegree[i] == 0){
                if(root != -1) return false;

                root = i;
            }
        }

        if(root == -1) return false;

        Queue<Integer> q = new ArrayDeque<>();
        int count = 0;
        q.offer(root);

        while(!q.isEmpty()){
            int curr = q.poll();
            count++;

            if(leftChild[curr] != -1) q.offer(leftChild[curr]);
            if(rightChild[curr] != -1) q.offer(rightChild[curr]);
        }

        return count == n;
    }
}