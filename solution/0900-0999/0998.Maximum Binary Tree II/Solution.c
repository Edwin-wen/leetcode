// clang-format off
// ============================================================================
// 998. 最大二叉树 II - 方法一：递归
// 【算法思路】
// 新元素 val 追加在原数组末尾，因此它一定位于所有原元素的右侧。若当前子树为空或 val > root.val，则 val 成为新的子树根，原 root 整体作为其左子树。
// 否则 val 小于当前根节点，只能被插入到 root 的右子树中，递归更新 root.right = insertIntoMaxTree(root.right, val) 并返回 root。
// 【图示推演】
// 示例：root = [5, 2, 4, null, 1]（数组 [2,1,5,4]）, val = 3
//   root=5 > 3 -> 递归进入右子树 (4)
//   root=4 > 3 -> 递归进入右子树 (null)
//   root=null  -> 创建新节点 3 返回并挂在 4 的右孩子处
// 【复杂度分析】
// 时间复杂度：O(h)，h 为树高（最坏 O(n)）。空间复杂度：O(h)，递归调用栈开销。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     struct TreeNode *left;
 *     struct TreeNode *right;
 * };
 */

struct TreeNode* insertIntoMaxTree(struct TreeNode* root, int val) {
    // 若当前为空或 val 更大，新节点成为根且原树作为左子树
    if (!root || root->val < val) {
        struct TreeNode* res = (struct TreeNode*) malloc(sizeof(struct TreeNode));
        res->val = val;
        res->left = root;
        res->right = NULL;
        return res;
    }
    // val 位于数组末尾且小于根，递归插入到右子树
    root->right = insertIntoMaxTree(root->right, val);
    // 返回当前根节点
    return root;
}