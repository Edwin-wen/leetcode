// ============================================================================
// 3778. 排除一个最大权重边的最小距离 - 方法一：Dijkstra 算法
// 【题目描述】
// 给定一个正整数 n 和一个二维整数数组 edges，其中 edges[i] = [u_i, v_i, w_i]。
//
// 有一个 带权连通 简单无向图，包含 n 个节点，下标从 0 到 n - 1。每条边 [u_i, v_i, w_i] 表示在节点 u_i 和节点 v_i 之间有一条 正 权边 w_i。
//
// 路径的 开销 是路径中边的权重之 和，排除 权重 最大 的那条边。如果路径中有多个权重最大的边，只 排除 第一个 这样的边。
//
// 返回一个整数表示从节点 0 到节点 n - 1 的 最小 开销。
//
// 示例 1：
//
// 输入：n = 5, edges = [[0,1,2],[1,2,7],[2,3,7],[3,4,4]]
//
// 输出：13
//
// 解释：
//
// 从节点 0 到节点 4 只有一条路径： 0 -> 1 -> 2 -> 3 -> 4.
//
// 路径上边的权重是 2，7，7 和 4。
//
// 排除第一条权重最大的边，即 1 -> 2，路径的开销是 2 + 7 + 4 = 13。
//
// 示例 2：
//
// 输入：n = 3, edges = [[0,1,1],[1,2,1],[0,2,50000]]
//
// 输出：0
//
// 解释：
//
// 从节点 0 到 2 有两条路径：
//
// - 0 -> 1 -> 2
//
// 路径上边的权重是 1 和 1。
//
// 排除第一条权重最大的边，即 0 -> 1，路径的开销是 1。
//
// - 0 -> 2
//
// 这条路径上唯一的边权重是1。
//
// 排除第一条权重最大的边，即 0 -> 2，路径的开销是 0。
//
// 最小的开销是 min(1, 0) = 0。
//
// 提示：
//
// - 2 <= n <= 5 * 10^4
//
// - n - 1 <= edges.length <= 10^9
//
// - edges[i] = [u_i, v_i, w_i]
//
// - 0 <= u_i < v_i < n
//
// - [u_i, v_i] != [u_j, v_j]
//
// - 1 <= w_i <= 5 * 10^4
//
// - 图是连通的。
//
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
