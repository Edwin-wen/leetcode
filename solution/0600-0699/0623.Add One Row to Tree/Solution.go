// ============================================================================
// 623. 在二叉树中增加一行 - 方法一：DFS
//
// 【算法思路】
// 先处理特殊情况 depth == 1：新建值为 val 的节点作为新根，原树 root 作为其左子树。
// 当 depth > 1 时，从根节点（深度 1）开始深度优先遍历，当到达深度 depth - 1 的节点 cur 时，创建两个值为 val 的新节点分别承接 cur 原来的左、右子树，并挂回 cur 的左右指针，随后剪枝返回。
//
// 【图示推演】
// root = [4, 2, 6, 3, 1, 5], val = 1, depth = 2
//   根节点 4 处于深度 1 == depth - 1:
//     原左子树 2 -> 新左节点(1).left = 2
//     原右子树 6 -> 新右节点(1).right = 6
//     4.left = 新左(1), 4.right = 新右(1)
//   结果树第 2 层新增 [1, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏递归栈深度），其中 n 为二叉树节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func addOneRow(root *TreeNode, val int, depth int) *TreeNode {
	// 特判 depth == 1，创建新根并把原根挂到左侧
	if depth == 1 {
		return &TreeNode{Val: val, Left: root}
	}
	var dfs func(root *TreeNode, d int)
	dfs = func(root *TreeNode, d int) {
		if root == nil {
			return
		}
		// 抵达第 depth - 1 层时构造两个新节点分别承接原左右子树
		if d == depth-1 {
			l, r := &TreeNode{Val: val, Left: root.Left}, &TreeNode{Val: val, Right: root.Right}
			// 更新当前节点的左右指针并提前剪枝返回
			root.Left, root.Right = l, r
			return
		}
		// 继续递归向下寻找深度为 depth - 1 的节点
		dfs(root.Left, d+1)
		dfs(root.Right, d+1)
	}
	dfs(root, 1)
	return root
}