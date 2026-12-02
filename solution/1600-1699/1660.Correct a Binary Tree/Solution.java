// clang-format off
// ============================================================================
// 1660. 纠正二叉树 - 方法一：DFS
//
// 【算法思路】
// 无效节点的右指针错误地指向了同层右侧的某个节点。若采用「先右子树、后左子树」的顺序进行 DFS，
// 被错误指向的右侧节点一定会在无效节点之前被访问并加入集合 vis。
// 因此当遍历到节点 root 时，若发现 root.right 已在 vis 中，即可确认 root 为无效节点，直接返回 null 将其整棵子树移除。
//
// 【图示推演】
// 示例：root = [1, 2, 3]，错误边 2.right -> 3
//   先右后左 DFS：访问 1 -> 访问 3（vis={1, 3}）
//   再访问 2：检查 2.right == 3 已在 vis 中 -> 返回 null
//   最终 1.left 置为 null，返回纠正后的树 [1, null, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问一次。
// 空间复杂度：O(n)，哈希集合 vis 与递归栈空间。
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
    private Set<TreeNode> vis = new HashSet<>();

    public TreeNode correctBinaryTree(TreeNode root) {
        return dfs(root);
    }

    private TreeNode dfs(TreeNode root) {
        // 若右子节点已在 vis 中，说明当前节点无效，返回 null 移除
        if (root == null || vis.contains(root.right)) {
            return null;
        }
        // 将当前节点加入已访问集合
        vis.add(root);
        // 先右后左递归，保证同层右侧节点先被访问
        root.right = dfs(root.right);
        root.left = dfs(root.left);
        return root;
    }
}