// clang-format off
// ============================================================================
// 538. 把二叉搜索树转换为累加树 - 方法一：递归反中序遍历
//
// 【算法思路】
// 二叉搜索树 (BST) 的中序遍历（左-根-右）呈严格递增顺序，而反向中序遍历（右-根-左）则呈严格递减顺序。
// 每个节点的新值等于「原树中所有大于或等于该节点值的节点之和」，恰好就是在反中序遍历中截止到当前节点（含自身）的累加前缀和 s。
// 因此按「右子树 -> 当前节点 -> 左子树」递归遍历，到达当前节点时执行 s += root.val 并将 root.val 更新为 s 即可。
//
// 【图示推演】
// 示例：root = [1, 0, 2]，反中序访问次序：2 -> 1 -> 0
// 访问 2: s = 0 + 2 = 2 -> 节点 2 改为 2
// 访问 1: s = 2 + 1 = 3 -> 节点 1 改为 3
// 访问 0: s = 3 + 0 = 3 -> 节点 0 改为 3 -> 最终树 [3, 3, 2]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被访问和修改一次，n 为节点总数。
// - 空间复杂度：O(n)，递归栈深度在最坏链状树情况下为 O(n)。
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
    int s = 0;

    TreeNode* convertBST(TreeNode* root) {
        dfs(root);
        return root;
    }

    void dfs(TreeNode* root) {
        if (!root) return;
        // 先遍历右子树，保证所有大于当前节点的值已计入累加和 s
        dfs(root->right);
        // 累加当前节点值并写回，使节点变为不小于原值的所有节点之和
        s += root->val;
        root->val = s;
        // 最后遍历左子树，把更大的累加和继续向下传递
        dfs(root->left);
    }
};