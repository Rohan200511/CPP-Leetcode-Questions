/*
class Node {
  public:
    int data;
    Node* left;
    Node* right;
    Node(int x) {
        data = x;
        left = right = nullptr;
    }
};
*/

class Solution {
  public:
    Node* createTree(vector<int>& parent) {
        // code here
        int n = parent.size();
        
        Node* root = nullptr;
        
        vector<Node*> nodes(n);
        
        for(int i = 0 ; i < n ; i++){
            nodes[i] = new Node(i);
        }
        
        for(int i = 0 ; i < n ; i++){
            if(parent[i] == -1){
                root = nodes[i];
            }
            
            else{
                int p = parent[i];
                Node* child = nodes[i];
                Node* par = nodes[p];
                
                
                if(par->left == nullptr) par->left = child;
                else par->right = child;
            }
            
        }
        return root;
    }
};
