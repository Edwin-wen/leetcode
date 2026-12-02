// clang-format off
// ============================================================================
// 993. 二叉树的堂兄弟节点 - 方法一：BFS
// 【算法思路】
// 堂兄弟节点要求深度相同且父节点不同。利用队列进行层序遍历，队列中同时保存 (当前节点, 父节点) 二元组。
// 按层推进深度 depth，遇到值为 x 或 y 的节点时分别记录其深度与父节点，遍历完成后判断 d1 == d2 && p1 != p2 即可。
// 【图示推演】
// 示例：root = [1, 2, 3, null, 4, null, 5], x = 5, y = 4
//   depth=0: 出队 (1, null) -> 入队 (2, 1), (3, 1)
//   depth=1: 出队 (2, 1), (3, 1) -> 入队 (4, 2), (5, 3)
//   depth=2: 遇到 4 记录 (d2=2, p2=2)，遇到 5 记录 (d1=2, p1=3)
//   判断：d1 == d2 (2 == 2) 且 p1 != p2 (3 != 2) -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队出队各一次。空间复杂度：O(n)。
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
    public boolean isCousins(TreeNode root, int x, int y) {
        Deque<TreeNode[]> q = new ArrayDeque<>();
        // 队列元素为长度 2 的数组 [当前节点, 父节点]
        q.offer(new TreeNode[] {root, null});
        int d1 = 0, d2 = 0;
        TreeNode p1 = null, p2 = null;
        for (int depth = 0; !q.isEmpty(); ++depth) {
            for (int n = q.size(); n > 0; --n) {
                TreeNode[] t = q.poll();
                TreeNode node = t[0], parent = t[1];
                // 找到 x 或 y 时记录对应的深度与父节点
                if (node.val == x) {
                    d1 = depth;
                    p1 = parent;
                } else if (node.val == y) {
                    d2 = depth;
                    p2 = parent;
                }
                if (node.left != null) {
                    q.offer(new TreeNode[] {node.left, node});
                }
                if (node.right != null) {
                    q.offer(new TreeNode[] {node.right, node});
                }
            }
        }
        // 深度相同且父节点不同则为堂兄弟节点
        return p1 != p2 && d1 == d2;
    }
}