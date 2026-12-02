// clang-format off
// ============================================================================
// 1123. 最深叶节点的最近公共祖先 - 方法一：DFS
// 【算法思路】
// 设计后序遍历函数 dfs(root)，返回二元组 (lca, depth)：分别表示以 root 为根的子树中最深叶节点的最近公共祖先，以及该子树的最大深度。
// 递归得到左右子树结果 (l, d1) 与 (r, d2)：若 d1 > d2 则最深叶全在左子树，返回 (l, d1+1)；若 d1 < d2 则全在右子树，返回 (r, d2+1)；若 d1 == d2 说明左右最深叶等深，当前节点 root 即为它们的最近公共祖先，返回 (root, d1+1)。
// 【图示推演】
// 示例：root = [3,5,1,6,2,0,8,null,null,7,4]
//         3
//       ╱   ╲
//      5     1
//     ╱ ╲   ╱ ╲
//    6   2 0   8
//       ╱ ╲
//      7   4
// dfs(2) -> 左右深度均 1 -> 返回 (2, 2); dfs(5) -> 右深(2)>左深(1) -> 返回 (2, 3)
// dfs(1) -> 左右深度均 1 -> 返回 (1, 2); dfs(3) -> 左深(3)>右深(2) -> 返回 (2, 4)
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点访问一次。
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
    TreeNode* lcaDeepestLeaves(TreeNode* root) {
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> pair<TreeNode*, int> {
            if (!root) {
                return {nullptr, 0};
            }
            // 后序递归获取左右子树的 (最深叶 LCA, 子树深度)
            auto [l, d1] = dfs(root->left);
            auto [r, d2] = dfs(root->right);
            // 左子树更深，答案在左子树中
            if (d1 > d2) {
                return {l, d1 + 1};
            }
            // 右子树更深，答案在右子树中
            if (d1 < d2) {
                return {r, d2 + 1};
            }
            // 左右子树等深，当前节点即为最近公共祖先
            return {root, d1 + 1};
        };
        return dfs(root).first;
    }
};