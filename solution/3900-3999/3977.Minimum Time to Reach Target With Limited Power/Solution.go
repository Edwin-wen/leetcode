// ============================================================================
// 3977. 有限电量到达目标节点的最少时间 - 方法一：堆优化 Dijkstra
// 【算法思路】
// 本题是带电量约束的最短路问题，将状态扩展为 (节点 u, 剩余电量 p)，定义 dist[u][p] 为到达节点 u 且剩余电量为 p 的最少时间。
// 使用最小堆维护三元组 (d, -p, u)：优先按时间 d 从小到大出队；当时间 d 相同时，按 -p 从小到大（即剩余电量 p 从大到小）出队。因此首次弹出 u == target 时，[d, p] 即为最短时间及对应的最大剩余电量。
// 【图示推演】
// 示例：n=5, power=4, cost=[2,3,1,1,1], source=0, target=4
// 初始入队：(d=0, -p=-4, u=0)
//   弹出 (0, -4, 0)：p=4 >= cost[0]=2，转发后剩电 p=2
//     -> 推入 (1, -2, 1) 与 (1, -2, 2)
//   弹出 (1, -2, 1)：p=2 < cost[1]=3，电量不足跳过
//   弹出 (1, -2, 2)：p=2 >= cost[2]=1，转发后剩电 p=1 -> 推入 (2, -1, 3)
//   弹出 (2, -1, 3)：p=1 >= cost[3]=1，转发后剩电 p=0 -> 推入 (3, 0, 4)
//   弹出 (3, 0, 4)：到达 target=4，返回 [3, 0]。
// 【复杂度分析】
// 时间复杂度 O((n + m) * power * log(n * power))，空间复杂度 O(n * power)，其中 n、m 分别为节点数与边数。
// ============================================================================

type State struct {
	d int64
	p int
	u int
}

type PQ []State

func (h PQ) Len() int { return len(h) }
func (h PQ) Less(i, j int) bool {
	// 自定义小根堆比较器：先按时间升序，再按 -p 升序（即电量降序）
	if h[i].d != h[j].d {
		return h[i].d < h[j].d
	}
	return h[i].p < h[j].p
}
func (h PQ) Swap(i, j int) { h[i], h[j] = h[j], h[i] }

func (h *PQ) Push(x interface{}) { *h = append(*h, x.(State)) }
func (h *PQ) Pop() interface{} {
	old := *h
	x := old[len(old)-1]
	*h = old[:len(old)-1]
	return x
}

func minTimeMaxPower(
	n int,
	edges [][]int,
	power int,
	cost []int,
	source int,
	target int,
) []int64 {

	inf := int64(1 << 62)

	// 构建有向图邻接表
	g := make([][][]int, n)
	for _, e := range edges {
		g[e[0]] = append(g[e[0]], []int{e[1], e[2]})
	}

	// 初始化二维最短路数组 dist[u][p]
	dist := make([][]int64, n)
	for i := range dist {
		dist[i] = make([]int64, power+1)
		for j := range dist[i] {
			dist[i][j] = inf
		}
	}

	pq := &PQ{}
	heap.Push(pq, State{0, -power, source})

	dist[source][power] = 0

	for pq.Len() > 0 {
		cur := heap.Pop(pq).(State)
		d := cur.d
		p := -cur.p
		u := cur.u

		// 首次到达目标节点，直接返回最短时间与最大剩余电量
		if u == target {
			return []int64{d, int64(p)}
		}

		// 若为过期状态或电量不足以转发则跳过
		if d > dist[u][p] || p < cost[u] {
			continue
		}

		p -= cost[u]

		for _, e := range g[u] {
			v, t := e[0], e[1]
			nd := d + int64(t)

			// 松弛邻居节点状态并入堆
			if nd < dist[v][p] {
				dist[v][p] = nd
				heap.Push(pq, State{nd, -p, v})
			}
		}
	}

	return []int64{-1, -1}
}
