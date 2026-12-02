// clang-format off
// ============================================================================
// 1038. 从二叉搜索树到更大和树 - 方法一：递归
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历（左-根-右）是严格递增序列，因此反序中序遍历（右-根-左）恰好按节点值从大到小访问。
// 在反序中序遍历过程中维护累加和 s，每访问一个节点就将当前节点值加入 s，并将节点值更新为 s，即可一次性完成原地转换。
//
// 【图示推演】
// 示例 BST：  4
//           ╱   ╲
//          1     6
// 反序中序：6(s=6) -> 4(s=10) -> 1(s=11)
// 结果树：root=10, left=11, right=6
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为节点数，每个节点恰好访问一次。
// - 空间复杂度：O(n)，最坏情况下树退化为链表，递归栈深度为 O(n)。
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
    TreeNode* bstToGst(TreeNode* root) {
        int s = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root) {
            if (!root) {
                return;
            }
            // 反序中序遍历：先递归右子树
            dfs(root->right);
            // 累加当前节点值并原地更新为更大和
            s += root->val;
            root->val = s;
            // 再递归处理左子树
            dfs(root->left);
        };
        dfs(root);
        return root;
    }
};