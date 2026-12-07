// clang-format off
// ============================================================================
// 337. 打家劫舍 III - 方法一：树形 DP
//
// 【题目描述】
// 小偷又发现了一个新的可行窃的地区。这个地区只有一个入口，我们称之为 root 。
//
// 除了 root 之外，每栋房子有且只有一个“父“房子与之相连。一番侦察之后，聪明的小偷意识到“这个地方的所有房屋的排列类似于一棵二叉树”。 如果 两个直接相连的房子在同一天晚上被打劫 ，房屋将自动报警。
//
// 给定二叉树的 root 。返回 在不触动警报的情况下 ，小偷能够盗取的最高金额 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: root = [3,2,3,null,3,null,1]
// 输出: 7
// 解释: 小偷一晚能够盗取的最高金额 3 + 3 + 1 = 7
//
// 示例 2:
//
// [图示见题面]
//
// 输入: root = [3,4,5,1,3,null,1]
// 输出: 9
// 解释: 小偷一晚能够盗取的最高金额 4 + 5 = 9
//
// 提示：
//
// - 树的节点数在 [1, 10^4] 范围内
//
// - 0 <= Node.val <= 10^4
//
// 【算法思路】
// 二叉树上直接相连的父子节点不能同时被盗取，每个节点仅有「偷」与「不偷」两种状态，适合采用后序遍历进行树形动态规划。
// 定义 dfs(root) 返回二元组 (a, b)：a 表示偷取当前节点 root 时子树能获得的最大金额；b 表示不偷取当前节点 root 时子树能获得的最大金额。
// 空节点返回 (0, 0)。对于非空节点，递归获取左子树 (la, lb) 与右子树 (ra, rb)：若偷 root，左右孩子均不能偷，故 a = root.val + lb + rb；若不偷 root，左右孩子各自偷或不偷均可，取最优之和 b = max(la, lb) + max(ra, rb)。
//
// 【图示推演】
// 以 root = [3, 2, 3, null, 3, null, 1] 为例：
//   叶子 3 -> (3, 0); 叶子 1 -> (1, 0)
//   左子 2 -> 偷: 2+0=2, 不偷: max(3,0)=3 -> 返回 (2, 3)
//   右子 3 -> 偷: 3+0=3, 不偷: max(1,0)=1 -> 返回 (3, 1)
//   根 3   -> 偷: 3+3+1=7, 不偷: max(2,3)+max(3,1)=6 -> 返回 max(7, 6) = 7
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点仅访问一次。
// 空间复杂度：O(n)，递归调用栈最坏深度为 O(n)。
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
    int rob(TreeNode* root) {
        function<pair<int, int>(TreeNode*)> dfs = [&](TreeNode* root) -> pair<int, int> {
            // 空节点无论偷或不偷收益均为 0
            if (!root) {
                return make_pair(0, 0);
            }
            // 后序获取左右子树的「偷/不偷」最大收益二元组
            auto [la, lb] = dfs(root->left);
            auto [ra, rb] = dfs(root->right);
            // 偷当前节点时只能加不偷左右子的收益；不偷当前节点则取左右各自最大值之和
            return make_pair(root->val + lb + rb, max(la, lb) + max(ra, rb));
        };
        auto [a, b] = dfs(root);
        // 在根节点偷与不偷两种决策中取较大值
        return max(a, b);
    }
};