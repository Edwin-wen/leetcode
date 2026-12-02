// clang-format off
// ============================================================================
// 1676. 二叉树的最近公共祖先 IV - 方法一：哈希表 + DFS
//
// 【算法思路】
// 将目标节点列表 nodes 的值存入哈希集合 s，便于 O(1) 判断当前节点是否为目标节点。
// 执行后序 DFS：若当前节点为空或其值在 s 中，直接返回当前节点；否则分别递归左右子树。
// 若左右子树返回值均非空，说明目标节点分布在两侧，当前节点即为最近公共祖先；否则返回非空一侧的结果。
//
// 【图示推演】
// 以 nodes = [4, 7] 在子树 2(左 7, 右 4) 中为例：
//   dfs(7) -> 7∈s 返回 7；dfs(4) -> 4∈s 返回 4
//   dfs(2) -> left=7, right=4 均非空 -> 返回 2
//   向上回溯至 5、3 时另一侧均返回 null，最终传递出 LCA = 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为二叉树节点数，m 为 nodes 长度。
// 空间复杂度：O(n + m)，哈希集合 O(m) 与递归栈空间最坏 O(n)。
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
    TreeNode* lowestCommonAncestor(TreeNode* root, vector<TreeNode*>& nodes) {
        // 哈希集合存储所有目标节点的值
        unordered_set<int> s;
        for (auto node : nodes) {
            s.insert(node->val);
        }
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> TreeNode* {
            // 遇到空节点或目标节点时直接向上返回
            if (!root || s.contains(root->val)) {
                return root;
            }
            // 递归查询左右子树中的目标节点或已确定的 LCA
            auto left = dfs(root->left);
            auto right = dfs(root->right);
            if (!left) {
                return right;
            }
            if (!right) {
                return left;
            }
            // 左右子树均命中目标节点，当前节点即为最近公共祖先
            return root;
        };
        return dfs(root);
    }
};
