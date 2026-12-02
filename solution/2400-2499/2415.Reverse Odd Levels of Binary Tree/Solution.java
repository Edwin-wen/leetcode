// clang-format off
// ============================================================================
// 2415. 反转二叉树的奇数层 - 方法一：BFS 层序遍历
// 【算法思路】
// 使用队列 q 对完美二叉树进行层序遍历，用变量 i 记录当前层号（根节点为第 0 层）。
// 当层号 i 为奇数时，使用双指针从两端向中间两两交换该层所有节点的 val 值（无需改动树结构指针）；同时将当前层节点的左右子节点按顺序入队，进入下一层。
// 【图示推演】
// 以 root = [2, 3, 5, 8, 13, 21, 34] 为例：
//   第 0 层 (偶): [2] -> 不反转，子层 [3, 5] 入队
//   第 1 层 (奇): [3, 5] -> 双指针交换节点值变为 [5, 3]，子层 [8, 13, 21, 34] 入队
//   第 2 层 (偶): [8, 13, 21, 34] -> 不反转，结束
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点总数，每个节点入队出队各一次。
// 空间复杂度：O(n)，队列最多存储最底层 (n+1)/2 个节点。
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
    public TreeNode reverseOddLevels(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        for (int i = 0; !q.isEmpty(); ++i) {
            List<TreeNode> t = new ArrayList<>();
            for (int k = q.size(); k > 0; --k) {
                var node = q.poll();
                // 奇数层记录本层所有节点
                if (i % 2 == 1) {
                    t.add(node);
                }
                if (node.left != null) {
                    // 将下一层的左右子节点入队
                    q.offer(node.left);
                    q.offer(node.right);
                }
            }
            for (int l = 0, r = t.size() - 1; l < r; ++l, --r) {
                // 双指针原地交换奇数层对称节点的 val
                var x = t.get(l).val;
                t.get(l).val = t.get(r).val;
                t.get(r).val = x;
            }
        }
        return root;
    }
}