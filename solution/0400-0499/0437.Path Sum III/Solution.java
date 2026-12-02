// clang-format off
// ============================================================================
// 437. 路径总和 III - 方法一：前缀和 + 哈希表 + 回溯
//
// 【算法思路】
// 树上自顶向下的路径和问题，可转化为从根节点到当前节点的路径前缀和之差：若祖先节点前缀和为 s - targetSum，则该祖先的下一节点到当前节点的路径和恰好为 targetSum。
// 先序递归遍历二叉树并维护全局哈希表 cnt（记录当前根到当前节点路径上各前缀和的出现次数，初始 cnt[0] = 1 以覆盖从根节点直接起步的路径）。
// 到达节点 node 时先累加当前前缀和 s，将 cnt[s - targetSum] 计入答案，再将 cnt[s] 加 1 递归左右子树；离开节点回溯时务必将 cnt[s] 减 1，防止跨分支误匹配。
//
// 【图示推演】
// 以根到路径 10 -> 5 -> 3，targetSum = 8 为例（初始 cnt = {0: 1}）：
//   访问 10: s=10, 查 cnt[10-8=2]=0; cnt[10]=1
//   访问  5: s=15, 查 cnt[15-8=7]=0; cnt[15]=1
//   访问  3: s=18, 查 cnt[18-8=10]=1 -> 找到路径 5->3 (和=8)！
//   回溯离开 3 和 5 时，分别将 cnt[18]、cnt[15] 减 1，避免影响右子树。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点访问一次且哈希表操作为 O(1)。
// 空间复杂度：O(n)，哈希表与递归栈在最坏情况下均占用 O(n) 空间。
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
    private Map<Long, Integer> cnt = new HashMap<>();
    private int targetSum;

    public int pathSum(TreeNode root, int targetSum) {
        // 预设前缀和 0L 的次数为 1，并全程使用 long 防止节点累加溢出
        cnt.put(0L, 1);
        this.targetSum = targetSum;
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, long s) {
        if (node == null) {
            return 0;
        }
        s += node.val;
        // 累加当前节点结尾的合法路径数量
        int ans = cnt.getOrDefault(s - targetSum, 0);
        cnt.merge(s, 1, Integer::sum);
        ans += dfs(node.left, s);
        ans += dfs(node.right, s);
        // 回溯恢复现场：退出当前节点前将 cnt[s] 减 1
        cnt.merge(s, -1, Integer::sum);
        return ans;
    }
}