// clang-format off
// ============================================================================
// 655. 输出二叉树 - 方法一：两次 DFS（先求树高再填表）
//
// 【算法思路】
// 题目规定高度为 height（根节点高度为 0，单节点树 height = 0）的二叉树需要放在 m = height + 1 行、n = 2^(height + 1) - 1 列的矩阵中。
// 因此分两步完成：第一步通过 DFS 计算树的高度 h（空节点返回 -1，非空节点返回 1 + max(左高, 右高)）；据此初始化 m x n 的空字符串矩阵。
// 第二步从根节点放置在顶行正中 (0, (n - 1) / 2) 开始再次 DFS 填表：每到一个节点 (r, c)，写入节点值字符串，若存在左、右子节点，则分别放在下一行的 (r + 1, c - 2^(h - r - 1)) 与 (r + 1, c + 2^(h - r - 1))。
//
// 【图示推演】
// 示例：root = [1, 2, 3, null, 4]，求得高度 h = 2 -> m = 3, n = 7
// 第 0 行：根 1 放在 c = (7-1)/2 = 3
// 第 1 行：偏移 2^(2-0-1) = 2 -> 左子 2 在 (1, 1)，右子 3 在 (1, 5)
// 第 2 行：偏移 2^(2-1-1) = 1 -> 节点 2 的右子 4 在 (2, 1+1) = (2, 2)
// 结果矩阵：[['','','','1','','',''], ['','2','','','','3',''], ['','','4','','','','']]
//
// 【复杂度分析】
// - 时间复杂度：O(h * 2^h)，其中 h 为树高，需要初始化并填充 (h + 1) x (2^(h + 1) - 1) 的矩阵。
// - 空间复杂度：O(h)，不计返回结果矩阵，两次递归调用栈深度均为 O(h)。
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
    vector<vector<string>> printTree(TreeNode* root) {
        // 先递归求树高 h，再确定矩阵行数 m = h + 1 与列数 n = 2^(h+1) - 1
        int h = height(root);
        int m = h + 1, n = (1 << (h + 1)) - 1;
        vector<vector<string>> ans(m, vector<string>(n, ""));
        dfs(root, ans, h, 0, (n - 1) / 2);
        return ans;
    }

    void dfs(TreeNode* root, vector<vector<string>>& ans, int h, int r, int c) {
        if (!root) return;
        // 在当前格子写入节点值，并按 2^(h - r - 1) 偏移量递归填充左右子节点
        ans[r][c] = to_string(root->val);
        dfs(root->left, ans, h, r + 1, c - pow(2, h - r - 1));
        dfs(root->right, ans, h, r + 1, c + pow(2, h - r - 1));
    }

    // 空节点高度记为 -1，使单个根节点的高度恰好为 0
    int height(TreeNode* root) {
        if (!root) return -1;
        return 1 + max(height(root->left), height(root->right));
    }
};