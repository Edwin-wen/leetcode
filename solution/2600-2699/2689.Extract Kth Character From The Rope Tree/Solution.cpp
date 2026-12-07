// clang-format off
// ============================================================================
// 2689. 从 Rope 树中提取第 K 个字符 - 方法一：DFS 还原字符串
//
// 【题目描述】
// 给定一个二叉树的根节点 root 和整数 k。除了左右孩子之外，该树的每个节点还有另外两个属性：一个仅包含小写英文字母（可能为空）的 字符串 node.val 和一个非负整数 node.len。这棵树中有两种类型的节点：
//
// - 叶子节点：这些节点没有子节点，node.len = 0，node.val 是一个 非空 字符串。
//
// - 内部节点：这些节点至少有一个子节点（最多两个子节点），node.len > 0，node.val 是一个 空 字符串。
//
// 上述描述的树被称为 Rope 二叉树。现在我们用以下递归方式定义 S[node]：
//
// - 如果 node 是一个叶子节点，则 S[node] = node.val，
//
// - 否则，如果 node 是一个内部节点，则 S[node] = concat(S[node.left], S[node.right])，且 S[node].length = node.len。
//
// 返回字符串 S[root] 的第 k 个字符。
//
// 注意：如果 s 和 p 是两个字符串，则 concat(s, p) 是将字符串 p 连接到 s 后面的字符串。例如，concat("ab", "zz") = "abzz"。
//
// 示例 1：
//
// 输入：root = [10,4,"abcpoe","g","rta"], k = 6
// 输出："b"
// 解释：在下面的图片中，我们在内部节点上放置一个表示 node.len 的整数，在叶子节点上放置一个表示 node.val 的字符串。 你可以看到，S[root] = concat(concat("g", "rta"), "abcpoe") = "grtaabcpoe"。因此，S[root][5]，表示它的第6个字符，等于 "b"。
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [12,6,6,"abc","efg","hij","klm"], k = 3
// 输出："c"
// 解释：在下面的图片中，我们在内部节点上放置一个表示 node.len 的整数，在叶子节点上放置一个表示 node.val 的字符串。 你可以看到，S[root] = concat(concat("abc", "efg"), concat("hij", "klm")) = "abcefghijklm"。因此，S[root][2]，表示它的第3个字符，等于 "c"。
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = ["ropetree"], k = 8
// 输出："e"
// 解释：在下面的图片中，我们在内部节点上放置一个表示 node.len 的整数，在叶子节点上放置一个表示 node.val 的字符串。 你可以看到，S[root] = "ropetree"。因此，S[root][7]，表示它的第8个字符，等于 "e"。
//
// [图示见题面]
//
// 提示：
//
// - 这棵树的节点数量在区间 [1, 10^3]
//
// - node.val 仅包含小写英文字母
//
// - 0 <= node.val.length <= 50
//
// - 0 <= node.len <= 10^4
//
// - 对于叶子节点， node.len = 0 且 node.val 是非空的
//
// - 对于内部节点， node.len > 0 且 node.val 为空
//
// - 1 <= k <= S[root].length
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