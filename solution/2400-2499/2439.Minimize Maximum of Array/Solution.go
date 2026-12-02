// ============================================================================
// 2439. 最小化数组中的最大值 - 方法一：二分查找
//
// 【算法思路】
// 每次操作只能将 nums[i] 减 1 并加到左侧相邻的 nums[i-1]，即数值只能从右向左流动。答案具有单调性：若最大值上限 mx 可行，则所有大于 mx 的上限也必然可行，因此可以对上限 mx 进行二分查找。
// 判定函数 check(mx) 从右向左遍历：维护需要向左传递的超额值 d（初始为 0）。对位置 i，若 nums[i] + d 超过 mx，则超出部分 d = max(0, d + nums[i] - mx) 必须继续左传；最终检查 nums[0] + d <= mx 即可。
//
// 【图示推演】
// 示例：nums = [3, 7, 1, 6], 二分检验 mx = 5
// i=3 (val=6): d = max(0, 0+6-5) = 1  (左传 1)
// i=2 (val=1): d = max(0, 1+1-5) = 0  (吸收完)
// i=1 (val=7): d = max(0, 0+7-5) = 2  (左传 2)
// i=0 (val=3): 3 + 2 = 5 <= 5 -> check(5) 为真，最小最大值为 5
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，其中 n 为数组长度，M = max(nums) 为二分上界。
// - 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================

func minimizeArrayValue(nums []int) int {
	check := func(mx int) bool {
		d := 0
		for i := len(nums) - 1; i > 0; i-- {
			// 从右向左计算必须传递给左侧的超额量 d
			d = max(0, nums[i]+d-mx)
		}
		// 判断 nums[0] 加上左传总量后是否满足上限 mx
		return nums[0]+d <= mx
	}

	left, right := 0, slices.Max(nums)
	for left < right {
		mid := (left + right) >> 1
		// 二分查找满足 check(mid) 的最小上限
		if check(mid) {
			right = mid
		} else {
			left = mid + 1
		}
	}
	return left
}