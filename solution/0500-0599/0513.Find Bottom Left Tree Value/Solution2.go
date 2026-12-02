// ============================================================================
// 513. 找树左下角的值 - 方法二：深度优先搜索（DFS）
//
// 【算法思路】
// 采用先左后右的遍历顺序递归整棵树，并携带当前深度 curr（根为 1）以及全局最大深度 mx。
// 由于同深度下最左侧节点总是最先被访问到，因此仅当 curr 严格大于 mx（首次抵达更深的一层）时更新 mx 与答案 ans。
//
// 【图示推演】
// 先左后右遍历 [2, 1, 3]：
// 访问 2 (curr=1)：1 > mx(0) -> mx=1, ans=2
// 访问 1 (curr=2)：2 > mx(1) -> mx=2, ans=1
// 访问 3 (curr=2)：2 == mx(2) 不更新 -> 最终返回 1
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(h)（递归栈深度，最坏 O(n)）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findBottomLeftValue(root *TreeNode) int {
	ans, mx := 0, 0
	var dfs func(*TreeNode, int)
	dfs = func(root *TreeNode, curr int) {
		if root == nil {
			return
		}
		// 先递归左子树再递归右子树，保证左节点优先访问
		dfs(root.Left, curr+1)
		dfs(root.Right, curr+1)
		// 首次刷新最大深度时记录最左节点值
		if mx < curr {
			mx = curr
			ans = root.Val
		}
	}
	// 以深度 1 从根节点启动深度优先搜索
	dfs(root, 1)
	return ans
}