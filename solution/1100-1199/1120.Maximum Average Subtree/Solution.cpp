// clang-format off
// ============================================================================
// 1120. 子树的最大平均值 - 方法一：递归
// 【算法思路】
// 设计后序遍历递归函数 dfs(root)，返回以 root 为根的子树的 (节点值之和 s, 节点个数 n)。
// 先递归获取左右子树的和与节点数，汇总得到当前子树的 s = root.val + ls + rs 与 n = 1 + ln + rn，用 s / n 更新全局最大平均值 ans，再将 (s, n) 返回给父节点。
// 【图示推演】
// 示例：root = [5, 6, 1]
//       5
//     ╱   ╲
//    6     1
// dfs(6) -> (6, 1), avg = 6.0 -> ans = 6.0
// dfs(1) -> (1, 1), avg = 1.0 -> ans = 6.0
// dfs(5) -> (5+6+1, 1+1+1) = (12, 3), avg = 4.0 -> ans = 6.0
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点仅访问一次。
// 空间复杂度：O(n)，最坏情况下递归栈深度为树高 n。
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
    double maximumAverageSubtree(TreeNode* root) {
        double ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> pair<int, int> {
            if (!root) {
                return {0, 0};
            }
            // 后序递归获取左右子树的节点和与节点数
            auto [ls, ln] = dfs(root->left);
            auto [rs, rn] = dfs(root->right);
            // 汇总当前子树的节点值总和与节点总数
            int s = root->val + ls + rs;
            int n = 1 + ln + rn;
            // 计算当前子树平均值并更新全局最大值
            ans = max(ans, s * 1.0 / n);
            return {s, n};
        };
        dfs(root);
        return ans;
    }
};
