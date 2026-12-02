// clang-format off
// ============================================================================
// 2331. 计算布尔二叉树的值 - 方法一：递归
// 【算法思路】
// 题目给定的是完整二叉树，每个节点要么是叶子节点（左右子树均为空，值为 0 或 1），要么是拥有两个子节点的逻辑运算节点（2=OR，3=AND）。
// 递归求值：若 root.left 为空，直接返回 root.val == 1；否则根据 root.val 是 2 还是 3，对左右子树的递归结果执行逻辑或（||）或逻辑与（&&）。
// 【图示推演】
// root = [2(OR), 1(T), 3(AND), null, null, 0(F), 1(T)]
//   右子树 AND(0, 1) -> False && True = False
//   根节点 OR(1, False) -> True || False = True
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问一次（短路求值时可能更少）。
// 空间复杂度：O(h)，h 为树高，最坏 O(n) 为递归调用栈空间。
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
    bool evaluateTree(TreeNode* root) {
        // 左子树为空即为叶子节点，直接返回 0/1 对应的布尔值
        if (!root->left) {
            return root->val;
        }
        // 值为 2 执行左右子树逻辑或运算
        if (root->val == 2) {
            return evaluateTree(root->left) || evaluateTree(root->right);
        }
        // 值为 3 执行左右子树逻辑与运算
        return evaluateTree(root->left) && evaluateTree(root->right);
    }
};