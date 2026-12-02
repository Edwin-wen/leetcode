// ============================================================================
// 2583. 二叉树中的第 K 大层和 - 方法一：BFS + 排序
//
// 【算法思路】
// 使用广度优先搜索（层序遍历）按层遍历二叉树，每层累加该层所有节点值（使用 64 位整数防溢出）
// 并存入数组 arr。遍历结束后，若总层数小于 k 则返回 -1；
// 否则将 arr 降序排序（或取前 k 大），返回第 k 大的层和 arr[k - 1]。
//
// 【图示推演】
// 以 root = [5, 8, 9, 2, 1, 3, 7, 4, 6], k = 2 为例：
//   第 1 层：5
//   第 2 层：8 + 9 = 17
//   第 3 层：2 + 1 + 3 + 7 = 13
//   第 4 层：4 + 6 = 10
//   层和降序排列：[17, 13, 10, 5] -> 第 2 大为 13。
//
// 【复杂度分析】
// 时间复杂度：O(n + h log h)，其中 n 为节点数，h 为树高（最坏 O(n log n)）。
// 空间复杂度：O(n)，BFS 队列与层和数组最坏占用 O(n) 空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func kthLargestLevelSum(root *TreeNode, k int) int64 {
	arr := []int{}
	q := []*TreeNode{root}
	for len(q) > 0 {
		t := 0
		// BFS 按层弹出节点并累加当前层和 t
		for n := len(q); n > 0; n-- {
			root = q[0]
			q = q[1:]
			t += root.Val
			if root.Left != nil {
				q = append(q, root.Left)
			}
			if root.Right != nil {
				q = append(q, root.Right)
			}
		}
		arr = append(arr, t)
	}
	// 若层数不少于 k，升序排序后返回倒数第 k 个
	if n := len(arr); n >= k {
		sort.Ints(arr)
		return int64(arr[n-k])
	}
	// 层数不足 k 返回 -1
	return -1
}