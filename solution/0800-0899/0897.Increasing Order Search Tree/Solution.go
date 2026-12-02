// ============================================================================
// 897. 递增顺序搜索树 - 方法一：DFS 中序遍历
//
// 【算法思路】
// 二叉搜索树的中序遍历结果天然是有序递增序列，因此只需在中序遍历过程中原地修改结点指针，即可将其展平为只有右子结点的单链表。
// 创建一个虚拟头结点 dummy（右孩子指向 root），并用指针 prev 指向链尾（初始为 dummy）。
// 中序遍历访问到当前结点 root 时，先递归左子树，接着令 prev.right = root、清空 root.left = null 并推进 prev = root，最后递归右子树；遍历完成后返回 dummy.right。
//
// 【图示推演】
// 以 root = [5, 3, 6, 2, 4] 为例：
//    5            dummy -> 2 -> 3 -> 4 -> 5 -> 6
//   ╱ ╲            （所有结点的 left 均置为空）
//  3   6
// ╱ ╲
// 2  4
// 中序访问顺序为 2 -> 3 -> 4 -> 5 -> 6，prev 依次串接各结点并断开左指针。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏情况下树退化为链，递归栈深为 n），其中 n 为结点个数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func increasingBST(root *TreeNode) *TreeNode {
	// 建立哑结点 dummy 与尾指针 prev
	dummy := &TreeNode{Val: 0, Right: root}
	prev := dummy
	var dfs func(root *TreeNode)
	dfs = func(root *TreeNode) {
		if root == nil {
			return
		}
		// 先递归展平左子树
		dfs(root.Left)
		// 将当前结点接到 prev.Right，清空左指针并更新 prev
		prev.Right = root
		root.Left = nil
		prev = root
		// 再递归展平右子树
		dfs(root.Right)
	}
	dfs(root)
	return dummy.Right
}