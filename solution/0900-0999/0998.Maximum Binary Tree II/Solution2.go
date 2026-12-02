// ============================================================================
// 998. 最大二叉树 II - 方法二：迭代
// 【算法思路】
// 若 val 大于根节点值，直接构造新根并将原 root 接为其左子树；否则沿着右链不断向下移动指针 curr，直到 curr.right 为空或 curr.right.val < val。
// 此时将原 curr.right 挂到新节点 node 的左子树位置（因为它在数组中位于 val 左侧），再令 curr.right = node 即可完成插入。
// 【图示推演】
// 示例：root = [5, 2, 3, null, 1], val = 4
//   root=5 > 4，curr=5，其右孩子 3 < 4，停止循环
//   令 node(4).left = 3，再令 5.right = node(4)
//   最终右链变为 5 -> 4(left: 3)
// 【复杂度分析】
// 时间复杂度：O(h)，h 为右链长度（最坏 O(n)）。空间复杂度：O(1)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func insertIntoMaxTree(root *TreeNode, val int) *TreeNode {
	// val 大于根节点时直接作为新根返回
	if root.Val < val {
		return &TreeNode{val, root, nil}
	}
	node := &TreeNode{Val: val}
	curr := root
	// 沿右链迭代定位插入位置
	for curr.Right != nil && curr.Right.Val > val {
		curr = curr.Right
	}
	// 旧右子树作为新节点左子树，新节点接在 curr 右侧
	node.Left = curr.Right
	curr.Right = node
	return root
}