// clang-format off
// ============================================================================
// 998. 最大二叉树 II - 方法二：迭代
// 【算法思路】
// 若 val 大于根节点值，直接构造新根并将原 root 接为其左子树；否则沿着右链不断向下移动指针 curr，直到 curr.right 为空或 curr.right.val < val。
// 此时将原 curr.right 挂到新节点 node 的左子树位置（因为它在数组中位于 val 左侧），再令 curr.right = node 即可完成插入。
// 【图示推演】
// 示例：root = [5, 2, 3, null, 1], val = 4
//   root=5 > 4，curr=5，其右孩子 3 < 4，停止循环
//   令 node(4).left = 3，再令 5.right = node(4)
//   最终右链变为 5 -> 4(left: 3)
// 【复杂度分析】
// 时间复杂度：O(h)，h 为右链长度（最坏 O(n)）。空间复杂度：O(1)。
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
    TreeNode* insertIntoMaxTree(TreeNode* root, int val) {
        // val 大于原根节点时直接成为新根
        if (root->val < val) return new TreeNode(val, root, nullptr);
        TreeNode* curr = root;
        TreeNode* node = new TreeNode(val);
        // 沿右链向下寻找第一个右孩子小于 val 的节点
        while (curr->right && curr->right->val > val) curr = curr->right;
        // 将原右子树挂到新节点左端，再接入右链
        node->left = curr->right;
        curr->right = node;
        return root;
    }
};