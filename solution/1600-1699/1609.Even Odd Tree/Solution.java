// clang-format off
// ============================================================================
// 1609. 奇偶树 - 方法一：BFS
// 【题目描述】
// 如果一棵二叉树满足下述几个条件，则可以称为 奇偶树 ：
//
// - 二叉树根节点所在层下标为 0 ，根的子节点所在层下标为 1 ，根的孙节点所在层下标为 2 ，依此类推。
//
// - 偶数下标 层上的所有节点的值都是 奇 整数，从左到右按顺序 严格递增
//
// - 奇数下标 层上的所有节点的值都是 偶 整数，从左到右按顺序 严格递减
//
// 给你二叉树的根节点，如果二叉树为 奇偶树 ，则返回 true ，否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,10,4,3,null,7,9,12,8,6,null,null,2]
// 输出：true
// 解释：每一层的节点值分别是：
// 0 层：[1]
// 1 层：[10,4]
// 2 层：[3,7,9]
// 3 层：[12,8,6,2]
// 由于 0 层和 2 层上的节点值都是奇数且严格递增，而 1 层和 3 层上的节点值都是偶数且严格递减，因此这是一棵奇偶树。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [5,4,2,3,3,7]
// 输出：false
// 解释：每一层的节点值分别是：
// 0 层：[5]
// 1 层：[4,2]
// 2 层：[3,3,7]
// 2 层上的节点值不满足严格递增的条件，所以这不是一棵奇偶树。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [5,9,1,3,5,7]
// 输出：false
// 解释：1 层上的节点值应为偶数。
//
// 示例 4：
//
// 输入：root = [1]
// 输出：true
//
// 示例 5：
//
// 输入：root = [11,8,6,1,3,9,11,30,20,18,16,12,10,4,2,17]
// 输出：true
//
// 提示：
//
// - 树中节点数在范围 [1, 10^5] 内
//
// - 1
//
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