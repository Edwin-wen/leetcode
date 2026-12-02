// ============================================================================
// 1671. 得到山形数组的最少删除次数 - 方法一：动态规划
//
// 【算法思路】
// 使删除次数最少等价于保留最长的山形子序列。
// 定义 left[i] 为以 nums[i] 结尾的最长严格上升子序列（LIS）长度，
// right[i] 为以 nums[i] 开头的最长严格下降子序列（LDS）长度。
// 枚举每个满足 left[i] > 1 且 right[i] > 1 的峰顶 i，最长山形长度为 max(left[i] + right[i] - 1)，答案为 n 减去该最大值。
//
// 【图示推演】
// 示例：nums = [2, 1, 1, 5, 6, 2, 3, 1]
//   left  = [1, 1, 1, 2, 3, 2, 3, 1]
//   right = [2, 1, 1, 3, 3, 2, 2, 1]
//   峰顶 i=4(值 6): left[4]=3, right[4]=3 -> 山形长 3+3-1 = 5（[1,5,6,3,1]）
//   最少删除次数 = 8 - 5 = 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，分别计算 left 和 right 的 DP 数组。
// 空间复杂度：O(n)，left 和 right 数组占用空间。
// ============================================================================

func minimumMountainRemovals(nums []int) int {
	n := len(nums)
	left, right := make([]int, n), make([]int, n)
	for i := range left {
		left[i], right[i] = 1, 1
	}
	for i := 1; i < n; i++ {
		for j := 0; j < i; j++ {
			if nums[i] > nums[j] {
				// 计算以 i 结尾的最长严格上升子序列长度 left[i]
				left[i] = max(left[i], left[j]+1)
			}
		}
	}
	for i := n - 2; i >= 0; i-- {
		for j := i + 1; j < n; j++ {
			if nums[i] > nums[j] {
				// 计算以 i 开头的最长严格下降子序列长度 right[i]
				right[i] = max(right[i], right[j]+1)
			}
		}
	}
	ans := 0
	for i := range left {
		// 仅当峰顶左右两侧均非空时，更新最长山形子序列长度
		if left[i] > 1 && right[i] > 1 {
			ans = max(ans, left[i]+right[i]-1)
		}
	}
	return n - ans
}