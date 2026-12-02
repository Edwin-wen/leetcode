// clang-format off
// ============================================================================
// 285. 二叉搜索树中的中序后继 - 方法一：利用 BST 性质二分搜索
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历严格递增，因此节点 p 的中序后继等价于「树中节点值严格大于 p.val 的所有节点里值最小的那一个」。
// 从根节点 root 出发向下搜索并维护候选答案 ans = null：
// 1. 若当前节点 root.val > p.val，则 root 可能是后继，先更新 ans = root，再向左子树 root = root.left 寻找是否存在更小的合法节点；
// 2. 若 root.val <= p.val，则 root 及其左子树都不可能大于 p.val，直接向右子树 root = root.right 搜索。
//
// 【图示推演】
// 示例：root = [5, 3, 6, 2, 4, null, null, 1], p = 4
//        5
//       ╱ ╲
//      3   6
//     ╱ ╲
//    2   4
// 当前 root=5 (>4) -> ans=5, 左移至 3
// 当前 root=3 (<=4) -> 右移至 4
// 当前 root=4 (<=4) -> 右移至 null -> 循环结束，返回 ans=5
//
// 【复杂度分析】
// - 时间复杂度：O(h)，h 为二叉搜索树高度，最坏退化为 O(n)。
// - 空间复杂度：O(1)，迭代查找仅使用常数个指针变量。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode(int x) : val(x), left(NULL), right(NULL) {}
 * };
 */
class Solution {
public:
    TreeNode* inorderSuccessor(TreeNode* root, TreeNode* p) {
        // ans 记录当前见过的最小「大于 p->val 的节点」
        TreeNode* ans = nullptr;
        while (root) {
            // 当前节点大于 p，记为候选后继并向左子树尝试寻找更小值
            if (root->val > p->val) {
                ans = root;
                root = root->left;
            } else {
                // 当前节点不大于 p，后继必然在右子树中
                root = root->right;
            }
        }
        return ans;
    }
};