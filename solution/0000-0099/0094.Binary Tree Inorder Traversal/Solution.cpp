// clang-format off
// ============================================================================
// 94. 二叉树的中序遍历 - 方法一：递归遍历
//
// 【算法思路】
// 二叉树的中序遍历定义为按照「左子树 -> 根节点 -> 右子树」的顺序访问所有节点。
// 使用递归函数 dfs(root)：若当前节点为空则直接返回；否则先递归遍历 root.left，再将 root.val 加入结果数组，最后递归遍历 root.right。
//
// 【图示推演】
// 示例：root = [1, null, 2, 3]
//     1
//      ╲
//       2
//      ╱
//     3
// 执行顺序：dfs(1) -> 左子树空 -> 记录 1 -> dfs(2) -> dfs(3) -> 左空记录 3 -> 右空 -> 返回记录 2 -> 右空
// 遍历结果：[1, 3, 2]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好访问一次；空间复杂度：O(n)，取决于递归调用栈深度。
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
    vector<int> inorderTraversal(TreeNode* root) {
        vector<int> ans;
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return;
            }
            // 先递归遍历左子树
            dfs(root->left);
            // 左子树遍历完成后记录当前根节点值
            ans.push_back(root->val);
            // 最后递归遍历右子树
            dfs(root->right);
        };
        dfs(root);
        return ans;
    }
};