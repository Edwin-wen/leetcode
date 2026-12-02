// ============================================================================
// 1856. 子数组最小乘积的最大值 - 方法一：单调栈 + 前缀和
//
// 【算法思路】
// 1. 数组元素均为正整数，因此以 nums[i] 作为最小值的子数组越长，其和越大、最小乘积越大。
// 2. 使用单调递增栈分别求出每个位置 i 左侧第一个严格小于 nums[i] 的下标 left[i]，以及右侧第一个小于等于 nums[i] 的下标 right[i]，则最大有效区间为 (left[i], right[i])。
// 3. 预处理前缀和数组 s，O(1) 计算每个区间的和 s[right[i]] - s[left[i] + 1]，枚举每个位置取 nums[i] * 区间和的最大值，最后对 10^9 + 7 取模。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 2] 为例（前缀和 s = [0, 1, 3, 6, 8]）：
//   单调栈求边界：left = [-1, 0, 1, 0], right = [4, 3, 3, 4]
//   i=0(1): 1 * (s[4]-s[0]) = 1 * 8 = 8
//   i=1(2): 2 * (s[3]-s[1]) = 2 * 5 = 10
//   i=2(3): 3 * (s[3]-s[2]) = 3 * 3 = 9
//   i=3(2): 2 * (s[4]-s[1]) = 2 * 7 = 14 -> 最大值 14
//
// 【复杂度分析】
// - 时间复杂度：O(n)，两次单调栈遍历、前缀和与枚举答案均为线性。
// - 空间复杂度：O(n)，存储 left、right、前缀和数组与单调栈。
// ============================================================================

func maxSumMinProduct(nums []int) int {
	n := len(nums)
	left := make([]int, n)
	right := make([]int, n)
	for i := range left {
		left[i] = -1
		right[i] = n
	}
	stk := []int{}
	for i, x := range nums {
		// 单调递增栈求左侧首个严格更小元素下标
		for len(stk) > 0 && nums[stk[len(stk)-1]] >= x {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			left[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	stk = []int{}
	for i := n - 1; i >= 0; i-- {
		// 单调栈求右侧首个小于等于当前元素的下标
		for len(stk) > 0 && nums[stk[len(stk)-1]] > nums[i] {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			right[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	s := make([]int, n+1)
	for i, x := range nums {
		// 计算前缀和数组
		s[i+1] = s[i] + x
	}
	ans := 0
	for i, x := range nums {
		// 计算以 nums[i] 为最小值的最大区间最小乘积
		if t := x * (s[right[i]] - s[left[i]+1]); ans < t {
			ans = t
		}
	}
	const mod = 1e9 + 7
	return ans % mod
}