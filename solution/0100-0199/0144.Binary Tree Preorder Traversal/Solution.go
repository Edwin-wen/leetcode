// ============================================================================
// 144. 二叉树的前序遍历 - 方法一：递归遍历
//
// 【算法思路】
// 前序遍历的访问顺序为「根节点 -> 左子树 -> 右子树」。
// 利用递归定义：遇空节点直接返回；否则先将当前节点值加入结果列表，再依次递归遍历左、右子树。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
//     1
//      ╲
//       2
//      ╱
//     3
// dfs(1): 记录 1 -> dfs(null) 返回 -> dfs(2)
// dfs(2): 记录 2 -> dfs(3) -> dfs(null) 返回
// dfs(3): 记录 3 -> 左右均为空返回  => ans = [1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好被访问一次。
// 空间复杂度：O(n)，递归调用栈深度最坏为树高 n（链状树）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func preorderTraversal(root *TreeNode) (ans []int) {
	var dfs func(*TreeNode)
	dfs = func(root *TreeNode) {
		// 空节点作为递归终止条件
		if root == nil {
			return
		}
		// 按「根-左-右」顺序先追加根节点值
		ans = append(ans, root.Val)
		// 递归处理左右子树
		dfs(root.Left)
		dfs(root.Right)
	}
	dfs(root)
	return
}