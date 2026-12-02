// ============================================================================
// 2355. 你能拿走的最大图书数量 - 方法一：单调栈 + 动态规划
//
// 【算法思路】
// 设 dp[i] 为以书架 i 为右端点能拿走的最大图书数。若从 i 向左每步减 1 取书，在左侧某位置 j 处受限，则满足 books[j] < books[i] - (i - j)，等价于 books[j] - j < books[i] - i。
// 构造 nums[i] = books[i] - i，用单调递增栈求出每个位置左侧第一个严格小于 nums[i] 的下标 left[i] = j。区间 (j, i] 内取书构成公差为 1、末项为 books[i]、项数 cnt = min(books[i], i - j) 的等差数列，其和为 s，转移方程为 dp[i] = s + (j == -1 ? 0 : dp[j])。
//
// 【图示推演】
// 示例：books = [8, 5, 2, 7, 9]
//   nums = books[i]-i = [8, 4, 0, 4, 5]
//   left = [-1, -1, -1, 2, 3]
//   i=2: j=-1, cnt=min(2,3)=2 -> [1,2] 和=3, dp[2]=3
//   i=3: j=2,  cnt=min(7,1)=1 -> [7] 和=7, dp[3]=7+dp[2]=10
//   i=4: j=3,  cnt=min(9,1)=1 -> [9] 和=9, dp[4]=9+dp[3]=19 -> 返回 19
//
// 【复杂度分析】
// 时间复杂度：O(n)，单调栈与动态规划各线性扫描一次。
// 空间复杂度：O(n)，用于存储 nums、left、栈和 dp 数组。
// ============================================================================

func maximumBooks(books []int) int64 {
	n := len(books)
	nums := make([]int, n)
	left := make([]int, n)
	for i, v := range books {
		// 计算 nums[i] = books[i] - i，便于识别向左递减的受限位置
		nums[i] = v - i
		left[i] = -1
	}
	stk := []int{}
	for i, v := range nums {
		// 维护单调递增栈，弹出不小于当前值的下标以定位左侧最近断点
		for len(stk) > 0 && nums[stk[len(stk)-1]] >= v {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			left[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	dp := make([]int, n)
	dp[0] = books[0]
	ans := 0
	for i, v := range books {
		j := left[i]
		cnt := min(v, i-j)
		u := v - cnt + 1
		// 等差数列求和计算 (j, i] 段取书量，再叠加 dp[j]
		s := (u + v) * cnt / 2
		dp[i] = s
		if j != -1 {
			dp[i] += dp[j]
		}
		ans = max(ans, dp[i])
	}
	return int64(ans)
}