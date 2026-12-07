// ============================================================================
// 3650. 边反转的最小路径总成本 - 方法一：Dijkstra 算法
// 【算法思路】
// 对于每条原边 (u, v, w)，正向通过代价为 w；若在节点 v 激活开关反转该边，则等价于从 v 到 u 走一条代价为 2w 的有向边。由于最优简单路径不会重复经过同一节点，每个节点的开关至多使用一次，因此可直接建图：对每条边同时添加正向边 (u -> v, w) 与反向边 (v -> u, 2w)。
// 建图后问题转化为非负权有向图单源最短路，使用小根堆优化的 Dijkstra 算法从节点 0 出发，首次从堆中弹出终点 n - 1 时的距离即为最小总成本；若堆空仍未到达则返回 -1。
// 【图示推演】
// 示例 n = 4, edges = [[0,1,3],[3,1,1],[2,3,4],[0,2,2]]：
//   建图：0->1(3), 1->3(2*1=2), 0->2(2), 2->3(4) 等
//   Dijkstra：0(0) -> 2(2), 1(3) -> 从 1 走反转边 1->3(2) 得 dist[3]=5
//   首次弹出节点 3 时距离为 5 -> 返回 5
// 【复杂度分析】
// 时间复杂度：O(n + m log m)，其中 n 为节点数、m 为边数；空间复杂度：O(n + m)。
// ============================================================================

func minCost(n int, edges [][]int) int {
	g := make([][][2]int, n)
	for _, e := range edges {
		u, v, w := e[0], e[1], e[2]
		g[u] = append(g[u], [2]int{v, w})
		// 添加代价为 2w 的反向边，模拟在 v 处激活开关反转该边
		g[v] = append(g[v], [2]int{u, w * 2})
	}

	inf := math.MaxInt / 2
	dist := make([]int, n)
	for i := range dist {
		dist[i] = inf
	}
	dist[0] = 0

	pq := &hp{}
	heap.Init(pq)
	heap.Push(pq, pair{0, 0})

	for pq.Len() > 0 {
		cur := heap.Pop(pq).(pair)
		d, u := cur.x, cur.i
		// 跳过堆中已过时的较长路径记录
		if d > dist[u] {
			continue
		}
		// 首次从最小堆弹出终点 n - 1，其距离即为最短路径成本
		if u == n-1 {
			return d
		}
		for _, ne := range g[u] {
			v, w := ne[0], ne[1]
			if nd := d + w; nd < dist[v] {
				dist[v] = nd
				heap.Push(pq, pair{nd, v})
			}
		}
	}
	return -1
}

type pair struct{ x, i int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].x < h[j].x }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(x any)        { *h = append(*h, x.(pair)) }
func (h *hp) Pop() (x any) {
	a := *h
	x = a[len(a)-1]
	*h = a[:len(a)-1]
	return
}
