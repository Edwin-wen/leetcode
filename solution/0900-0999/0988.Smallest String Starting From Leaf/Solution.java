// clang-format off
// ============================================================================
// 988. 从叶结点开始的最小字符串 - 方法一：DFS + 回溯
// 【算法思路】
// 由于需要比较从叶节点到根节点的完整路径字典序（短前缀更小，无法仅靠子树局部最优贪心），采用深度优先搜索枚举所有从根到叶的路径。
// 沿途将当前节点对应的字母加入路径 path；到达叶节点时将 path 反转得到叶到根的字符串并与当前最优解 ans 比较更新；递归返回前弹出末尾字符完成回溯。
// 【图示推演】
// 示例：root = [0, 1, 2, 3, 4, 3, 4]（对应字母 a, b, c, d, e, d, e）
//   路径 1：a -> b -> d，反转得 「dba」，ans = 「dba」
//   路径 2：a -> b -> e，反转得 「eba」，大于 「dba」
//   路径 3：a -> c -> d，反转得 「dca」，大于 「dba」
//   最终最小字典序字符串为 「dba」
// 【复杂度分析】
// 时间复杂度：O(n * h)，其中 n 为节点数，h 为树高，每个叶节点反转并比较字符串耗时 O(h)。空间复杂度：O(h)。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private StringBuilder path;
    private String ans;

    public String smallestFromLeaf(TreeNode root) {
        path = new StringBuilder();
        ans = String.valueOf((char) ('z' + 1));
        dfs(root, path);
        return ans;
    }

    private void dfs(TreeNode root, StringBuilder path) {
        if (root != null) {
            // 将当前节点对应字母追加到路径缓冲区
            path.append((char) ('a' + root.val));
            // 到达叶节点时反转比较，随后再次反转恢复原顺序
            if (root.left == null && root.right == null) {
                String t = path.reverse().toString();
                if (t.compareTo(ans) < 0) {
                    ans = t;
                }
                path.reverse();
            }
            dfs(root.left, path);
            dfs(root.right, path);
            // 回溯删除末尾字符，恢复父节点路径
            path.deleteCharAt(path.length() - 1);
        }
    }
}