// clang-format off
// ============================================================================
// 1302. 层数最深叶子节点的和 - 方法一：BFS
// 【题目描述】
// 给你一棵二叉树的根节点 root ，请你返回 层数最深的叶子节点的和 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,null,6,7,null,null,null,null,8]
// 输出：15
//
// 示例 2：
//
// 输入：root = [6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]
// 输出：19
//
// 提示：
//
// - 树中节点数目在范围 [1, 10^4] 之间。
//
// - 1
//
// 【算法思路】
// 利用队列对二叉树进行层序遍历（BFS），每次处理完一整层的节点。
// 每进入新的一层都将 ans 重置为 0 并累加该层所有节点值，当队列为空时，最后一次统计的 ans 恰好就是最深一层叶子节点的和。
// 【图示推演】
// 示例: root = [1,2,3,4,5,null,6,7,null,null,null,null,8]
// 第 1 层: [1]       -> ans = 1
// 第 2 层: [2, 3]    -> ans = 5
// 第 3 层: [4, 5, 6] -> ans = 15
// 第 4 层: [7, 8]    -> ans = 15 (队列为空，循环结束)
// 返回 ans = 15
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队和出队各一次。
// 空间复杂度：O(n)，队列最多同时存储一层节点，最坏为 O(n)。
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
    public int deepestLeavesSum(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int ans = 0;
        while (!q.isEmpty()) {
            // 每进入新的一层便重置当前层节点和
            ans = 0;
            // 按当前队列长度遍历整层节点并累加
            for (int k = q.size(); k > 0; --k) {
                TreeNode node = q.poll();
                ans += node.val;
                // 将存在的左右子节点入队
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }
        }
        return ans;
    }
}
