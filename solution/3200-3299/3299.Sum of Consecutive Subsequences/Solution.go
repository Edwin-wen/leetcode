// ============================================================================
// 3299. 连续子序列的和 - 方法一：枚举贡献
// 【算法思路】
// 将所有连续子序列拆分为「长度 >= 2 的连续递增子序列」「长度 >= 2 的连续递减子序列」和「长度为 1 的单元素子序列」三部分分别统计贡献。
// 在 calc(nums) 中，用哈希表从左到右统计以 nums[i]-1 结尾的递增子序列数 left[i]，再从右到左统计以 nums[i]+1 开头的递增子序列数 right[i]，则 nums[i] 在长度 >= 2 的递增子序列中出现 (left[i] + right[i] + left[i] * right[i]) 次；反转数组再调一次 calc 即得递减部分，最后加上全数组元素和。
// 【图示推演】
// nums = [1, 4, 2, 3]
// 递增 calc: left=[0, 0, 1, 2], right=[2, 0, 1, 0]
//   贡献: 1*(0+2+0) + 4*0 + 2*(1+1+1) + 3*(2+0+0) = 2 + 0 + 6 + 6 = 14
// 反转 [3, 2, 4, 1] 递减 calc -> 仅 [4, 3] 贡献 4+3 = 7; 单元素和 1+4+2+3 = 10
// 总和 = 14 + 7 + 10 = 31
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度，正反各扫描常数次。
// 空间复杂度：O(n)，用于存储 left、right 数组和哈希表 cnt。
// ============================================================================

func getSum(nums []int) int {
	const mod = 1e9 + 7

	calc := func(nums []int) int64 {
		n := len(nums)
		left := make([]int64, n)
		right := make([]int64, n)
		cnt := make(map[int]int64)

		for i := 1; i < n; i++ {
			// 更新以 nums[i-1] 结尾的连续递增子序列数并记录 left[i]
			cnt[nums[i-1]] = (cnt[nums[i-1]] + 1 + cnt[nums[i-1]-1]) % mod
			left[i] = cnt[nums[i]-1]
		}

		cnt = make(map[int]int64)

		for i := n - 2; i >= 0; i-- {
			// 更新以 nums[i+1] 开头的连续递增子序列数并记录 right[i]
			cnt[nums[i+1]] = (cnt[nums[i+1]] + 1 + cnt[nums[i+1]+1]) % mod
			right[i] = cnt[nums[i]+1]
		}

		var ans int64
		for i, x := range nums {
			// 按贡献法累加 (left[i] + right[i] + left[i]*right[i]) * x
			ans = (ans + (left[i]+right[i]+(left[i]*right[i]%mod))*int64(x)%mod) % mod
		}
		return ans
	}

	x := calc(nums)
	// 原地反转数组以复用 calc 计算递减子序列贡献
	for i, j := 0, len(nums)-1; i < j; i, j = i+1, j-1 {
		nums[i], nums[j] = nums[j], nums[i]
	}
	y := calc(nums)
	s := int64(0)
	for _, num := range nums {
		s += int64(num)
	}
	return int((x + y + s) % mod)
}
