// ============================================================================
// 3831. 二叉搜索树某一层的中位数 - 方法一：DFS
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历天然按节点值非降序排列，因此同一层节点在中序遍历中出现的先后顺序即为该层的有序序列，无需额外排序。
// 通过中序 DFS（左 -> 根 -> 右）并传递当前深度 i，当 i == level 时将节点值加入列表 nums。遍历结束后，若 nums 为空返回 -1，否则返回 nums[len(nums) / 2]（偶数个元素时恰好取较大的上中位数）。
//
// 【图示推演】
// 以 root = [6, 3, 8], level = 1 为例：
//       6 (层0)
//      ╱ ╲
//     3   8 (层1)
//   中序遍历: 访问 3(层1,入表) -> 访问 6(层0) -> 访问 8(层1,入表)
//   nums = [3, 8]，返回 nums[2 / 2] = nums[1] = 8。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点访问一次。
// - 空间复杂度：O(n)，递归调用栈与结果列表最多占用 O(n) 空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func levelMedian(root *TreeNode, level int) int {
	nums := make([]int, 0)

	var dfs func(*TreeNode, int)
	dfs = func(node *TreeNode, i int) {
		if node == nil {
			return
		}
		// 中序遍历保证同层节点按值非降序被访问
		dfs(node.Left, i+1)
		// 仅收集深度等于目标层 level 的节点值
		if i == level {
			nums = append(nums, node.Val)
		}
		dfs(node.Right, i+1)
	}

	dfs(root, 0)
	if len(nums) == 0 {
		return -1
	}
	// 偶数个元素时 len/2 恰好对应较大的上中位数
	return nums[len(nums)/2]
}
