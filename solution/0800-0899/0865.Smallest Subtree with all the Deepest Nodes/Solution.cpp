// clang-format off
// ============================================================================
// 865. 具有所有最深节点的最小子树 - 方法一：递归（后序遍历）
// 【算法思路】
// 包含全树所有最深节点的最小子树，等价于所有最深叶子节点的最近公共祖先。
// 设计后序递归函数 dfs(root)，同时向上返回二元组 (包含当前子树最深节点的最小子树根, 当前子树最大深度)。
// 若左子树深度 ld > 右子树深度 rd，最深节点全在左子树，返回 (l, ld + 1)；若 ld < rd 则全在右子树，返回 (r, rd + 1)；若 ld == rd 说明左右两棵子树拥有相同最大深度，当前 root 即为最近公共祖先，返回 (root, ld + 1)。
//
// 【图示推演】
// 树: 3 ─> (5 ─> (6, 2 ─> (7, 4)), 1 ─> (0, 8))
// dfs(7)=(7,1), dfs(4)=(4,1) ─> dfs(2): ld=1==rd=1 ─> 返回 (2, 2)
// dfs(6)=(6,1) ─> dfs(5): ld=1 < rd=2 ─> 返回 (2, 3)
// dfs(1): 左右深度均为 1 ─> 返回 (1, 2)
// dfs(3): 左深 3 > 右深 2 ─> 返回 (2, 4), 最终答案节点 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，一次后序遍历访问每个节点一次。
// 空间复杂度：O(n)，递归栈空间最坏为树高 O(n)。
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
    TreeNode* subtreeWithAllDeepest(TreeNode* root) {
        using pti = pair<TreeNode*, int>;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> pti {
            if (!root) {
                return {nullptr, 0};
            }
            // 后序递归分别获取左右子树的「候选最小子树」及「最大深度」
            auto [l, ld] = dfs(root->left);
            auto [r, rd] = dfs(root->right);
            // 左侧更深，说明所有最深节点均位于左子树，直接透传左侧结果
            if (ld > rd) {
                return {l, ld + 1};
            }
            if (ld < rd) {
                return {r, rd + 1};
            }
            // 左右最大深度相等，当前节点即为覆盖两侧最深节点的最小子树根
            return {root, ld + 1};
        };
        return dfs(root).first;
    }
};
