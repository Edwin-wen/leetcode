// clang-format off
// ============================================================================
// 3879. 二叉树中的最大不同路径和 - 方法一：DFS + 哈希表
// 【题目描述】
// 给定一棵 二叉树 的 root，其中每个节点包含一个整数值。
//
// 树中的 有效 路径是指一系列 相连 的节点，使得：
//
// - 路径可以在树中的 任意节点 开始和结束。
//
// - 路径 不 需要经过根节点。
//
// - 路径上的所有节点值都是 不同 的。
//
// 返回一个整数，表示所有有效路径中节点值的 最大 可能总和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [2,2,1]
//
// 输出：3
//
// 解释：
//
// - 路径 2 → 2 是无效的，因为值 2 不唯一。
//
// - 最大和的有效路径是 2 → 1，其和 = 2 + 1 = 3。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,-2,5,null,null,3,5]
//
// 输出：9
//
// 解释：
//
// - 路径 3 → 5 → 5 是无效的，因为值 5 不唯一。
//
// - 最大和的有效路径是 1 → 5 → 3，其和 = 1 + 5 + 3 = 9。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [4,6,6,null,null,null,9]
//
// 输出：19
//
// 解释：
//
// - 路径 6 → 4 → 6 → 9 是无效的，因为值 6 出现了多次。
//
// - 最大和的有效路径是 4 → 6 → 9，其和 = 4 + 6 + 9 = 19。
//
// 提示：
//
// - 树中的节点数范围为 [1, 1000]。
//
// - -1000 <= Node.val <= 1000
//
// 【算法思路】
// 由于路径可以在任意节点起止且不必经过根节点，先用一次 DFS 将二叉树转为无向邻接表 g，记录每个节点的父节点及左右子节点。
// 随后枚举每个节点作为起点，用第二次 DFS 向相邻节点扩展，并用哈希集合 vis 记录当前路径上已出现的节点值以保证值互异，回溯时撤销访问并维护最大路径和。
// 【图示推演】
// 以 root = [1, -2, 5, null, null, 3, 5] 为例：
//   建图：1 ── (-2), 1 ── 5, 5 ── 3, 5 ── 5(右)
//   从节点 1 出发：vis={1} -> 进入 5(vis={1,5}) -> 进入 3(vis={1,5,3})，和为 1+5+3=9
//   从 5 尝试进入右子节点 5 时，因 5 已在 vis 中直接返回 0；最终最大路径和为 9
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为二叉树节点数；空间复杂度：O(n)。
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
    // 构建无向邻接表 g 与当前路径已访问节点值集合 vis
    Map<TreeNode, List<TreeNode>> g = new HashMap<>();
    Set<Integer> vis = new HashSet<>();

    public int maxSum(TreeNode root) {
        dfs(root, null);

        int ans = Integer.MIN_VALUE;
        for (TreeNode node : g.keySet()) {
            // 枚举每个节点作为起点，更新全局最大路径和
            ans = Math.max(ans, dfs2(node));
            vis.clear();
        }
        return ans;
    }

    private void dfs(TreeNode node, TreeNode p) {
        if (node == null) {
            return;
        }
        g.computeIfAbsent(node, k -> new ArrayList<>());
        // 将父节点与左右子节点加入当前节点的邻接表
        g.get(node).add(p);
        g.get(node).add(node.left);
        g.get(node).add(node.right);

        dfs(node.left, node);
        dfs(node.right, node);
    }

    private int dfs2(TreeNode node) {
        // 空节点或节点值已在当前路径出现，停止扩展
        if (node == null || vis.contains(node.val)) {
            return 0;
        }
        vis.add(node.val);
        int res = node.val;
        int best = 0;
        for (TreeNode nxt : g.getOrDefault(node, Collections.emptyList())) {
            // 向各相邻节点递归搜索，取能延伸出的最大后缀和
            best = Math.max(best, dfs2(nxt));
        }
        // 回溯撤销当前节点值的访问标记
        vis.remove(node.val);
        return res + best;
    }
}
