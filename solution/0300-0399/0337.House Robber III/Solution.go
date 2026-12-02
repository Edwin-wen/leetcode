// ============================================================================
// 337. 打家劫舍 III - 方法一：树形 DP
//
// 【算法思路】
// 二叉树上直接相连的父子节点不能同时被盗取，每个节点仅有「偷」与「不偷」两种状态，适合采用后序遍历进行树形动态规划。
// 定义 dfs(root) 返回二元组 (a, b)：a 表示偷取当前节点 root 时子树能获得的最大金额；b 表示不偷取当前节点 root 时子树能获得的最大金额。
// 空节点返回 (0, 0)。对于非空节点，递归获取左子树 (la, lb) 与右子树 (ra, rb)：若偷 root，左右孩子均不能偷，故 a = root.val + lb + rb；若不偷 root，左右孩子各自偷或不偷均可，取最优之和 b = max(la, lb) + max(ra, rb)。
//
// 【图示推演】
// 以 root = [3, 2, 3, null, 3, null, 1] 为例：
//   叶子 3 -> (3, 0); 叶子 1 -> (1, 0)
//   左子 2 -> 偷: 2+0=2, 不偷: max(3,0)=3 -> 返回 (2, 3)
//   右子 3 -> 偷: 3+0=3, 不偷: max(1,0)=1 -> 返回 (3, 1)
//   根 3   -> 偷: 3+3+1=7, 不偷: max(2,3)+max(3,1)=6 -> 返回 max(7, 6) = 7
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点仅访问一次。
// 空间复杂度：O(n)，递归调用栈最坏深度为 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func rob(root *TreeNode) int {
	var dfs func(*TreeNode) (int, int)
	dfs = func(root *TreeNode) (int, int) {
		// 空节点返回 (0, 0)
		if root == nil {
			return 0, 0
		}
		// 递归求解左右子树的两种状态收益
		la, lb := dfs(root.Left)
		ra, rb := dfs(root.Right)
		// 分别计算「偷当前节点」与「不偷当前节点」的最大金额
		return root.Val + lb + rb, max(la, lb) + max(ra, rb)
	}
	a, b := dfs(root)
	// 返回根节点两种决策的较大值
	return max(a, b)
}