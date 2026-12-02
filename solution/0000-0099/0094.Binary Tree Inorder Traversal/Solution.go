// ============================================================================
// 94. 二叉树的中序遍历 - 方法一：递归遍历
//
// 【算法思路】
// 二叉树的中序遍历定义为按照「左子树 -> 根节点 -> 右子树」的顺序访问所有节点。
// 使用递归函数 dfs(root)：若当前节点为空则直接返回；否则先递归遍历 root.left，再将 root.val 加入结果数组，最后递归遍历 root.right。
//
// 【图示推演】
// 示例：root = [1, null, 2, 3]
//     1
//      ╲
//       2
//      ╱
//     3
// 执行顺序：dfs(1) -> 左子树空 -> 记录 1 -> dfs(2) -> dfs(3) -> 左空记录 3 -> 右空 -> 返回记录 2 -> 右空
// 遍历结果：[1, 3, 2]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好访问一次；空间复杂度：O(n)，取决于递归调用栈深度。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func inorderTraversal(root *TreeNode) (ans []int) {
	var dfs func(*TreeNode)
	dfs = func(root *TreeNode) {
		if root == nil {
			return
		}
		// 优先深入左子树
		dfs(root.Left)
		// 访问当前节点并写入结果切片
		ans = append(ans, root.Val)
		// 再处理右子树，严格遵循左-根-右顺序
		dfs(root.Right)
	}
	dfs(root)
	return
}