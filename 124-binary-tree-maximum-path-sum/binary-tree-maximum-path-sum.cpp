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

    int ans = INT_MIN;

    int solve(TreeNode* root){
        if(!root) return 0;

        int left = solve(root->left);
        int right = solve(root->right);

        int below = left + right + root->val;
        int only_root = root->val;
        int only_one = max(left , right) + root->val;

        ans = max({ans , below , only_root , only_one});

        return max({only_root , only_one});
    }

    int maxPathSum(TreeNode* root) {
        if(!root) return 0;
        solve(root);
        return ans;
    }
};