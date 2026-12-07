// ============================================================================
// 4003. 交替方向的最小路径代价 III - 方法一：Dijkstra
// 【算法思路】
// 将位置与下一次行动奇偶性合并为状态 (i, j, k)（k=1 表示奇数行动应向右/下，k=0 表示偶数行动应向左/上），初始状态 (0, 0, 1) 代价为 1。
// 每次行动可选择原地等待（加 penalty[i][j] 并翻转 k）或四向移动（加目标入口代价 (x+1)(y+1)，若方向违背当前奇偶性再加 penalty[i][j]，并翻转 k）。用 Dijkstra 求首次到达终点的最小代价。
// 【图示推演】
// m=2, n=2, penalty=[[5,3],[1,4]]: 起点 (0,0,k=1), d=1
// 步1(奇,k=1): 向下到 (1,0,k=0)，合规 -> d = 1 + 2*1 = 3
// 步2(偶,k=0): 向右到 (1,1,k=1)，违背偶步规则需罚 penalty[1][0]=1
//   d = 3 + 2*2 + 1 = 8，首次弹出终点 (1,1) 返回 8
// 【复杂度分析】
// 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。
// ============================================================================

const inf int64 = 1 << 60

type tuple struct {
	d    int64
	i, j int
	k    int
}

type hp []tuple

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].d < h[j].d }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }

func (h *hp) Push(x any) {
	*h = append(*h, x.(tuple))
}

func (h *hp) Pop() any {
	a := *h
	v := a[len(a)-1]
	*h = a[:len(a)-1]
	return v
}

func minCost(m int, n int, penalty [][]int) int64 {
	dist := make([][][]int64, m)
	for i := range dist {
		dist[i] = make([][]int64, n)
		for j := range dist[i] {
			dist[i][j] = []int64{inf, inf}
		}
	}
	dist[0][0][1] = 1

	pq := hp{{1, 0, 0, 1}}
	heap.Init(&pq)

	dirs := [][2]int{{-1, 0}, {0, 1}, {0, -1}, {1, 0}}

	for pq.Len() > 0 {
		cur := heap.Pop(&pq).(tuple)
		d, i, j, k := cur.d, cur.i, cur.j, cur.k

		// Dijkstra 首次弹出终点即得到全局最小代价
		if i == m-1 && j == n-1 {
			return d
		}
		if d > dist[i][j][k] {
			continue
		}

		p := penalty[i][j]

		// 选择原地等待：支付当前格惩罚并翻转下次行动奇偶性
		nd := d + int64(p)
		if nd < dist[i][j][k^1] {
			dist[i][j][k^1] = nd
			heap.Push(&pq, tuple{nd, i, j, k ^ 1})
		}

		for idx, dir := range dirs {
			x, y := i+dir[0], j+dir[1]
			if 0 <= x && x < m && 0 <= y && y < n {
				// dirs 中偶下标为上/左、奇下标为右/下，(idx&1)^k 非零说明违背奇偶规则需加罚
				nd = d + int64((x+1)*(y+1)+((idx&1)^k)*p)
				if nd < dist[x][y][k^1] {
					dist[x][y][k^1] = nd
					heap.Push(&pq, tuple{nd, x, y, k ^ 1})
				}
			}
		}
	}

	return -1
}
