// clang-format off
// ============================================================================
// 1609. 奇偶树 - 方法一：BFS
// 【算法思路】
// 奇偶树要求偶数层（0, 2, ...）节点全为奇数且从左到右严格递增，奇数层（1, 3, ...）节点全为偶数且从左到右严格递减。
// 使用队列进行层序遍历（BFS），维护当前层奇偶标志 even 与前驱节点值 prev（偶数层初始化为 0，奇数层初始化为极大值）；逐个出队校验奇偶性与单调性，不满足立即返回 false，每层结束后翻转 even。
// 【图示推演】
// 以 root = [1, 10, 4, 3, null, 7, 9] 为例：
// 第 0 层（偶层，奇且递增）：prev = 0 -> 1（奇，1 > 0）OK
// 第 1 层（奇层，偶且递减）：prev = INF -> 10（偶，< INF）-> 4（偶，< 10）OK
// 第 2 层（偶层，奇且递增）：prev = 0 -> 3 -> 7 -> 9（均为奇且严格递增）OK -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好入队和出队一次。
// 空间复杂度：O(n)，队列中最多同时存储二叉树最宽一层的节点。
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
    public boolean isEvenOddTree(TreeNode root) {
        boolean even = true;
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            // 按层奇偶性初始化前驱哨兵值
            int prev = even ? 0 : 1000001;
            for (int n = q.size(); n > 0; --n) {
                root = q.pollFirst();
                // 偶数层要求节点值为奇数且严格递增
                if (even && (root.val % 2 == 0 || prev >= root.val)) {
                    return false;
                }
                // 奇数层要求节点值为偶数且严格递减
                if (!even && (root.val % 2 == 1 || prev <= root.val)) {
                    return false;
                }
                prev = root.val;
                if (root.left != null) {
                    q.offer(root.left);
                }
                if (root.right != null) {
                    q.offer(root.right);
                }
            }
            // 本层结束，翻转奇偶层标志
            even = !even;
        }
        return true;
    }
}