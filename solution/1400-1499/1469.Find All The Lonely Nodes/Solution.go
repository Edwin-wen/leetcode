// ============================================================================
// 1469. 寻找所有的独生节点 - 方法一：DFS
// 【算法思路】
// 独生节点是其父节点的唯一子节点。在 DFS 遍历二叉树时，对每个非空且非叶子的节点检查其左右孩子。
// 若左孩子为空则右孩子为独生节点，若右孩子为空则左孩子为独生节点，将其值加入答案后继续递归遍历左右子树。
// 【图示推演】
// root = [1, 2, 3, null, 4]
// 访问 1: 左右孩子 2、3 均非空 -> 无独生节点
// 访问 2: 左空右为 4 -> 记录独生节点 4; 访问 4: 左右均空(叶子) -> 返回
// 访问 3: 左右均空(叶子) -> 返回; 最终返回 [4]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为二叉树节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
 func getLonelyNodes(root *TreeNode) (ans []int) {
	var dfs func(*TreeNode)
	dfs = func(root *TreeNode) {
		// 节点为空或左右子节点均为空（叶子）时直接返回
		if root == nil || (root.Left == root.Right) {
			return
		}
		if root.Left == nil {
			// 左空右非空，记录右子节点为独生节点
			ans = append(ans, root.Right.Val)
		}
		if root.Right == nil {
			// 右空左非空，记录左子节点为独生节点
			ans = append(ans, root.Left.Val)
		}
		dfs(root.Left)
		dfs(root.Right)
	}
	dfs(root)
	return
}
