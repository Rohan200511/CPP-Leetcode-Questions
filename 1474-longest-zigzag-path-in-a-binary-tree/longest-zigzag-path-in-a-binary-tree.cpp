/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:

    int ans = -1e9;

    void solve(TreeNode* root, bool R, int len) {
        if (!root) return;

        ans = max(ans, len);

        if (R) {
            solve(root->right, false, len + 1);
            solve(root->left, true, 1);
        }
        else {
            solve(root->left, true, len + 1);
            solve(root->right, false, 1);
        }
    }

    int longestZigZag(TreeNode* root) {
        if(!root) return 0;

        bool dir = false;
        if(root->right) dir = true;

        solve(root , dir , 0);
        return ans;
    }
};