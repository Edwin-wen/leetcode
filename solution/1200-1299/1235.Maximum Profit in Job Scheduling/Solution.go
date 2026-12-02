// ============================================================================
// 1235. 规划兼职工作 - 方法一：记忆化搜索 + 二分查找
//
// 【算法思路】
// 将所有兼职工作打包为 (startTime, endTime, profit) 并按开始时间升序排序。
// 定义 dfs(i) 表示从第 i 份工作开始考虑能获得的最大报酬：对于第 i 份工作，不选则收益为 dfs(i + 1)；选则通过二分查找找到第一份满足 startTime[j] >= endTime[i] 的工作 j，收益为 profit[i] + dfs(j)。
// 取两者最大值并记忆化存储 f[i]，避免重复子问题计算，最终答案为 dfs(0)。
//
// 【图示推演】
// 按开始时间排序: jobs = [(1,3,50), (2,4,10), (3,5,40), (3,6,70)]
// dfs(3): 选 70 -> 70; dfs(2): max(dfs(3)=70, 40+0) = 70
// dfs(1): 结束后无相容工作, max(dfs(2)=70, 10+0) = 70
// dfs(0): end=3 二分到 j=2, max(dfs(1)=70, 50+dfs(2)=120) = 120
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储排序后的工作数组、记忆化数组与递归栈。
// ============================================================================

func jobScheduling(startTime []int, endTime []int, profit []int) int {
	n := len(profit)
	type tuple struct{ s, e, p int }
	jobs := make([]tuple, n)
	for i, p := range profit {
		jobs[i] = tuple{startTime[i], endTime[i], p}
	}
	// 按开始时间对所有兼职工作升序排序
	sort.Slice(jobs, func(i, j int) bool { return jobs[i].s < jobs[j].s })
	f := make([]int, n)
	var dfs func(int) int
	dfs = func(i int) int {
		if i >= n {
			return 0
		}
		if f[i] != 0 {
			return f[i]
		}
		// 二分查找首个开始时间 >= 当前结束时间的工作下标 j
		j := sort.Search(n, func(j int) bool { return jobs[j].s >= jobs[i].e })
		// 比较不做与做当前工作两种决策的最大收益
		ans := max(dfs(i+1), jobs[i].p+dfs(j))
		f[i] = ans
		return ans
	}
	return dfs(0)
}
