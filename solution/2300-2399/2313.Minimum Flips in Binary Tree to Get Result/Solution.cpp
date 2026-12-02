// clang-format off
// ============================================================================
// 2313. 二叉树中得到结果所需的最少翻转次数 - 方法一：树形 DP + 分情况讨论
// 【算法思路】
// 定义 dfs(root) 返回二元组 (a, b)，分别表示使以 root 为根的子树求值为 false(0) 与 true(1) 所需的最少叶子翻转次数。
// 空节点返回 (+inf, +inf)（方便 NOT 节点仅有一侧子节点时直接取 min）；叶节点 x ∈ {0,1} 返回 (x, x^1)。
// 对于内部运算节点（2=OR, 3=AND, 4=XOR, 5=NOT），先递归求左右子树的二元组，再按真值表组合得到当前节点的 (a, b)。
// 【图示推演】
// 示例: OR(2) 节点，左叶 1 -> (1, 0)，右叶 0 -> (0, 1)
//   使 OR 为 false: 需左右均为 false => a = l0 + r0 = 1 + 0 = 1
//   使 OR 为 true : 至少一侧为 true  => b = min(1+1, 0+0, 0+1) = 0
// 自底向上合并至根节点，按 result 取 a(false) 或 b(true)
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被后序遍历访问一次。
// 空间复杂度：O(h)，h 为二叉树高度，最坏 O(n) 为递归栈空间。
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
    int minimumFlips(TreeNode* root, bool result) {
        function<pair<int, int>(TreeNode*)> dfs = [&](TreeNode* root) -> pair<int, int> {
            if (!root) {
                return {1 << 30, 1 << 30};
            }
            int x = root->val;
            if (x < 2) {
                // 叶节点：变为 0 需翻转 x 次，变为 1 需翻转 x^1 次
                return {x, x ^ 1};
            }
            auto [l0, l1] = dfs(root->left);
            auto [r0, r1] = dfs(root->right);
            int a = 0, b = 0;
            if (x == 2) {
                // OR(2)：全假才假，至少一真则真
                a = l0 + r0;
                b = min({l0 + r1, l1 + r0, l1 + r1});
            } else if (x == 3) {
                // AND(3)：至少一假则假，全真才真
                a = min({l0 + r0, l0 + r1, l1 + r0});
                b = l1 + r1;
            } else if (x == 4) {
                a = min(l0 + r0, l1 + r1);
                b = min(l0 + r1, l1 + r0);
            } else {
                // NOT(5) 仅有一个子节点，空侧为 +inf，取 min 即选非空侧取反代价
                a = min(l1, r1);
                b = min(l0, r0);
            }
            return {a, b};
        };
        auto [a, b] = dfs(root);
        return result ? b : a;
    }
};