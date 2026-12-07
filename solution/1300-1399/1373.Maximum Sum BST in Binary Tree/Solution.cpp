// clang-format off
// ============================================================================
// 1373. 二叉搜索子树的最大键值和 - 方法一：DFS
// 【题目描述】
// 给你一棵以 root 为根的 二叉树 ，请你返回 任意 二叉搜索子树的最大键值和。
//
// 二叉搜索树的定义如下：
//
// - 任意节点的左子树中的键值都 小于 此节点的键值。
//
// - 任意节点的右子树中的键值都 大于 此节点的键值。
//
// - 任意节点的左子树和右子树都是二叉搜索树。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]
// 输出：20
// 解释：键值为 3 的子树是和最大的二叉搜索树。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [4,3,null,1,2]
// 输出：2
// 解释：键值为 2 的单节点子树是和最大的二叉搜索树。
//
// 示例 3：
//
// 输入：root = [-4,-2,-5]
// 输出：0
// 解释：所有节点键值都为负数，和最大的二叉搜索树为空。
//
// 示例 4：
//
// 输入：root = [2,1,3]
// 输出：6
//
// 示例 5：
//
// 输入：root = [5,4,8,3,null,6,3]
// 输出：7
//
// 提示：
//
// - 每棵树有 1 到 40000 个节点。
//
// - 每个节点的键值在 [-4 * 10^4 , 4 * 10^4] 之间。
//
// 【算法思路】
// 后序遍历返回四元组 (isBST, minVal, maxVal, sum)，分别表示当前子树是否为 BST、最小值、最大值及节点键值和；空树返回 (1, +inf, -inf, 0)。
// 若左右子树均为 BST 且 lmax < root.val < rmin，则当前子树是合法 BST，累加键值和并更新全局最大答案，否则返回非 BST 标记。
// 【图示推演】
// 子树 [3, 2, 5, null, null, 4, 6]:
// 左(2): (1,2,2,2); 右(5->4,6): (1,4,6,15)
// 根(3): 2 < 3 < 4 成立 -> 合法 BST，和 = 2+15+3 = 20，更新 ans = 20
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(h)，其中 n 为节点数，h 为树高。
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
    int maxSumBST(TreeNode* root) {
        int ans = 0;
        const int inf = 1 << 30;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> array<int, 4> {
            if (!root) {
                // 空树视为合法 BST，返回 (1, +inf, -inf, 0)
                return {1, inf, -inf, 0};
            }
            auto l = dfs(root->left);
            auto r = dfs(root->right);
            int v = root->val;
            // 左右均为 BST 且满足左最大 < 根 < 右最小，则当前子树为合法 BST
            if (l[0] && r[0] && l[2] < v && v < r[1]) {
                int s = l[3] + r[3] + v;
                // 用合法 BST 的节点和更新全局最大值
                ans = max(ans, s);
                return {1, min(l[1], v), max(r[2], v), s};
            }
            return {0};
        };
        dfs(root);
        return ans;
    }
};
