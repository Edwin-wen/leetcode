// ============================================================================
// 2714. 找到 K 次跨越的最短路径 - 方法一：分层图 Dijkstra 算法
//
// 【算法思路】
// 允许将最多 k 条边的权重免费置为 0，可以将状态扩展为 (节点 u, 已使用跨越次数 t)，记 dist[u][t] 为从起点 s 到达该状态的最短距离。
// 使用最小堆运行 Dijkstra：从 (u, t) 沿边 (u, v, w) 转移时，既可以付费走到 (v, t)（距离 dis + w），也可以在 t + 1 <= k 时免费跨越到 (v, t + 1)（距离 dis）。最终取 min(dist[d][0..k])。
//
// 【图示推演】
// 以 n=4, edges=[[0,1,4],[0,2,2],[2,3,6]], s=1, d=3, k=2 为例：
//   起点: (1, t=0, dis=0)
//   跨越 1->0 (权4免费): (0, t=1, dis=0)
//   付费 0->2 (权2):     (2, t=1, dis=2)
//   跨越 2->3 (权6免费): (3, t=2, dis=2) -> 最短路径 = 2
//
// 【复杂度分析】
// 时间复杂度：O((m * k) log(n * k))，其中 n 为节点数，m 为边数，k 为最大跨越次数。
// 空间复杂度：O(n * k + m)，邻接表与分层距离数组空间。
// ============================================================================

func shortestPathWithHops(n int, edges [][]int, s int, d int, k int) int {
	g := make([][][2]int, n)
	for _, e := range edges {
		u, v, w := e[0], e[1], e[2]
		g[u] = append(g[u], [2]int{v, w})
		g[v] = append(g[v], [2]int{u, w})
	}
	pq := hp{{0, s, 0}}
	// dist[u][t] 表示到达节点 u 且已跨越 t 次的最短路径
	dist := make([][]int, n)
	for i := range dist {
		dist[i] = make([]int, k+1)
		for j := range dist[i] {
			dist[i][j] = math.MaxInt32
		}
	}
	dist[s][0] = 0
	for len(pq) > 0 {
		p := heap.Pop(&pq).(tuple)
		dis, u, t := p.dis, p.u, p.t
		for _, e := range g[u] {
			v, w := e[0], e[1]
			// 若跨越次数未超限，尝试免费跨越当前边到 (v, t+1)
			if t+1 <= k && dist[v][t+1] > dis {
				dist[v][t+1] = dis
				heap.Push(&pq, tuple{dis, v, t + 1})
			}
			// 正常付费通过当前边到 (v, t)
			if dist[v][t] > dis+w {
				dist[v][t] = dis + w
				heap.Push(&pq, tuple{dis + w, v, t})
			}
		}
	}
	return slices.Min(dist[d])
}

type tuple struct{ dis, u, t int }
type hp []tuple

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].dis < h[j].dis }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(tuple)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }