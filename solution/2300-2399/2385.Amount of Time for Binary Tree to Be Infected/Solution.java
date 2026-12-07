// clang-format off
// ============================================================================
// 2385. 感染二叉树需要的总时间 - 方法一：两次 DFS
// 【题目描述】
// 给你一棵二叉树的根节点 root ，二叉树中节点的值 互不相同 。另给你一个整数 start 。在第 0 分钟，感染 将会从值为 start 的节点开始爆发。
//
// 每分钟，如果节点满足以下全部条件，就会被感染：
//
// - 节点此前还没有感染。
//
// - 节点与一个已感染节点相邻。
//
// 返回感染整棵树需要的分钟数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,5,3,null,4,10,6,9,2], start = 3
// 输出：4
// 解释：节点按以下过程被感染：
// - 第 0 分钟：节点 3
// - 第 1 分钟：节点 1、10、6
// - 第 2 分钟：节点5
// - 第 3 分钟：节点 4
// - 第 4 分钟：节点 9 和 2
// 感染整棵树需要 4 分钟，所以返回 4 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1], start = 1
// 输出：0
// 解释：第 0 分钟，树中唯一一个节点处于感染状态，返回 0 。
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^5] 内
//
// - 1 <= Node.val <= 10^5
//
// - 每个节点的值 互不相同
//
// - 树中必定存在值为 start 的节点
//
// 【算法思路】
// 感染沿树的无向边每分钟向外扩散一层，因此感染整棵树的总时间等价于以 start 为根时树的最大深度（最远节点距离）。
// 第一次 DFS 遍历二叉树，将每条父子边双向写入无向邻接表 g；第二次从 start 出发做 DFS，传递父节点 fa 防止走回头路，递归求最大深度。
// 【图示推演】
// 以 root = [1,5,3,null,4,10,6,9,2], start = 3 为例：
//   建无向图后以 3 为起点扩散：
//   t=0: 3
//   t=1: 3 -> {1, 10, 6}
//   t=2: 1 -> {5}
//   t=3: 5 -> {4}
//   t=4: 4 -> {9, 2}  => 最远距离为 4
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，建图与求最远距离各遍历一次。
// 空间复杂度：O(n)，用于存储无向邻接表与递归调用栈。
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
    private Map<Integer, List<Integer>> g = new HashMap<>();

    public int amountOfTime(TreeNode root, int start) {
        dfs(root, null);
        // 从感染起点 start 开始求最大深度
        return dfs2(start, -1);
    }

    private void dfs(TreeNode node, TreeNode fa) {
        if (node == null) {
            return;
        }
        if (fa != null) {
            // 将当前节点与父节点互相加入邻接表
            g.computeIfAbsent(node.val, k -> new ArrayList<>()).add(fa.val);
            g.computeIfAbsent(fa.val, k -> new ArrayList<>()).add(node.val);
        }
        dfs(node.left, node);
        dfs(node.right, node);
    }

    private int dfs2(int node, int fa) {
        int ans = 0;
        for (int nxt : g.getOrDefault(node, List.of())) {
            // 避免回到父节点，递归计算子树最远距离
            if (nxt != fa) {
                ans = Math.max(ans, 1 + dfs2(nxt, node));
            }
        }
        return ans;
    }
}