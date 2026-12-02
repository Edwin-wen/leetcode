// ============================================================================
// 787. K 站中转内最便宜的航班 - 方法二：DFS + 记忆化搜索
// 【算法思路】
// 定义 dfs(u, k) 表示从城市 u 出发、最多还能乘坐 k 趟航班（即最多走 k 条边）到达 dst 的最小花费。
// 边界条件：若 u == dst 返回 0；若剩余边数 k <= 0 返回无穷大。否则枚举 u 的所有出边 (u -> v, p)，取 dfs(v, k-1) + p 的最小值。
// 使用二维记忆化表缓存 (u, k) 的结果避免重复搜索，初始调用 dfs(src, k + 1)。
// 【图示推演】
// 以 src=0, dst=2, k=1（最多 2 条边）为例：
//   dfs(0, 2)
//    ├── 飞向 1(100) + dfs(1, 1) -> 飞向 2(100) + dfs(2, 0)=0 => 总计 200
//    └── 飞向 2(500) + dfs(2, 1)=0 => 总计 500
//   取最小值 200。
// 【复杂度分析】
// 时间复杂度：O(n * k * n)（邻接矩阵）或 O((n + m) * k)（邻接表），共有 O(n * k) 个状态。
// 空间复杂度：O(n^2)（邻接矩阵与记忆化表）或 O(n * k + m)（邻接表）。
// ============================================================================

func findCheapestPrice(n int, flights [][]int, src int, dst int, k int) int {
	n += 10
	memo := make([][]int, n)
	g := make([][]int, n)
	for i := range memo {
		memo[i] = make([]int, n)
		g[i] = make([]int, n)
		for j := range memo[i] {
			memo[i][j] = -1
		}
	}

	for _, e := range flights {
		g[e[0]][e[1]] = e[2]
	}
	inf := int(1e6)
	var dfs func(u, k int) int
	dfs = func(u, k int) int {
		// 命中记忆化缓存则直接返回已计算的最小花费
		if memo[u][k] != -1 {
			return memo[u][k]
		}
		if u == dst {
			// 到达目的地 dst 时无需继续飞行，返回 0
			return 0
		}
		if k <= 0 {
			return inf
		}
		ans := inf
		for v, p := range g[u] {
			if p > 0 {
				// 枚举邻接城市 v，递归求解剩余 k-1 条边的最小花费
				ans = min(ans, dfs(v, k-1)+p)
			}
		}
		memo[u][k] = ans
		return ans
	}
	ans := dfs(src, k+1)
	if ans >= inf {
		return -1
	}
	return ans
}