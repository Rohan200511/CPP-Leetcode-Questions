class Solution {
public:
    bool validateBinaryTreeNodes(int n, vector<int>& leftChild, vector<int>& rightChild) {
        
        vector<int>indegree(n , 0);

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
        
        queue<int>q;
        q.push(root);
        int count = 0;

        while(!q.empty()){
            int curr = q.front();
            q.pop();
            count++;
            if(leftChild[curr] != -1) q.push(leftChild[curr]);
            if(rightChild[curr] != -1) q.push(rightChild[curr]);
        }

        return count == n;
    }
};