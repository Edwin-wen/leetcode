// ============================================================================
// 1430. 判断给定的序列是否是二叉树从根到叶的路径 - 方法一：DFS
// 【算法思路】
// 设计递归函数 dfs(root, u)，表示当前位于节点 root，且正在匹配序列 arr[u] 时，是否存在从当前节点出发到达某个叶子节点的路径与 arr[u..] 完全一致。
// 递归边界与剪枝：若当前节点为空，或其值不等于 arr[u]，则当前路径不匹配，直接返回 false。
// 若已匹配到序列末尾 (u == arr.length - 1)，则必须同时满足当前节点为叶子节点（左右孩子均为空）才返回 true；否则继续向左右子树递归匹配 u + 1。
// 【图示推演】
// root = [0, 1, 0, 0, 1, ...], arr = [0, 1, 0, 1]
// dfs(0, u=0): 值匹配 -> 查左 dfs(1, u=1)
// dfs(1, u=1): 值匹配 -> 查左 dfs(0, u=2)
// dfs(0, u=2): 值匹配 -> 查右 dfs(1, u=3)
// dfs(1, u=3): 值匹配且 u==3 为末位，且为叶子节点 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，最坏情况下遍历二叉树所有节点（且受限于 arr 长度）。
// 空间复杂度：O(h)，h 为二叉树高度（递归调用栈深度，最坏 O(n)）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func isValidSequence(root *TreeNode, arr []int) bool {
	var dfs func(root *TreeNode, u int) bool
	dfs = func(root *TreeNode, u int) bool {
		// 空节点或值不匹配时当前分支失败
		if root == nil || root.Val != arr[u] {
			return false
		}
		// 匹配到数组末位时，校验当前节点是否为叶子节点
		if u == len(arr)-1 {
			return root.Left == nil && root.Right == nil
		}
		// 递归检查左子树或右子树是否能继续匹配
		return dfs(root.Left, u+1) || dfs(root.Right, u+1)
	}
	return dfs(root, 0)
}