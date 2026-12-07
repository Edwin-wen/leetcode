// ============================================================================
// 3778. 排除一个最大权重边的最小距离 - 方法一：Dijkstra 算法
// 【算法思路】
// 路径代价为边权和减去其中一条最大边，等价于从 0 到 n-1 的路径中，恰好有一次机会将某条经过的边权免费视为 0（因为免费删去任意边中，删最大边一定最优）。
// 采用分层图 Dijkstra：定义 dist[u][used] 表示到达节点 u 且免费机会使用状态为 used（0 未使用，1 已使用）的最小开销。
// 使用小根堆维护三元组 (cur, u, used)，每次取出最小代价状态并松弛邻边：既可以正常支付边权 w，也可以在 used == 0 时消耗免费机会以 0 代价转移到 (v, 1)。
// 【图示推演】
// 以 n = 3, edges = [[0,1,1], [1,2,1], [0,2,50000]] 为例：
// 初始入队: (0, u=0, used=0)
// 从 u=0 松弛边 (0,2,50000): 正常 -> (50000, 2, 0)；免费 -> (0, 2, 1)
// 从 u=0 松弛边 (0,1,1): 正常 -> (1, 1, 0)；免费 -> (0, 1, 1)
// 堆顶弹出 (0, u=2, used=1)，已到达终点且用过免费机会 -> 返回 0
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，分层图有 2n 个状态与 3m 条有向转移，其中 m 为边数。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组和优先队列。
// ============================================================================

func minCostExcludingMax(n int, edges [][]int) int64 {
	g := make([][]edge, n)
	for _, e := range edges {
		u, v, w := e[0], e[1], e[2]
		g[u] = append(g[u], edge{v, w})
		g[v] = append(g[v], edge{u, w})
	}

	inf := int64(math.MaxInt64 / 4)
	// dist[u][0/1] 记录到达 u 且未用/已用免费机会的最短距离
	dist := make([][2]int64, n)
	for i := 0; i < n; i++ {
		dist[i][0] = inf
		dist[i][1] = inf
	}
	dist[0][0] = 0

	pq := hp{{0, 0, 0}}
	for len(pq) > 0 {
		t := heap.Pop(&pq).(state)
		cur, u, used := t.cur, t.u, t.used
		if cur > dist[u][used] {
			continue
		}
		// 首次弹出终点且已使用免费机会时即为全局最优解
		if u == n-1 && used == 1 {
			return cur
		}
		for _, ed := range g[u] {
			v, w := ed.to, int64(ed.w)

			nxt := cur + w
			// 正常通过边 (u, v)，代价增加 w
			if nxt < dist[v][used] {
				dist[v][used] = nxt
				heap.Push(&pq, state{nxt, v, used})
			}

			// 若尚未使用免费机会，尝试免费通过该边转移至 used = 1
			if used == 0 {
				nxt = cur
				if nxt < dist[v][1] {
					dist[v][1] = nxt
					heap.Push(&pq, state{nxt, v, 1})
				}
			}
		}
	}
	return dist[n-1][1]
}

type edge struct {
	to int
	w  int
}

type state struct {
	cur  int64
	u    int
	used int
}

type hp []state

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].cur < h[j].cur }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(x any)        { *h = append(*h, x.(state)) }
func (h *hp) Pop() (x any)      { a := *h; x = a[len(a)-1]; *h = a[:len(a)-1]; return }
