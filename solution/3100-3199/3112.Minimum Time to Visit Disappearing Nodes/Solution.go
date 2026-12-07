// ============================================================================
// 3112. 访问消失节点的最少时间 - 方法一：堆优化的 Dijkstra
// 【算法思路】
// 无向图边权非负，求从起点 0 到其余各点的最短时间，适合使用堆优化的 Dijkstra 算法。
// 由于节点 v 会在 disappear[v] 时刻消失，松弛边 (u, v, w) 时不仅要求 dist[u] + w < dist[v]，还必须满足 dist[u] + w < disappear[v]，否则该路径无法在消失前到达 v。
// 算法结束后，若 dist[i] < disappear[i] 则记录 dist[i]，否则说明无法在消失前到达，记录为 -1。
// 【图示推演】
// 示例：n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,1,5]
// 初始：dist = [0, INF, INF]，小根堆 pq = [(0, 0)]
// 弹出 (0, 0)：松弛 (0,1,2) -> 0+2 >= disappear[1]=1 不可达；松弛 (0,2,4) -> 0+4 < 5，dist[2]=4，入堆 (4,2)
// 弹出 (4, 2)：松弛 (2,1,1) -> 4+1 >= 1 不可达；堆空结束
// 结果：dist = [0, INF, 4] -> answer = [0, -1, 4]
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为边数，每条边至多触发一次入堆操作。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组与优先队列。
// ============================================================================

func minimumTime(n int, edges [][]int, disappear []int) []int {
	g := make([][]pair, n)
	for _, e := range edges {
		u, v, w := e[0], e[1], e[2]
		// 构建无向图邻接表
		g[u] = append(g[u], pair{v, w})
		g[v] = append(g[v], pair{u, w})
	}

	dist := make([]int, n)
	for i := range dist {
		dist[i] = 1 << 30
	}
	dist[0] = 0

	pq := hp{{0, 0}}

	for len(pq) > 0 {
		du, u := pq[0].dis, pq[0].u
		heap.Pop(&pq)

		// 跳过优先队列中已过时的较长距离记录
		if du > dist[u] {
			continue
		}

		for _, nxt := range g[u] {
			v, w := nxt.dis, nxt.u
			// 仅当新路径更短且严格早于节点 v 消失时刻时才松弛
			if dist[v] > dist[u]+w && dist[u]+w < disappear[v] {
				dist[v] = dist[u] + w
				heap.Push(&pq, pair{dist[v], v})
			}
		}
	}

	ans := make([]int, n)
	for i := 0; i < n; i++ {
		// 判断节点是否在消失前到达并生成答案
		if dist[i] < disappear[i] {
			ans[i] = dist[i]
		} else {
			ans[i] = -1
		}
	}

	return ans
}

type pair struct{ dis, u int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].dis < h[j].dis }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }