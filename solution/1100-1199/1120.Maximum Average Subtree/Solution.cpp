// clang-format off
// ============================================================================
// 1120. 子树的最大平均值 - 方法一：递归
// 【题目描述】
// 给你一棵二叉树的根节点 root，找出这棵树的 每一棵 子树的 平均值 中的 最大 值。
//
// 子树是树中的任意节点和它的所有后代构成的集合。
//
// 树的平均值是树中节点值的总和除以节点数。
//
// 示例：
//
// [图示见题面]
//
// 输入：[5,6,1]
// 输出：6.00000
// 解释：
// 以 value = 5 的节点作为子树的根节点，得到的平均值为 (5 + 6 + 1) / 3 = 4。
// 以 value = 6 的节点作为子树的根节点，得到的平均值为 6 / 1 = 6。
// 以 value = 1 的节点作为子树的根节点，得到的平均值为 1 / 1 = 1。
// 所以答案取最大值 6。
//
// 提示：
//
// - 树中的节点数介于 1 到 5000之间。
//
// - 每个节点的值介于 0 到 100000 之间。
//
// - 如果结果与标准答案的误差不超过 10^-5，那么该结果将被视为正确答案。
//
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
