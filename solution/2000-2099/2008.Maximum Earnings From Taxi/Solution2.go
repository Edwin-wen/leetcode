// ============================================================================
// 2008. 出租车的最大盈利 - 方法二：按终点排序动态规划 + 二分查找
//
// 【算法思路】
// 将订单按终点 end 升序排序，定义 f[i] 表示前 i 个订单（1-indexed）能获得的最大盈利，初始 f[0] = 0。
// 对于第 i 个订单（rides[i-1]）：不接单收益为 f[i - 1]；接单则二分查找满足 end < start_i + 1（即 end <= start_i）的最大前缀长度 j，收益为 f[j] + end_i - start_i + tip_i。
// 状态转移：f[i] = max(f[i - 1], f[j] + end_i - start_i + tip_i)，最终答案为 f[m]。
//
// 【图示推演】
// 以 rides = [[1,5,1], [2,5,4]]（按终点排序）为例：
//   i=1([1,5,1]): 二分得 j=0, f[1] = max(f[0], f[0]+5) = 5
//   i=2([2,5,4]): 二分得 j=0, f[2] = max(f[1], f[0]+7) = 7
//   最终返回 f[2] = 7
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为 rides 的长度。
// 空间复杂度：O(m)。
// ============================================================================

func maxTaxiEarnings(n int, rides [][]int) int64 {
	// 按终点升序排序
	sort.Slice(rides, func(i, j int) bool { return rides[i][1] < rides[j][1] })
	m := len(rides)
	f := make([]int64, m+1)
	for i := 1; i <= m; i++ {
		r := rides[i-1]
		st, ed, tip := r[0], r[1], r[2]
		// 二分找到终点 <= st 的订单数量 j，转移更新 f[i]
		j := sort.Search(m, func(j int) bool { return rides[j][1] >= st+1 })
		f[i] = max(f[i-1], f[j]+int64(ed-st+tip))
	}
	return f[m]
}