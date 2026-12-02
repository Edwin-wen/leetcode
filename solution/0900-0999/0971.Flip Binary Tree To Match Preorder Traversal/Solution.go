// ============================================================================
// 971. 翻转二叉树以匹配先序遍历 - 方法一：DFS 贪心匹配
//
// 【算法思路】
// 二叉树节点值互不相同且与 voyage 构成 1..n 的排列，因此先序遍历中每个位置的期望值唯一确定。
// 使用全局下标 i 同步推进先序遍历：访问当前节点 root 时，若 root.val != voyage[i]，则无论如何翻转均无法匹配，标记失败返回 [-1]。
// 否则 i 自增 1；此时若左子树存在且左孩子值不等于下一期望值 voyage[i]，则必须翻转当前节点（记录 root.val），先递归右子树再递归左子树；否则按常规「先左后右」递归。
//
// 【图示推演】
// 以 root = [1, 2, 3], voyage = [1, 3, 2] 为例：
//   1. 访问节点 1：与 voyage[0]=1 匹配，i 增至 1。
//   2. 左孩子 2 != voyage[1]=3，触发翻转：ans.push(1)。
//   3. 先遍历右子树（节点 3 == voyage[1]，i->2），再遍历左子树（节点 2 == voyage[2]，i->3）。
//   匹配成功，返回 [1]。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为树节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func flipMatchVoyage(root *TreeNode, voyage []int) []int {
	i := 0
	ok := true
	ans := []int{}
	var dfs func(*TreeNode)
	dfs = func(root *TreeNode) {
		if root == nil || !ok {
			return
		}
		// 节点值与 voyage[i] 不符，直接标记 ok=false 终止后续搜索
		if root.Val != voyage[i] {
			ok = false
			return
		}
		i++
		// 左子节点为空或正好匹配 voyage[i]，无需翻转，按先左后右递归
		if root.Left == nil || root.Left.Val == voyage[i] {
			dfs(root.Left)
			dfs(root.Right)
		} else {
			// 左子节点存在但不等于 voyage[i]，记录当前节点翻转并先递归右子树
			ans = append(ans, root.Val)
			dfs(root.Right)
			dfs(root.Left)
		}
	}
	dfs(root)
	// 若无法匹配预期先序序列，按题意返回 []int{-1}
	if !ok {
		return []int{-1}
	}
	return ans
}