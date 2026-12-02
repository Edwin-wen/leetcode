// ============================================================================
// 501. 二叉搜索树中的众数 - 方法一：递归中序遍历
//
// 【算法思路】
// 利用 BST 中序遍历结果为非降序序列的性质，所有相等的节点值在中序访问时必定连续出现。
// 递归中序过程中维护前驱值 prev、当前值连续出现次数 cnt 与历史最大频次 mx：若 cnt > mx 则清空并重建答案列表；若 cnt == mx 则将当前值追加进答案。
//
// 【图示推演】
// 以 BST [1, null, 2, 2] 为例，中序访问序列：1 -> 2 -> 2
// 访问 1：cnt=1 > mx(0) -> mx=1, ans=[1], prev=1
// 访问 2：2!=1 -> cnt=1 == mx(1) -> ans=[1,2], prev=2
// 访问 2：2==2 -> cnt=2 > mx(1) -> mx=2, ans=[2] -> 最终返回 [2]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（递归调用栈深度，最坏退化为链时 O(n)）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findMode(root *TreeNode) []int {
	mx, cnt := 0, 0
	var prev *TreeNode
	var ans []int
	var dfs func(root *TreeNode)
	dfs = func(root *TreeNode) {
		if root == nil {
			return
		}
		dfs(root.Left)
		// 比较当前节点与前驱值，更新当前连续频次 cnt
		if prev != nil && prev.Val == root.Val {
			cnt++
		} else {
			cnt = 1
		}
		// 若超过历史最高频次 mx，重置答案切片
		if cnt > mx {
			ans = []int{root.Val}
			mx = cnt
		// 若等于 mx，追加为共同众数
		} else if cnt == mx {
			ans = append(ans, root.Val)
		}
		prev = root
		dfs(root.Right)
	}
	dfs(root)
	return ans
}
