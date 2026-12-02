// ============================================================================
// 113. 路径总和 II - 方法一：DFS + 回溯
//
// 【算法思路】
// 需要找出所有从根节点到叶子节点且总和等于 targetSum 的完整路径，采用深度优先搜索配合回溯：
// 1. 维护当前路径缓冲区 t 和当前剩余目标和 s（或累加和）；
// 2. 访问非空节点时，将节点值加入路径 t 并更新和；
// 3. 若当前节点为叶子节点且剩余目标和恰为 0（或累加和等于 targetSum），将路径 t 的一份深拷贝加入答案 ans；
// 4. 递归探索左右子树后，在返回前从路径末尾弹出当前节点（回溯恢复现场），供兄弟分支复用同一缓冲区。
//
// 【图示推演】
// 以 root = [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1], targetSum = 22 为例：
// 向下推进：t=[5, 4, 11, 7] (和27!=22) -> 回溯弹出 7
//           t=[5, 4, 11, 2] (叶子且和=22) -> 拷贝 [5, 4, 11, 2] 入 ans -> 逐级弹出回溯
// 另一分支：t=[5, 8, 4, 5]  (叶子且和=22) -> 拷贝 [5, 8, 4, 5] 入 ans
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，最坏情况下满足条件的叶子路径可达 O(n) 条，每条路径拷贝耗费 O(n)；空间复杂度：O(n)，路径数组与递归栈深度均不超过 n。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func pathSum(root *TreeNode, targetSum int) (ans [][]int) {
	t := []int{}
	var dfs func(*TreeNode, int)
	dfs = func(root *TreeNode, s int) {
		if root == nil {
			return
		}
		// 更新剩余和并将当前节点值压入路径切片 t
		s -= root.Val
		t = append(t, root.Val)
		// 抵达叶子节点且满足路径和条件时，必须克隆 t 再存入 ans 避免后续修改覆盖
		if root.Left == nil && root.Right == nil && s == 0 {
			ans = append(ans, slices.Clone(t))
		}
		dfs(root.Left, s)
		dfs(root.Right, s)
		// 回溯弹出末尾元素，供其他分支复用切片
		t = t[:len(t)-1]
	}
	dfs(root, targetSum)
	return
}