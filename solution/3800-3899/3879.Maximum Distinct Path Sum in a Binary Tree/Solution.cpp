// clang-format off
// ============================================================================
// 3879. 二叉树中的最大不同路径和 - 方法一：DFS + 哈希表
// 【算法思路】
// 由于路径可以在任意节点起止且不必经过根节点，先用一次 DFS 将二叉树转为无向邻接表 g，记录每个节点的父节点及左右子节点。
// 随后枚举每个节点作为起点，用第二次 DFS 向相邻节点扩展，并用哈希集合 vis 记录当前路径上已出现的节点值以保证值互异，回溯时撤销访问并维护最大路径和。
// 【图示推演】
// 以 root = [1, -2, 5, null, null, 3, 5] 为例：
//   建图：1 ── (-2), 1 ── 5, 5 ── 3, 5 ── 5(右)
//   从节点 1 出发：vis={1} -> 进入 5(vis={1,5}) -> 进入 3(vis={1,5,3})，和为 1+5+3=9
//   从 5 尝试进入右子节点 5 时，因 5 已在 vis 中直接返回 0；最终最大路径和为 9
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为二叉树节点数；空间复杂度：O(n)。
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
    int maxSum(TreeNode* root) {
        // 构建无向邻接表 g 与路径已访问节点值集合 vis
        unordered_map<TreeNode*, vector<TreeNode*>> g;
        unordered_set<int> vis;

        auto dfs = [&](this auto&& dfs, TreeNode* node, TreeNode* p) -> void {
            if (!node) return;
            // 将父节点与左右子节点加入当前节点的邻接表
            g[node].push_back(p);
            g[node].push_back(node->left);
            g[node].push_back(node->right);
            dfs(node->left, node);
            dfs(node->right, node);
        };

        auto dfs2 = [&](this auto&& dfs2, TreeNode* node) -> int {
            // 空节点或节点值已在当前路径出现，停止扩展
            if (!node || vis.count(node->val)) return 0;
            vis.insert(node->val);
            int res = node->val;
            int best = 0;
            for (auto nxt : g[node]) {
                // 向各相邻节点递归搜索，取能延伸出的最大非负后缀和
                best = max(best, dfs2(nxt));
            }
            // 回溯撤销当前节点值的访问标记
            vis.erase(node->val);
            return res + best;
        };

        dfs(root, nullptr);

        int ans = INT_MIN;
        for (auto& [node, _] : g) {
            // 枚举每个节点作为起点，更新全局最大路径和
            ans = max(ans, dfs2(node));
            vis.clear();
        }
        return ans;
    }
};
