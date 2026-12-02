// clang-format off
// ============================================================================
// 623. 在二叉树中增加一行 - 方法一：DFS
//
// 【算法思路】
// 先处理特殊情况 depth == 1：新建值为 val 的节点作为新根，原树 root 作为其左子树。
// 当 depth > 1 时，从根节点（深度 1）开始深度优先遍历，当到达深度 depth - 1 的节点 cur 时，创建两个值为 val 的新节点分别承接 cur 原来的左、右子树，并挂回 cur 的左右指针，随后剪枝返回。
//
// 【图示推演】
// root = [4, 2, 6, 3, 1, 5], val = 1, depth = 2
//   根节点 4 处于深度 1 == depth - 1:
//     原左子树 2 -> 新左节点(1).left = 2
//     原右子树 6 -> 新右节点(1).right = 6
//     4.left = 新左(1), 4.right = 新右(1)
//   结果树第 2 层新增 [1, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏递归栈深度），其中 n 为二叉树节点数。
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
    int val;
    int depth;

    TreeNode* addOneRow(TreeNode* root, int val, int depth) {
        // depth 为 1 时直接新建根节点并将原树挂为左子树
        if (depth == 1) return new TreeNode(val, root, nullptr);
        this->val = val;
        this->depth = depth;
        dfs(root, 1);
        return root;
    }

    void dfs(TreeNode* root, int d) {
        if (!root) return;
        // 到达目标父层 depth - 1，为左右孩子各插入一层值为 val 的节点
        if (d == depth - 1) {
            auto l = new TreeNode(val, root->left, nullptr);
            auto r = new TreeNode(val, nullptr, root->right);
            // 将新节点接回当前节点的左右指针后即可返回
            root->left = l;
            root->right = r;
            return;
        }
        // 未到目标深度时继续向下递归左右子树
        dfs(root->left, d + 1);
        dfs(root->right, d + 1);
    }
};