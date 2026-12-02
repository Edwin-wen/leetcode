// clang-format off
// ============================================================================
// 1973. 值等于子节点值之和的节点数量 - 方法一：后序遍历（递归）
//
// 【算法思路】
// 1. 设计递归函数 dfs(root) 返回以 root 为根的整棵子树节点值之和（空节点返回 0）。
// 2. 采用后序遍历，先递归求出左子树和 l 与右子树和 r；若 l + r == root.val，说明当前节点值等于其所有子孙节点之和，答案加 1。
// 3. 向上返回 root.val + l + r 供父节点汇总。
//
// 【图示推演】
// 示例：root = [10, 3, 4, 2, 1]
//         10
//        ╱  ╲
//       3    4
//      ╱ ╲
//     2   1
//   后序汇总：节点 2 返回 2，节点 1 返回 1 -> 节点 3：2+1==3 (ans=1) 返回 6
//   节点 4 返回 4 -> 节点 10：6+4==10 (ans=2) 返回 20 -> 答案 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点访问一次。
// 空间复杂度：O(h)，其中 h 为树高，最坏链状树时为 O(n)。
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
    private int ans;

    public int equalToDescendants(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        // 后序递归求左右子树节点和
        int l = dfs(root.left);
        int r = dfs(root.right);
        // 判断当前节点值是否等于所有子孙节点之和
        if (l + r == root.val) {
            ++ans;
        }
        // 返回包含当前节点的整棵子树之和
        return root.val + l + r;
    }
}
