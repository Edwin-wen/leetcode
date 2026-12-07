// clang-format off
// ============================================================================
// 968. 监控二叉树 - 方法一：动态规划（树形 DP）
//
// 【题目描述】
// 给定一个二叉树，我们在树的节点上安装摄像头。
//
// 节点上的每个摄影头都可以监视其父对象、自身及其直接子对象。
//
// 计算监控树的所有节点所需的最小摄像头数量。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：[0,0,null,0,0]
// 输出：1
// 解释：如图所示，一台摄像头足以监控所有节点。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：[0,0,null,0,null,0,null,null,0]
// 输出：2
// 解释：需要至少两个摄像头来监视树的所有节点。 上图显示了摄像头放置的有效位置之一。
//
// 提示：
//
// - 给定树的节点数的范围是 [1, 1000]。
//
// - 每个节点的值都是 0。
//
// 【算法思路】
// 每个节点上的摄像头可监控自身、父节点和直接子节点，求覆盖整棵树所需的最少摄像头数。
// 自底向上递归返回当前子树在三种状态下的最少摄像头数：(a) 当前节点安装摄像头；(b) 当前节点无摄像头但被子节点监控；(c) 当前节点无摄像头且未被子节点监控（留待父节点覆盖）。
// 根节点没有父节点，因此最终不能处于状态 c，答案取根节点的 min(a, b)。
//
// 【图示推演】
// 以示例 1 [0,0,null,0,0] 为例（记叶节点为 L，其父为 P，根为 R）：
//   叶节点 L：左右空子树返回 (inf,0,0) -> a=1, b=inf, c=0 => (1, inf, 0)
//   节点 P（两叶为子）：
//     a = 1 + min(L) + min(R) = 1 + 0 + 0 = 1
//     b = min(1+inf, inf+1, 1+1) = 2
//     c = inf + inf = inf => (1, 2, inf)
//   根节点 R（左子 P=(1,2,inf), 右空=(inf,0,0)）：
//     a = 1 + 1 + 0 = 2, b = 1 + 0 = 1, c = 2 + 0 = 2
//   最终取 min(a, b) = min(2, 1) = 1。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数（递归栈深最坏 O(n)）。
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
    public int minCameraCover(TreeNode root) {
        // 根节点无父节点兜底，最终仅能选择状态 0（装摄像头）或状态 1（被子覆盖）
        int[] ans = dfs(root);
        return Math.min(ans[0], ans[1]);
    }

    private int[] dfs(TreeNode root) {
        // 空节点不可放置摄像头，状态 0 置为极大值 1<<29
        if (root == null) {
            return new int[] {1 << 29, 0, 0};
        }
        var l = dfs(root.left);
        var r = dfs(root.right);
        // 当前节点装摄像头，左右子树均取三种状态最小代价
        int a = 1 + Math.min(Math.min(l[0], l[1]), l[2]) + Math.min(Math.min(r[0], r[1]), r[2]);
        // 当前节点被子节点监控，至少一侧子节点必须装摄像头
        int b = Math.min(Math.min(l[0] + r[1], l[1] + r[0]), l[0] + r[0]);
        // 当前节点留待父节点监控，左右子节点都必须已被其子树监控
        int c = l[1] + r[1];
        return new int[] {a, b, c};
    }
}