// ============================================================================
// 129. 求根节点到叶节点数字之和 - 方法一：DFS
//
// 【算法思路】
// 从根节点向下遍历每条路径时，每向下走一层就把已有路径前缀数字乘 10 并加上当前节点值，即 s = s * 10 + root.val。
// 定义 dfs(root, s) 返回以当前节点为起点、已携带前缀数值 s 时，该子树内所有根到叶路径代表的数字总和。
// 若节点为空返回 0；若当前节点为叶子节点（左右子树均为空），则直接返回完整数字 s；否则递归累加左右子树的返回值。
//
// 【图示推演】
// 示例：root = [4, 9, 0, 5, 1]
//         4 (s=4)
//        ╱ ╲
//   (49) 9   0 (s=40, 叶子 -> 返回 40)
//      ╱ ╲
//    5     1
// (495)   (491)
// 总和 = (495 + 491) + 40 = 1026
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被访问一次，n 为节点总数。
// - 空间复杂度：O(h)，h 为二叉树高度（递归栈开销），最坏 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func sumNumbers(root *TreeNode) int {
	var dfs func(*TreeNode, int) int
	dfs = func(root *TreeNode, s int) int {
		if root == nil {
			return 0
		}
		// 每向下走一层，路径代表的数字扩大 10 倍并加上当前节点值
		s = s*10 + root.Val
		// 遇到叶子节点时结束当前路径并返回数值 s
		if root.Left == nil && root.Right == nil {
			return s
		}
		// 汇总左右子树各叶子路径数字总和
		return dfs(root.Left, s) + dfs(root.Right, s)
	}
	return dfs(root, 0)
}