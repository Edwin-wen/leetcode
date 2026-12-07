// ============================================================================
// 2608. 图中的最短环 - 方法二：枚举点 + BFS
// 【算法思路】
// 构建无向图邻接表 g 后，枚举每个顶点作为源点执行 BFS，队列中同时记录当前节点 u 及其父节点 fa。
// BFS 扩展邻居 v 时，若 v 未访问过则更新 dist[v] = dist[u] + 1 并入队；
// 若 v 已访问过且 v != fa，说明从源点出发存在两条不同路径到达 (u, v)，闭合出一个环，长度为 dist[u] + dist[v] + 1，更新全局最小值。
// 【图示推演】
// 从源点 0 出发 BFS (环 0-1-2-0)：
//   出队 (0, fa=-1): 扩展 1(dist=1, fa=0), 2(dist=1, fa=0)
//   出队 (1, fa=0): 邻居 2 已访问且 2 != 0 -> 环长 = dist[1] + dist[2] + 1 = 3
//   枚举所有源点取最小环长，若仍为无穷大则返回 -1
// 【复杂度分析】
// 时间复杂度：O(n * (n + m))，其中 n 为顶点数，m 为边数。
// 空间复杂度：O(n + m)。
// ============================================================================

func findShortestCycle(n int, edges [][]int) int {
	g := make([][]int, n)
	for _, e := range edges {
		u, v := e[0], e[1]
		g[u] = append(g[u], v)
		g[v] = append(g[v], u)
	}
	const inf = 1 << 30
	bfs := func(u int) int {
		dist := make([]int, n)
		for i := range dist {
			dist[i] = -1
		}
		dist[u] = 0
		// 队列保存节点及其父节点，避免把无向边原路返回误判为环
		q := [][2]int{{u, -1}}
		ans := inf
		for len(q) > 0 {
			p := q[0]
			u = p[0]
			fa := p[1]
			q = q[1:]
			for _, v := range g[u] {
				if dist[v] < 0 {
					dist[v] = dist[u] + 1
					q = append(q, [2]int{v, u})
				// 访问到非父节点的已访问邻居时闭合出环，更新最小环长
				} else if v != fa {
					ans = min(ans, dist[u]+dist[v]+1)
				}
			}
		}
		return ans
	}
	ans := inf
	// 枚举所有顶点作为 BFS 起点
	for i := 0; i < n; i++ {
		ans = min(ans, bfs(i))
	}
	if ans < inf {
		return ans
	}
	return -1
}