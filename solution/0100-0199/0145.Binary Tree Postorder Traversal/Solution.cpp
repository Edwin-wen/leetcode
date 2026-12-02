// clang-format off
// ============================================================================
// 145. 二叉树的后序遍历 - 方法一：递归
//
// 【算法思路】
// 后序遍历的访问顺序为「左子树 -> 右子树 -> 根节点」。
// 按递归定义先分别遍历左子树与右子树，最后才将当前根节点值加入结果列表。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
//     1
//      ╲
//       2
//      ╱
//     3
// dfs(1): 先 dfs(null) -> 再 dfs(2) -> 最后记 1
// dfs(2): 先 dfs(3) (记 3) -> 再 dfs(null) -> 最后记 2
// 回溯到 1 记录 1 => ans = [3, 2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点访问一次。
// 空间复杂度：O(n)，递归栈深度最坏为树高 n。
// ============================================================================
// clang-format on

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
    vector<int> postorderTraversal(TreeNode* root) {
        vector<int> ans;
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            // 空节点直接返回
            if (!root) {
                return;
            }
            // 先递归遍历左子树与右子树
            dfs(root->left);
            dfs(root->right);
            // 后序位置：左右子树均处理完后再记录根节点值
            ans.push_back(root->val);
        };
        dfs(root);
        return ans;
    }
};