// clang-format off
// ============================================================================
// 2689. 从 Rope 树中提取第 K 个字符 - 方法一：DFS 还原字符串
//
// 【算法思路】
// 定义递归函数 dfs(root) 返回以 root 为根的子树所表示的字符串：空节点返回空串，叶子节点（len == 0 或 val 非空）返回 root.val，内部节点返回左右子树结果的拼接。
// 递归还原出整棵树的字符串 S[root] 后，直接返回下标 k - 1 对应的字符。
//
// 【图示推演】
// 示例：root = [10, 4, 「abcpoe」, 「g」, 「rta」], k = 6
//         10
//       ╱    ╲
//      4    「abcpoe」
//    ╱   ╲
//  「g」 「rta」
// 1. 左子树拼接：dfs(4) = 「g」 + 「rta」 = 「grta」
// 2. 根节点拼接：dfs(10) = 「grta」 + 「abcpoe」 = 「grtaabcpoe」
// 3. 取第 k=6 个字符（下标 5）：「b」
//
// 【复杂度分析】
// - 时间复杂度：O(n * L)，n 为节点数，L 为还原后的字符串总长度（最坏每次拼接复制字符串）。
// - 空间复杂度：O(n + L)，用于递归调用栈及存储拼接后的字符串。
// ============================================================================
// clang-format on

/**
 * Definition for a rope tree node.
 * struct RopeTreeNode {
 *     int len;
 *     string val;
 *     RopeTreeNode *left;
 *     RopeTreeNode *right;
 *     RopeTreeNode() : len(0), val(""), left(nullptr), right(nullptr) {}
 *     RopeTreeNode(string s) : len(0), val(std::move(s)), left(nullptr), right(nullptr) {}
 *     RopeTreeNode(int x) : len(x), val(""), left(nullptr), right(nullptr) {}
 *     RopeTreeNode(int x, RopeTreeNode *left, RopeTreeNode *right) : len(x), val(""), left(left), right(right) {}
 * };
 */
class Solution {
public:
    char getKthCharacter(RopeTreeNode* root, int k) {
        function<string(RopeTreeNode * root)> dfs = [&](RopeTreeNode* root) -> string {
            if (root == nullptr) {
                return "";
            }
            // len 为 0 表示叶子节点，直接返回其存储的字符串
            if (root->len == 0) {
                return root->val;
            }
            string left = dfs(root->left);
            string right = dfs(root->right);
            // 内部节点将左右子树还原的字符串按顺序拼接
            return left + right;
        };
        // 返回整棵树对应字符串的第 k 个字符（0-based 下标 k-1）
        return dfs(root)[k - 1];
    }
};