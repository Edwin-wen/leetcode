// ============================================================================
// 145. 二叉树的后序遍历 - 方法一：递归
//
// 【算法思路】
// 后序遍历的访问顺序为「左子树 -> 右子树 -> 根节点」。
// 按递归定义先分别遍历左子树与右子树，最后才将当前根节点值加入结果列表。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
//     1
//      ╲
//       2
//      ╱
//     3
// dfs(1): 先 dfs(null) -> 再 dfs(2) -> 最后记 1
// dfs(2): 先 dfs(3) (记 3) -> 再 dfs(null) -> 最后记 2
// 回溯到 1 记录 1 => ans = [3, 2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点访问一次。
// 空间复杂度：O(n)，递归栈深度最坏为树高 n。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func postorderTraversal(root *TreeNode) (ans []int) {
	var dfs func(*TreeNode)
	dfs = func(root *TreeNode) {
		// 递归边界：遇到 nil 返回
		if root == nil {
			return
		}
		// 依次递归左右子树
		dfs(root.Left)
		dfs(root.Right)
		// 在左右子树之后追加当前节点值
		ans = append(ans, root.Val)
	}
	dfs(root)
	return
}