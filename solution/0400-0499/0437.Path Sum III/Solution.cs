// ============================================================================
// 437. 路径总和 III - 方法一：前缀和 + 哈希表 + 回溯
//
// 【题目描述】
// 给定一个二叉树的根节点 root ，和一个整数 targetSum ，求该二叉树里节点值之和等于 targetSum 的 路径 的数目。
//
// 路径 不需要从根节点开始，也不需要在叶子节点结束，但是路径方向必须是向下的（只能从父节点到子节点）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
// 输出：3
// 解释：和等于 8 的路径有 3 条，如图所示。
//
// 示例 2：
//
// 输入：root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
// 输出：3
//
// 提示:
//
// - 二叉树的节点个数的范围是 [0,1000]
//
// - -10^9
//
// - -1000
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

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     public int val;
 *     public TreeNode left;
 *     public TreeNode right;
 *     public TreeNode(int val=0, TreeNode left=null, TreeNode right=null) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution {
    public int PathSum(TreeNode root, int targetSum) {
        Dictionary<long, int> cnt = new Dictionary<long, int>();
        
        int Dfs(TreeNode node, long s) {
            if (node == null) {
                return 0;
            }
            s += node.val;
            // 统计以当前节点结尾且路径和等于 targetSum 的祖先起点数目
            int ans = cnt.GetValueOrDefault(s - targetSum, 0);
            // 将当前前缀和频次加 1 后向左右子树递归
            cnt[s] = cnt.GetValueOrDefault(s, 0) + 1;
            ans += Dfs(node.left, s);
            ans += Dfs(node.right, s);
            // 回溯撤销当前前缀和计数，保证各条向下路径独立
            cnt[s]--;
            return ans;
        }
        
        cnt[0] = 1;
        return Dfs(root, 0);
    }
}
