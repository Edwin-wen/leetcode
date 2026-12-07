// clang-format off
// ============================================================================
// 111. 二叉树的最小深度 - 方法二：广度优先搜索（BFS 最短路）
//
// 【题目描述】
// 给定一个二叉树，找出其最小深度。
//
// 最小深度是从根节点到最近叶子节点的最短路径上的节点数量。
//
// 说明：叶子节点是指没有子节点的节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：2
//
// 示例 2：
//
// 输入：root = [2,null,3,null,4,null,5,null,6]
// 输出：5
//
// 提示：
//
// - 树中节点数的范围在 [0, 10^5] 内
//
// - -1000
//
// 【算法思路】
// 最小深度本质上是树中从根出发到最近叶子节点的最短路径长度，非常适合用 BFS 按层扩张求解：
// 1. 空树直接返回 0；否则将根节点入队，深度 ans 初始化为 0；
// 2. 每轮外层循环代表向下一层（ans 自增 1），锁定当前层队列大小并逐一取出节点；
// 3. 一旦遇到第一个左右子节点均为空的叶子节点，当前层数 ans 即为全局最小深度，立即返回；
// 4. 否则将其非空子节点入队，继续搜索下一层。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
// 第 1 层 (ans=1)：出队 3 -> 非叶子，入队 [9, 20]
// 第 2 层 (ans=2)：出队 9 -> left==null && right==null，遇到首个叶子！立即返回 ans = 2
// 相比 DFS，BFS 无需深入遍历节点 20 下的更深子树即可提前结束。
//
// 【复杂度分析】
// 时间复杂度：O(n)，最坏情况下遍历整棵树；空间复杂度：O(n)，队列最多存储一层节点。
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
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int ans = 0;
        while (true) {
            // 每进入一层，深度计数器 ans 递增 1
            ++ans;
            // 按当前队列长度遍历本层全部节点
            for (int n = q.size(); n > 0; n--) {
                TreeNode node = q.poll();
                // 首次命中叶子节点时即为最近叶子，立即返回
                if (node.left == null && node.right == null) {
                    return ans;
                }
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }
        }
    }
}