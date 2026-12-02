// ============================================================================
// 743. 网络延迟时间 - 方法二：堆优化 Dijkstra 算法
//
// 【算法思路】
// 使用邻接表 g 存储有向带权边，并用小根堆（优先队列）维护候选二元组 (距离 d, 节点 u)。
// 每次从堆顶弹出当前距离最小的节点 (d, u)：若 d > dist[u] 说明该记录已被更短路径覆盖过，直接跳过；否则遍历 u 的邻接边 (v, w) 尝试松弛 dist[v] 并将新状态入堆。
// 所有可达节点松弛完毕后，返回 dist 中的最大值；若仍包含无穷大 inf 则返回 -1。
//
// 【图示推演】
// times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2 (0-based 起点为 1)
// pq = [(0, 1)], dist = [inf, 0, inf, inf]
// 弹出 (0, 1) -> 松弛节点 0(d=1)、节点 2(d=1) 入堆: pq = [(1, 0), (1, 2)]
// 弹出 (1, 0) -> 无出边; 弹出 (1, 2) -> 松弛节点 3(d=2) 入堆: pq = [(2, 3)]
// 弹出 (2, 3) -> 结束 -> max(dist) = 2
//
// 【复杂度分析】
// 时间复杂度 O(m log m + n)，空间复杂度 O(n + m)，其中 n 为节点数，m 为边数。
// ============================================================================

func networkDelayTime(times [][]int, n int, k int) int {
	g := make([][][2]int, n)
	for _, e := range times {
		u, v, w := e[0]-1, e[1]-1, e[2]
		g[u] = append(g[u], [2]int{v, w})
	}
	dist := make([]int, n)
	const inf int = 1 << 29
	for i := range dist {
		dist[i] = inf
	}
	dist[k-1] = 0
	pq := hp{{0, k - 1}}
	for len(pq) > 0 {
		p := heap.Pop(&pq).(pair)
		d, u := p.x, p.i
		// 当前出堆距离大于已记录最短距离时属于陈旧条目，直接丢弃
		if d > dist[u] {
			continue
		}
		for _, e := range g[u] {
			v, w := e[0], e[1]
			// 发现更短路径 nd 时松弛 dist[v] 并压入最小堆
			if nd := d + w; nd < dist[v] {
				dist[v] = nd
				heap.Push(&pq, pair{nd, v})
			}
		}
	}
	// 若最大距离仍小于 inf 则全部节点可达，返回该耗时
	if ans := slices.Max(dist); ans < inf {
		return ans
	}
	return -1

}

type pair struct{ x, i int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].x < h[j].x }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(x any)        { *h = append(*h, x.(pair)) }
func (h *hp) Pop() (x any)      { a := *h; x = a[len(a)-1]; *h = a[:len(a)-1]; return }
