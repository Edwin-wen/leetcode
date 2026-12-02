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
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    private Set<Integer> s = new HashSet<>();

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode[] nodes) {
        // 将目标节点值加入哈希集合 s
        for (TreeNode node : nodes) {
            s.add(node.val);
        }
        return dfs(root);
    }

    private TreeNode dfs(TreeNode root) {
        // 遇到空节点或目标节点直接返回
        if (root == null || s.contains(root.val)) {
            return root;
        }
        // 递归搜索左右子树，两侧均非空时当前节点为 LCA
        TreeNode left = dfs(root.left);
        TreeNode right = dfs(root.right);
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }
        return root;
    }
}