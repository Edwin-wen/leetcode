// ============================================================================
// 2331. 计算布尔二叉树的值 - 方法一：递归
// 【算法思路】
// 题目给定的是完整二叉树，每个节点要么是叶子节点（左右子树均为空，值为 0 或 1），要么是拥有两个子节点的逻辑运算节点（2=OR，3=AND）。
// 递归求值：若 root.left 为空，直接返回 root.val == 1；否则根据 root.val 是 2 还是 3，对左右子树的递归结果执行逻辑或（||）或逻辑与（&&）。
// 【图示推演】
// root = [2(OR), 1(T), 3(AND), null, null, 0(F), 1(T)]
//   右子树 AND(0, 1) -> False && True = False
//   根节点 OR(1, False) -> True || False = True
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问一次（短路求值时可能更少）。
// 空间复杂度：O(h)，h 为树高，最坏 O(n) 为递归调用栈空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func evaluateTree(root *TreeNode) bool {
	// 叶节点直接返回 Val == 1
	if root.Left == nil {
		return root.Val == 1
	}
	// 节点值为 2 时对左右子树结果取逻辑或
	if root.Val == 2 {
		return evaluateTree(root.Left) || evaluateTree(root.Right)
	} else {
		// 节点值为 3 时对左右子树结果取逻辑与
		return evaluateTree(root.Left) && evaluateTree(root.Right)
	}
}