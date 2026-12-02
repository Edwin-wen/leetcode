// clang-format off
// ============================================================================
// 2265. 统计值等于子树平均值的节点数 - 方法一：DFS
//
// 【算法思路】
// 采用后序遍历（DFS），让每次递归返回当前子树的二元组 (子树节点值之和 s, 子树节点总数 n)。
// 空节点返回 (0, 0)；非空节点合并左右子树结果并加上自身，若 floor(s / n) == root.val，则将答案计数加 1。
//
// 【图示推演】
// 以 root = [4, 8, 5, 0, 1, null, 6] 为例（后序汇总）：
//   叶节点 0 -> (0,1), 0/1==0 满足；叶节点 1 -> (1,1), 1/1==1 满足
//   节点 8   -> (0+1+8, 1+1+1) = (9,3), 9/3=3 != 8 不满足
//   叶节点 6 -> (6,1), 6/1==6 满足；节点 5 -> (11,2), 11/2==5 满足
//   根节点 4 -> (9+11+4, 3+2+1) = (24,6), 24/6==4 满足 -> 总计 ans = 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅访问一次，其中 n 为二叉树节点数。
// 空间复杂度：O(n)，最坏情况下递归调用栈深度为 n。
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
    int averageOfSubtree(TreeNode* root) {
        int ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> pair<int, int> {
            if (!root) {
                return {0, 0};
            }
            auto [ls, ln] = dfs(root->left);
            auto [rs, rn] = dfs(root->right);
            // 汇总当前子树的节点值之和与节点总数
            int s = ls + rs + root->val;
            int n = ln + rn + 1;
            if (s / n == root->val) {
                ++ans;
            // 判断当前节点值是否等于子树平均值（向下取整）
            }
            return {s, n};
        };
        // 向上层返回当前子树的 (节点和, 节点数)
        dfs(root);
        return ans;
    }
};
