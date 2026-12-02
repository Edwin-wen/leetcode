// clang-format off
// ============================================================================
// 1145. 二叉树着色游戏 - 方法一：DFS
// 【算法思路】
// 一号玩家占据节点 x 后，整棵树被节点 x 分割为三个互不连通的区域：x 的左子树（大小 l）、x 的右子树（大小 r）以及 x 的父节点方向剩余部分（大小 n - l - r - 1）。
// 二号玩家最优策略是紧邻 x 选择这三个区域中节点数最大的一个区域的入口节点，从而独占整个区域；只要 max(l, r, n - l - r - 1) > n / 2，二号玩家必胜。
// 【图示推演】
// 示例：n = 11, x = 3（完全二叉树 1..11）
// 节点 3 的左子树 l = 1 (节点 6)，右子树 r = 1 (节点 7)
// 父方向连通块大小 = 11 - 1 - 1 - 1 = 8
// max(1, 1, 8) = 8 > 11/2 (5) -> 二号玩家选父节点 1 即可独占 8 个节点，返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，DFS 查找 x 与统计子树节点数各遍历至多 n 个节点。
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
    bool btreeGameWinningMove(TreeNode* root, int n, int x) {
        // DFS 找到一号玩家选择的节点 x
        auto node = dfs(root, x);
        // 统计 x 左、右子树的节点总数
        int l = count(node->left), r = count(node->right);
        // 判断三个连通块中最大一块是否严格超过总节点数的一半
        return max({l, r, n - l - r - 1}) > n / 2;
    }

    TreeNode* dfs(TreeNode* root, int x) {
        if (!root || root->val == x) {
            return root;
        }
        auto node = dfs(root->left, x);
        return node ? node : dfs(root->right, x);
    }

    int count(TreeNode* root) {
        if (!root) {
            return 0;
        }
        return 1 + count(root->left) + count(root->right);
    }
};