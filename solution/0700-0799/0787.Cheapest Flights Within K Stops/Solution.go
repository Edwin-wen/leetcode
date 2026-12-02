// ============================================================================
// 787. K 站中转内最便宜的航班 - 方法一：Bellman-Ford 算法
// 【算法思路】
// 最多经过 k 站中转等价于路径最多包含 k+1 条边，适合使用限制松弛轮次的 Bellman-Ford 算法。
// 每轮松弛前先将当前的 dist 数组拷贝到 backup，再遍历所有航班 (f, t, p)，用 backup[f] + p 更新 dist[t]，防止同一轮内连续松弛导致串联走多条边。
// 经过 k+1 轮松弛后，若 dist[dst] 仍为无穷大则不可达返回 -1，否则返回 dist[dst]。
// 【图示推演】
// 以 n=3, flights=[[0,1,100],[1,2,100],[0,2,500]], src=0, dst=2, k=1 为例：
//   初始: dist = [0, INF, INF]
//   第 1 轮(最多 1 条边): backup=[0,INF,INF] -> dist=[0, 100, 500]
//   第 2 轮(最多 2 条边): backup=[0,100,500] -> dist=[0, 100, min(500, 100+100)=200]
//   最终 dist[2] = 200。
// 【复杂度分析】
// 时间复杂度：O((n + m) * k)，其中 m 为航班数，共进行 k+1 轮，每轮拷贝 O(n) 并松弛 m 条边。
// 空间复杂度：O(n)，用于存储距离数组 dist 与备份数组 backup。
// ============================================================================

func findCheapestPrice(n int, flights [][]int, src int, dst int, k int) int {
	const inf = 0x3f3f3f3f
	dist := make([]int, n)
	backup := make([]int, n)
	for i := range dist {
		dist[i] = inf
	}
	dist[src] = 0
	// 执行 k+1 轮松弛，限制路径最多包含 k+1 条边
	for i := 0; i < k+1; i++ {
		// 拷贝当前距离到 backup，保证每轮仅向外扩展一条边
		copy(backup, dist)
		for _, e := range flights {
			f, t, p := e[0], e[1], e[2]
			// 用上一轮状态 backup[f] 加票价 p 更新 dist[t]
			dist[t] = min(dist[t], backup[f]+p)
		}
	}
	if dist[dst] == inf {
		return -1
	}
	return dist[dst]
}