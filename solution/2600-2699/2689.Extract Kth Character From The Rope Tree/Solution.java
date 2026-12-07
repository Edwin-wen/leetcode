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
 * class RopeTreeNode {
 *     int len;
 *     String val;
 *     RopeTreeNode left;
 *     RopeTreeNode right;
 *     RopeTreeNode() {}
 *     RopeTreeNode(String val) {
 *         this.len = 0;
 *         this.val = val;
 *     }
 *     RopeTreeNode(int len) {
 *         this.len = len;
 *         this.val = "";
 *     }
 *     RopeTreeNode(int len, TreeNode left, TreeNode right) {
 *         this.len = len;
 *         this.val = "";
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public char getKthCharacter(RopeTreeNode root, int k) {
        // 还原整棵 Rope 树对应的字符串并取下标 k-1 处字符
        return dfs(root).charAt(k - 1);
    }

    private String dfs(RopeTreeNode root) {
        if (root == null) {
            return "";
        }
        // 叶子节点 val 非空，直接返回该字符串
        if (root.val.length() > 0) {
            return root.val;
        }
        String left = dfs(root.left);
        String right = dfs(root.right);
        // 内部节点递归合并左右子树字符串
        return left + right;
    }
}