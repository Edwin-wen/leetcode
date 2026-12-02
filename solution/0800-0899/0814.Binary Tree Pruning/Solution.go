// ============================================================================
// 814. 二叉树剪枝 - 方法一：递归
// 【算法思路】
// 一棵子树是否需要被移除，取决于它自身及其所有后代中是否完全不包含值为 1 的节点，这天然适合后序遍历（自底向上）处理。
// 先递归对左、右子树进行剪枝并更新 root.left 和 root.right；回溯到当前节点时，若 root.val == 0 且剪枝后的左右子树均为空，则说明以 root 为根的子树全为 0，应返回空节点将其剪除，否则保留 root。
// 【图示推演】
// 示例：root = [1, null, 0, 0, 1]
//        1                1
//         ╲                ╲
//          0       ==>      0
//         ╱ ╲                ╲
//        0   1                1
// 底层左侧值为 0 的叶节点被剪成 null；中间值为 0 的节点因右孩子仍为 1 故保留。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点仅访问一次。
// 空间复杂度：O(n)，递归栈空间最坏情况下与树高成正比。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func pruneTree(root *TreeNode) *TreeNode {
	if root == nil {
		return nil
	}
	// 先递归剪除左右子树中不含 1 的部分
	root.Left = pruneTree(root.Left)
	root.Right = pruneTree(root.Right)
	// 若当前节点为 0 且已变为叶子节点，则返回 nil 剪枝
	if root.Val == 0 && root.Left == nil && root.Right == nil {
		return nil
	}
	// 否则保留并返回当前节点
	return root
}