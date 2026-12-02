// clang-format off
// ============================================================================
// 637. 二叉树的层平均值 - 方法一：BFS
//
// 【算法思路】
// 利用队列按层进行广度优先遍历（BFS）。
// 每轮循环开始前先记录当前层的节点总数 n = len(q)，随后依次弹出这 n 个节点，将节点值累加到 s（注意防 32 位整型溢出），并把非空左右孩子入队；本层遍历完毕后将 s / n 加入结果数组。
//
// 【图示推演】
// root = [3, 9, 20, null, null, 15, 7]
//   第0层 q=[3],     n=1, s=3       -> 均值 3.0
//   第1层 q=[9, 20], n=2, s=9+20=29 -> 均值 14.5
//   第2层 q=[15, 7], n=2, s=15+7=22 -> 均值 11.0
// 输出 [3.0, 14.5, 11.0]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            // 锁定当前队列长度 n 作为本层节点个数
            int n = q.size();
            long s = 0;
            for (int i = 0; i < n; ++i) {
                root = q.pollFirst();
                // 使用 long 累加节点值防止极端和溢出
                s += root.val;
                if (root.left != null) {
                    q.offer(root.left);
                }
                if (root.right != null) {
                    q.offer(root.right);
                }
            }
            // 计算本层均值并加入答案列表
            ans.add(s * 1.0 / n);
        }
        return ans;
    }
}