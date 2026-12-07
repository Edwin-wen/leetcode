// ============================================================================
// 3970. 最多 K 个连续相同字符的最短路径 - 方法一：Dijkstra 算法
//
// 【算法思路】
// 由于节点和边可重复访问且需限制连续相同标签不超过 k 个，将最短路状态扩展为 (u, cur)，表示到达节点 u 且末尾连续相同字符长度为 cur 时的最小边权和 dist[u][cur]。
// 从起点 (0, 1) 出发运行小根堆 Dijkstra：沿边 (u -> v, w) 转移时，若 labels[v] == labels[u] 则 nxt = cur + 1，否则重置为 1；仅当 nxt <= k 且更优时松弛入堆。
// 边权非负，终点 n - 1 首次出堆时的距离即为全局最短合法路径长度。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1,1],[1,2,1],[0,2,3]], labels = 「aab」, k = 1
// 初始入堆：(d=0, u=0, cur=1)  [标签 'a' 连续 1 次]
// 弹出 (0, 0, 1)：
//   边 0->1 (w=1)：labels[1]==labels[0]=='a', nxt=2 > k=1 -> 剪枝丢弃
//   边 0->2 (w=3)：labels[2]=='b'!='a', nxt=1 <= 1 -> 入堆 (3, 2, 1)
// 弹出 (3, 2, 1)：到达终点 2，返回最短距离 3
//
// 【复杂度分析】
// - 时间复杂度：O(k(n + m) log(nk))，状态数最多为 nk，每条边最多触发 k 次松弛。
// - 空间复杂度：O(nk + m)，邻接表占 O(m)，距离数组与优先队列占 O(nk)。
// ============================================================================

func shortestPath(n int, edges [][]int, labels string, k int) int {
	g := make([][][2]int, n)
	for _, e := range edges {
		g[e[0]] = append(g[e[0]], [2]int{e[1], e[2]})
	}

	const inf = int(^uint(0) >> 1)
	// 初始化二维距离数组 dist[u][cur]，起点连续长度为 1
	dist := make([][]int, n)
	for i := range dist {
		dist[i] = make([]int, k+1)
		for j := range dist[i] {
			dist[i][j] = inf
		}
	}

	dist[0][1] = 0
	pq := &hp{{0, 0, 1}}
	heap.Init(pq)

	for pq.Len() > 0 {
		p := heap.Pop(pq).(tuple)
		d, u, cur := p.d, p.u, p.cur

		// 非负权图中终点首次出堆即为最短路
		if u == n-1 {
			return d
		}
		if d > dist[u][cur] {
			continue
		}

		for _, e := range g[u] {
			v, w := e[0], e[1]
			// 计算下一状态的连续相同字符数 nxt，仅保留 nxt <= k 的合法转移
			nxt := cur + 1
			if labels[v] != labels[u] {
				nxt = 1
			}
			nd := d + w
			if nxt <= k && nd < dist[v][nxt] {
				dist[v][nxt] = nd
				heap.Push(pq, tuple{nd, v, nxt})
			}
		}
	}
	return -1
}

type tuple struct {
	d, u, cur int
}

type hp []tuple

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].d < h[j].d }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(tuple)) }
func (h *hp) Pop() any {
	a := *h
	v := a[len(a)-1]
	*h = a[:len(a)-1]
	return v
}
