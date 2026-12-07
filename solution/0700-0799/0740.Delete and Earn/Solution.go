// ============================================================================
// 740. 删除并获得点数 - 方法一：值域转换 + 打家劫舍 DP
//
// 【题目描述】
// 给你一个整数数组 nums ，你可以对它进行一些操作。
//
// 每次操作中，选择任意一个 nums[i] ，删除它并获得 nums[i] 的点数。之后，你必须删除 所有 等于 nums[i] - 1 和 nums[i] + 1 的元素。
//
// 开始你拥有 0 个点数。返回你能通过这些操作获得的最大点数。
//
// 示例 1：
//
// 输入：nums = [3,4,2]
// 输出：6
// 解释：
// 你可以执行下列步骤：
// - 删除 4 获得 4 个点数，因此 3 也被删除。nums = [2]。
// - 之后，删除 2 获得 2 个点数。nums = []。
// 总共获得 6 个点数。
//
// 示例 2：
//
// 输入：nums = [2,2,3,3,3,4]
// 输出：9
// 解释：
// 你可以执行下列步骤：
// - 删除 3 获得 3 个点数。所有的 2 和 4 也被删除。nums = [3,3]。
// - 之后，再次删除 3 获得 3 个点数。nums = [3]。
// - 再次删除 3 获得 3 个点数。nums = []。
// 总共获得 9 个点数。
//
// 提示：
//
// - 1 <= nums.length <= 2 * 10^4
//
// - 1 <= nums[i] <= 10^4
//
// 【算法思路】
// 一旦选择删除某个数值 x，所有同为 x 的元素都可以一并安全拿下（互不冲突），但所有 x - 1 和 x + 1 都会被销毁。
// 因此先按数值聚合总得分：vals[x] = x * count(x)，把问题等价转化为在值域数组 vals 上相邻元素不能同时选取的「打家劫舍」。
// 令 dp[i] 表示考虑数值 0..i 能获得的最大点数，转移方程为 dp[i] = max(dp[i - 2] + vals[i], dp[i - 1])，可用滚动变量把 DP 空间压至 O(1)。
//
// 【图示推演】
// nums = [2, 2, 3, 3, 3, 4], 最大值 mx = 4
// 聚合得分 total = [0, 0, 4, 9, 4] (对应数值 0, 1, 2, 3, 4)
// i=2: max(first+4, second) = max(0+4, 0) = 4  (first=0, second=4)
// i=3: max(first+9, second) = max(0+9, 4) = 9  (first=4, second=9)
// i=4: max(first+4, second) = max(4+4, 9) = 9  (first=9, second=9) -> 返回 9
//
// 【复杂度分析】
// 时间复杂度 O(n + M)，空间复杂度 O(M)，其中 n 为数组长度，M = max(nums)。
// ============================================================================

func deleteAndEarn(nums []int) int {

	max := func(x, y int) int {
		if x > y {
			return x
		}
		return y
	}

	mx := math.MinInt32
	for _, num := range nums {
		mx = max(mx, num)
	}
	// 按最大值 mx 开辟值域总分数组 total
	total := make([]int, mx+1)
	for _, num := range nums {
		total[num] += num
	}
	// 初始化滚动状态 first=dp[0]、second=max(dp[0], dp[1])
	first := total[0]
	second := max(total[0], total[1])
	for i := 2; i <= mx; i++ {
		// 在值域 2..mx 上执行打家劫舍转移：取选当前数与不选的较大值
		cur := max(first+total[i], second)
		first = second
		second = cur
	}
	return second
}