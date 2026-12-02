// ============================================================================
// 783. 二叉搜索树节点最小距离 - 方法一：中序遍历
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列是严格单调递增的，因此任意两节点值的最小绝对差必然出现在中序遍历的某两个相邻节点之间。
// 在递归中序遍历过程中维护前驱节点的值 pre（初始置为极小值 -inf）与当前最小差值 ans（初始置为极大值 inf）。
// 每次访问当前节点时，先递归左子树，然后用 root.val - pre 更新 ans 并更新 pre = root.val，最后递归右子树。
//
// 【图示推演】
// 示例：root = [4, 2, 6, 1, 3]
// 中序访问顺序：1 -> 2 -> 3 -> 4 -> 6
// 访问 1: pre=-inf -> pre=1
// 访问 2: ans=min(inf, 2-1)=1, pre=2
// 访问 3: ans=min(1, 3-2)=1, pre=3
// 访问 4: ans=min(1, 4-3)=1, pre=4 -> 最终返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉搜索树节点总数，每个节点访问一次。
// - 空间复杂度：O(h)，递归栈深度为树高 h，最坏退化为链表时为 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func minDiffInBST(root *TreeNode) int {
	const inf int = 1 << 30
	// 初始化最小差值 ans 与前驱节点值 pre
	ans, pre := inf, -inf
	var dfs func(*TreeNode)
	dfs = func(root *TreeNode) {
		if root == nil {
			return
		}
		// 按「左-根-右」中序遍历，有序相邻节点作差并刷新 pre
		dfs(root.Left)
		ans = min(ans, root.Val-pre)
		pre = root.Val
		// 继续中序遍历右子树
		dfs(root.Right)
	}
	dfs(root)
	return ans
}