// ============================================================================
// 882. 细分图中的可到达节点 - 方法一：Dijkstra 最短路
//
// 【算法思路】
// 边 [u, v, cnt] 细分出 cnt 个新节点后，u 到 v 的边权等价于 cnt + 1。无需显式建出细分点，直接在原图上以 cnt + 1 为边权跑堆优化 Dijkstra，求出节点 0 到所有原节点的最短距离 dist[u]。
// 首先统计所有 dist[u] <= maxMoves 的原节点数量。再枚举每条原边 (u, v, cnt)：从 u 端出发最多能覆盖边上 a = min(cnt, max(0, maxMoves - dist[u])) 个细分点，从 v 端出发最多能覆盖 b = min(cnt, max(0, maxMoves - dist[v])) 个细分点。
// 两端覆盖可能重叠，但总数不超过该边上的细分点数 cnt，因此该边贡献的可达细分点数为 min(cnt, a + b)，全部累加即得答案。
//
// 【图示推演】
// 示例：edges = [[0,1,10],[0,2,1],[1,2,2]], maxMoves = 6, n = 3
// 原图边权：(0,1)=11, (0,2)=2, (1,2)=3
// Dijkstra 最短路：dist[0]=0, dist[2]=2, dist[1]=5（均 <= 6，原节点可达 3 个）
// 各边细分点贡献：
//   边(0,1,cnt=10): a=6, b=1 -> min(10, 6+1) = 7
//   边(0,2,cnt=1):  a=1, b=1 -> min(1, 1+1)  = 1
//   边(1,2,cnt=2):  a=1, b=2 -> min(2, 1+2)  = 2
// 总计：3 + 7 + 1 + 2 = 13
//
// 【复杂度分析】
// - 时间复杂度：O(n + m log m)，其中 n 为原节点数，m 为边数，Dijkstra 堆操作耗时 O(m log m)。
// - 空间复杂度：O(n + m)，用于存储邻接表、距离数组与优先队列。
// ============================================================================

func reachableNodes(edges [][]int, maxMoves int, n int) (ans int) {
	g := make([][]pair, n)
	for _, e := range edges {
		// 将细分后的边权设为 cnt + 1 构建无向邻接表
		u, v, cnt := e[0], e[1], e[2]+1
		g[u] = append(g[u], pair{cnt, v})
		g[v] = append(g[v], pair{cnt, u})
	}
	dist := make([]int, n)
	for i := range dist {
		dist[i] = 1 << 30
	}
	dist[0] = 0
	q := hp{{0, 0}}
	for len(q) > 0 {
		p := heap.Pop(&q).(pair)
		d, u := p.v, p.i
		for _, nxt := range g[u] {
			v, cnt := nxt.i, nxt.v
			// 堆优化 Dijkstra 松弛更新到节点 v 的最短路
			if t := d + cnt; t < dist[v] {
				dist[v] = t
				heap.Push(&q, pair{t, v})
			}
		}
	}
	for _, d := range dist {
		if d <= maxMoves {
			// 统计最短距离不超过 maxMoves 的原节点个数
			ans++
		}
	}
	for _, e := range edges {
		u, v, cnt := e[0], e[1], e[2]
		a := min(cnt, max(0, maxMoves-dist[u]))
		b := min(cnt, max(0, maxMoves-dist[v]))
		// 累加每条边上从 u、v 两端夹逼可达的细分节点数
		ans += min(cnt, a+b)
	}
	return
}

type pair struct{ v, i int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].v < h[j].v }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }