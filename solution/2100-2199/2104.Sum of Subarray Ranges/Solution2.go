// ============================================================================
// 2104. 子数组范围和 - 方法二：单调栈（贡献法）
//
// 【算法思路】
// 1. 所有子数组的范围和 = 所有子数组的最大值之和 - 所有子数组的最小值之和。将数组所有元素取相反数后，原数组最小值之和的相反数即为取反数组的最大值之和，因此只需实现一次求「所有子数组最大值之和」的函数 f(nums)，答案为 f(nums) + f(-nums)。
// 2. 在 f(nums) 中，用单调递减栈求每个元素 nums[i] 左侧第一个严格大于它的位置 left[i]（为防重复计数，一侧严格大于、另一侧大于等于），以及右侧第一个大于等于它的位置 right[i]。
// 3. nums[i] 作为最大值的子数组共有 (i - left[i]) * (right[i] - i) 个，累加其贡献即可。
//
// 【图示推演】
// nums = [1, 2, 3]:
//   最大值贡献 f([1,2,3]):
//     1: (0-(-1))*(1-0)*1 = 1;  2: (1-(-1))*(2-1)*2 = 4;  3: (2-(-1))*(3-2)*3 = 9 -> mx = 14
//   最小值贡献 f([-1,-2,-3]):
//     -1: 3*(-1) = -3; -2: 2*(-2) = -4; -3: 1*(-3) = -3 -> mi = -10
//   答案 = mx + mi = 14 + (-10) = 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素入栈、出栈各一次。
// 空间复杂度：O(n)，用于存储单调栈与左右边界数组。
// ============================================================================

func subArrayRanges(nums []int) int64 {
	f := func(nums []int) int64 {
		stk := []int{}
		n := len(nums)
		left := make([]int, n)
		right := make([]int, n)
		for i := range left {
			left[i] = -1
			right[i] = n
		}
		for i, v := range nums {
			// 单调栈定位左侧第一个严格大于当前元素的位置
			for len(stk) > 0 && nums[stk[len(stk)-1]] <= v {
				stk = stk[:len(stk)-1]
			}
			if len(stk) > 0 {
				left[i] = stk[len(stk)-1]
			}
			stk = append(stk, i)
		}
		stk = []int{}
		for i := n - 1; i >= 0; i-- {
			// 单调栈定位右侧第一个大于等于当前元素的位置
			for len(stk) > 0 && nums[stk[len(stk)-1]] < nums[i] {
				stk = stk[:len(stk)-1]
			}
			if len(stk) > 0 {
				right[i] = stk[len(stk)-1]
			}
			stk = append(stk, i)
		}
		ans := 0
		for i, v := range nums {
			// 累加当前元素作为子数组最大值的总贡献
			ans += (i - left[i]) * (right[i] - i) * v
		}
		return int64(ans)
	}
	mx := f(nums)
	for i := range nums {
		// 将数组取反复用 f，计算最小值之和的相反数
		nums[i] *= -1
	}
	mi := f(nums)
	return mx + mi
}