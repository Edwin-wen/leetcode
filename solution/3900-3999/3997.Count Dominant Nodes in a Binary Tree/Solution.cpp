// clang-format off
// ============================================================================
// 3997. 统计二叉树中支配节点的数量 - 方法一：DFS
// 【算法思路】
// 节点 x 是支配节点当且仅当 x.val 等于以 x 为根的子树最大值。自底向上做一次后序 DFS，即可同步求出每棵子树的最大值。
// 空节点返回负无穷；对当前节点计算 mx = max(左子树最大, 右子树最大, node.val)，若 mx == node.val 则答案加 1，并将 mx 返回给父节点。
// 【图示推演】
// 树: [5, 3, 8, 2, 4, 7, 1]
// 叶节点 2, 4, 7, 1: 自身即子树最大值 -> 均计入 (+4)
// 节点 3: max(2, 4, 3) = 4 != 3 -> 不计入，返回 4
// 节点 8: max(7, 1, 8) = 8 == 8 -> 计入 (+1)，返回 8
// 节点 5: max(4, 8, 5) = 8 != 5 -> 不计入，总计 ans = 5
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（递归栈深度，完全二叉树实际为 O(log n)）。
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
    int countDominantNodes(TreeNode* root) {
        int ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* node) -> int {
            if (!node) {
                // 空节点返回最小值，避免影响父节点取最大值
                return INT_MIN;
            }
            int l = dfs(node->left);
            int r = dfs(node->right);
            // 汇总左右子树最大值与当前节点值，得到当前子树最大值
            int mx = max({l, r, node->val});
            if (mx == node->val) {
                // 当前节点值等于子树最大值，属于支配节点
                ++ans;
            }
            return mx;
        };
        dfs(root);
        return ans;
    }
};