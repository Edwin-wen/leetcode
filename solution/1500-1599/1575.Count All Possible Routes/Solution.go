// ============================================================================
// 1575. 统计所有可行路径 - 方法一：记忆化搜索
//
// 【算法思路】
// 1. 定义 dfs(i, k) 表示当前位于城市 i、剩余油量为 k 时到达目的地 finish 的路径总数。
// 2. 剪枝：若 k < |locations[i] - locations[finish]|，剩余油量不足以直达终点，直接返回 0；若当前已在 finish，则先计入 1 条「原地结束」的路径。
// 3. 枚举所有其他城市 j != i，累加 dfs(j, k - |locations[i] - locations[j]|) 并对 10^9 + 7 取模，借助记忆化数组 f[i][k] 避免重复计算。
//
// 【图示推演】
// locations = [2, 3, 6, 8, 4], start = 1(3), finish = 3(8), fuel = 5
// dfs(1, 5): -> j=3(耗5): dfs(3,0)=1
//            -> j=2(耗3): dfs(2,2) -> j=3(耗2): dfs(3,0)=1
//            -> j=4(耗1): dfs(4,4) -> j=3(耗4): 1; j=2(耗2)->j=3(耗2): 1
// 汇总: 1 + 1 + 2 = 4 条路径
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * fuel)，状态数 O(n * fuel)，每个状态枚举 O(n) 个下一城市。
// - 空间复杂度：O(n * fuel)，用于记忆化缓存表与递归栈。
// ============================================================================

func countRoutes(locations []int, start int, finish int, fuel int) int {
	n := len(locations)
	f := make([][]int, n)
	for i := range f {
		f[i] = make([]int, fuel+1)
		for j := range f[i] {
			f[i][j] = -1
		}
	}
	const mod = 1e9 + 7
	var dfs func(int, int) int
	dfs = func(i, k int) (ans int) {
		// 剪枝：剩余油量不足以从当前城市直达终点
		if k < abs(locations[i]-locations[finish]) {
			return 0
		}
		if f[i][k] != -1 {
			return f[i][k]
		}
		// 若已在终点，先计入 1 条立即结束的路径
		if i == finish {
			ans = 1
		}
		for j, x := range locations {
			if j != i {
				// 枚举下一城市 j 并累加剩余油量对应的路径数
				ans = (ans + dfs(j, k-abs(locations[i]-x))) % mod
			}
		}
		f[i][k] = ans
		return
	}
	return dfs(start, fuel)
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}