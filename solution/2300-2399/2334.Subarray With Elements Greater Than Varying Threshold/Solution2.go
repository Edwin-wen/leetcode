// ============================================================================
// 2334. 元素值大于变化阈值的子数组 - 方法二：单调栈
// 【算法思路】
// 使用单调递增栈分别预处理每个位置 i 左侧第一个严格小于 nums[i] 的下标 left[i]（默认 -1）和右侧第一个严格小于 nums[i] 的下标 right[i]（默认 n）。
// 则以 nums[i] 为最小值的最长连续子数组长度为 k = right[i] - left[i] - 1。
// 遍历每个位置 i，若 nums[i] > threshold / k，则直接返回 k；若均不满足则返回 -1。
// 【图示推演】
// nums = [1, 3, 4, 3, 1], threshold = 6
// left  = [-1, 0, 1, 0, -1]
// right = [ 5, 4, 3, 4,  5]
// i=1(v=3): k = 4 - 0 - 1 = 3, 3 > 6 / 3 = 2 => 返回 3
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素入栈出栈各一次。
// 空间复杂度：O(n)，left、right 数组与单调栈各占 O(n) 空间。
// ============================================================================

func validSubarraySize(nums []int, threshold int) int {
	n := len(nums)
	left := make([]int, n)
	right := make([]int, n)
	for i := range left {
		left[i] = -1
		right[i] = n
	}
	var stk []int
	for i, v := range nums {
		// 维护单调递增栈确定左侧第一个更小元素位置
		for len(stk) > 0 && nums[stk[len(stk)-1]] >= v {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			left[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	stk = []int{}
	for i := n - 1; i >= 0; i-- {
		v := nums[i]
		// 倒序单调栈确定右侧第一个更小元素位置
		for len(stk) > 0 && nums[stk[len(stk)-1]] >= v {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			right[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	for i, v := range nums {
		k := right[i] - left[i] - 1
		// 检验以 v 为最小值的最长区间长度 k 是否满足条件
		if v > threshold/k {
			return k
		}
	}
	return -1
}