// ============================================================================
// 1793. 好子数组的最大分数 - 方法一：单调栈
//
// 【算法思路】
// 枚举每个元素 nums[i] 作为子数组的最小值，利用单调递增栈分别求出其左侧第一个更小元素位置 left[i] 与右侧第一个更小（或小于等于）元素位置 right[i]。
// 则 nums[i] 作为最小值能向左右延伸的最大开区间为 (left[i], right[i])，对应长度为 right[i] - left[i] - 1。
// 若该区间包含下标 k（即 left[i] + 1 <= k <= right[i] - 1），则用 nums[i] * (right[i] - left[i] - 1) 更新最大分数。
//
// 【图示推演】
// 以 nums = [1, 4, 3, 7, 4, 5], k = 3 为例：
//   单调栈求得 i=2 (值 3)：left[2]=0, right[2]=6 -> 控制区间 [1, 5]
//   检查 1 <= k=3 <= 5 合法 -> 分数 = 3 * (6 - 0 - 1) = 15
//   i=3 (值 7)：控制区间 [3, 3] -> 分数 7 * 1 = 7；最终最大分数为 15
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈出栈各一次。
// 空间复杂度：O(n)，用于存储 left、right 数组及单调栈。
// ============================================================================

func maximumScore(nums []int, k int) (ans int) {
	n := len(nums)
	left := make([]int, n)
	right := make([]int, n)
	for i := range left {
		left[i] = -1
		right[i] = n
	}
	stk := []int{}
	for i, v := range nums {
		// 单调栈求左侧首个严格更小元素下标 left[i]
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
		// 反向单调栈求右侧首个更小元素下标 right[i]
		for len(stk) > 0 && nums[stk[len(stk)-1]] > v {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			right[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	for i, v := range nums {
		// 判断极大区间 [left[i]+1, right[i]-1] 是否包含 k 并更新最大分数
		if left[i]+1 <= k && k <= right[i]-1 {
			ans = max(ans, v*(right[i]-left[i]-1))
		}
	}
	return
}