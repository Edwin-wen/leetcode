// clang-format off
// ============================================================================
// 669. 修剪二叉搜索树 - 方法二：迭代（空间优化）
//
// 【题目描述】
// 给你二叉搜索树的根节点 root ，同时给定最小边界low 和最大边界 high。通过修剪二叉搜索树，使得所有节点的值在[low, high]中。修剪树 不应该 改变保留在树中的元素的相对结构 (即，如果没有被移除，原有的父代子代关系都应当保留)。 可以证明，存在 唯一的答案 。
//
// 所以结果应当返回修剪好的二叉搜索树的新的根节点。注意，根节点可能会根据给定的边界发生改变。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,0,2], low = 1, high = 2
// 输出：[1,null,2]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,0,4,null,2,null,null,1], low = 1, high = 3
// 输出：[3,2,null,1]
//
// 提示：
//
// - 树中节点数在范围 [1, 10^4] 内
//
// - 0 <= Node.val <= 10^4
//
// - 树中每个节点的值都是 唯一 的
//
// - 题目数据保证输入是一棵有效的二叉搜索树
//
// - 0 <= low <= high <= 10^4
//
// 【算法思路】
// 为将空间复杂度降为 O(1)，分三步迭代完成修剪：
// 1) 定位新根节点：只要 root 非空且值不在 [low, high] 区间内，就沿 BST 方向向下滑移（小于 low 向右走，大于 high 向左走），直到 root 落入区间或为空；
// 2) 修剪左子树（只需关心下界 low）：从 node = root 出发，由于 node.val <= high 且左子树值更小，左子树中绝不会出现 > high 的节点。若 node.left.val < low，说明 node.left 及其左孩子全部出界，直接令 node.left = node.left.right 跳过它并继续检查新的 node.left；否则说明 node.left 合法，令 node = node.left 继续向左检查；
// 3) 修剪右子树（只需关心上界 high）：对称地，若 node.right.val > high，令 node.right = node.right.left；否则推进 node = node.right。
//
// 【图示推演】
// 示例：root = [3, 0, 4, null, 2, null, null, 1], low = 1, high = 3
// 1) 根 3 ∈ [1, 3]，确定新根为 3
// 2) 修剪左枝：3.left=0 < 1 -> 令 3.left = 0.right = 2；2.left=1 >= 1 -> 下移，结束
// 3) 修剪右枝：3.right=4 > 3 -> 令 3.right = 4.left = null，结束 -> 返回 [3, 2, null, 1]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每条边和节点至多考察一次。
// - 空间复杂度：O(1)，仅使用指针原地修改树结构，无需递归栈。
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
    TreeNode* trimBST(TreeNode* root, int low, int high) {
        // 首先沿 BST 方向向下移动根节点，直到根落入 [low, high] 或为空
        while (root && (root->val < low || root->val > high)) {
            root = root->val < low ? root->right : root->left;
        }
        if (!root) {
            return root;
        }
        TreeNode* node = root;
        // 修剪左子树：若左孩子 < low 则用其右孩子顶替，否则继续向左下沉
        while (node->left) {
            if (node->left->val < low) {
                node->left = node->left->right;
            } else {
                node = node->left;
            }
        }
        node = root;
        // 修剪右子树：若右孩子 > high 则用其左孩子顶替，否则继续向右下沉
        while (node->right) {
            if (node->right->val > high) {
                node->right = node->right->left;
            } else {
                node = node->right;
            }
        }
        return root;
    }
};