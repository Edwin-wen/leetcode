// ============================================================================
// 3385. 破解锁的最少时间 II - 方法一：二分图最小权匹配 (最小费用最大流)
// 【题目描述】
// Bob 被困在了一个地窖里，他需要破解 n 个锁才能逃出地窖，每一个锁都需要一定的 能量 才能打开。每一个锁需要的能量存放在一个数组 strength 里，其中 strength[i] 表示打开第 i 个锁需要的能量。
//
// Bob 有一把剑，它具备以下的特征：
//
// - 一开始剑的能量为 0 。
//
// - 剑的能量增加因子 X 一开始的值为 1 。
//
// - 每分钟，剑的能量都会增加当前的 X 值。
//
// - 打开第 i 把锁，剑的能量需要到达 至少 strength[i] 。
//
// - 打开一把锁以后，剑的能量会变回 0 ，X 的值会增加 1。
//
// 你的任务是打开所有 n 把锁并逃出地窖，请你求出需要的 最少 分钟数。
//
// 请你返回 Bob 打开所有 n 把锁需要的 最少 时间。
//
// 示例 1：
//
// 输入：strength = [3,4,1]
//
// 输出：4
//
// 解释：
//
// | 时间 |
// | 能量 |
// | X |
// | 操作 |
// | 更新后的 X |
//
// | 0 |
// | 0 |
// | 1 |
// | 什么也不做 |
// | 1 |
//
// | 1 |
// | 1 |
// | 1 |
// | 打开第 3 把锁 |
// | 2 |
//
// | 2 |
// | 2 |
// | 2 |
// | 什么也不做 |
// | 2 |
//
// | 3 |
// | 4 |
// | 2 |
// | 打开第 2 把锁 |
// | 3 |
//
// | 4 |
// | 3 |
// | 3 |
// | 打开第 1 把锁 |
// | 3 |
//
// 无法用少于 4 分钟打开所有的锁，所以答案为 4 。
//
// 示例 2：
//
// 输入：strength = [2,5,4]
//
// 输出：6
//
// 解释：
//
// | 时间 |
// | 能量 |
// | X |
// | 操作 |
// | 更新后的 X |
//
// | 0 |
// | 0 |
// | 1 |
// | 什么也不做 |
// | 1 |
//
// | 1 |
// | 1 |
// | 1 |
// | 什么也不做 |
// | 1 |
//
// | 2 |
// | 2 |
// | 1 |
// | 打开第 1 把锁 |
// | 2 |
//
// | 3 |
// | 2 |
// | 2 |
// | 什么也不做 |
// | 2 |
//
// | 4 |
// | 4 |
// | 2 |
// | 打开第 3 把锁 |
// | 3 |
//
// | 5 |
// | 3 |
// | 3 |
// | 什么也不做 |
// | 3 |
//
// | 6 |
// | 6 |
// | 3 |
// | 打开第 2 把锁 |
// | 4 |
//
// 无法用少于 6 分钟打开所有的锁，所以答案为 6。
//
// 提示：
//
// - n == strength.length
//
// - 1 <= n <= 80
//
// - 1 <= strength[i] <= 10^6
//
// 【算法思路】
// 打开第 j+1 把锁（0-indexed 的第 j 次）时，能量增长因子恒为 j+1，因此若将第 i 把锁安排在第 j+1 次打开，其耗时固定为 ceil(strength[i] / (j + 1))。
// 将问题建模为二分图最小权完美匹配：左部 n 个点表示锁，右部 n 个点表示开锁次序 1..n；源点 s 向每把锁连容量 1 费用 0 的边，每个次序向汇点 t 连容量 1 费用 0 的边，锁 i 向次序 j 连容量 1 费用 ceil(strength[i] / (j + 1)) 的边。使用带势能优化（Primal-Dual Dijkstra）的最小费用最大流求流量为 n 时的最小费用即可。
// 【图示推演】
// 示例 1: strength = [3, 4, 1], n = 3
// 费用矩阵 cost[i][j] = ceil(strength[i] / (j+1)):
// 锁0(3): [3, 2, 1]  |  锁1(4): [4, 2, 2]  |  锁2(1): [1, 1, 1]
// 最优匹配: 锁2->次序1(1), 锁1->次序2(2), 锁0->次序3(1)
// 总最小费用 = 1 + 2 + 1 = 4
// 【复杂度分析】
// 时间复杂度：O(n^3 log n)，共增广 n 次，每次 Dijkstra 复杂度 O(n^2 log n)。空间复杂度：O(n^2)。
// ============================================================================

type mcfEdge struct {
	dst, cap, cost, rev int
}

type MCFGraph struct {
	n int
	g [][]mcfEdge
}

func NewMCFGraph(n int) *MCFGraph {
	return &MCFGraph{n: n, g: make([][]mcfEdge, n)}
}

func (m *MCFGraph) AddEdge(src, dst, cap, cost int) {
	i := len(m.g[src])
	j := len(m.g[dst])
	m.g[src] = append(m.g[src], mcfEdge{dst: dst, cap: cap, cost: cost, rev: j})
	m.g[dst] = append(m.g[dst], mcfEdge{dst: src, cap: 0, cost: -cost, rev: i})
}

func (m *MCFGraph) Flow(s, t, flowLimit int) (int, int) {
	res := m.slope(s, t, flowLimit)
	return res[len(res)-1][0], res[len(res)-1][1]
}

type mcfItem struct{ dist, v int }
type mcfPQ []mcfItem

func (p mcfPQ) Len() int           { return len(p) }
func (p mcfPQ) Less(i, j int) bool { return p[i].dist < p[j].dist }
func (p mcfPQ) Swap(i, j int)      { p[i], p[j] = p[j], p[i] }
func (p *mcfPQ) Push(x any)        { *p = append(*p, x.(mcfItem)) }
func (p *mcfPQ) Pop() any {
	old := *p
	x := old[len(old)-1]
	*p = old[:len(old)-1]
	return x
}

func (m *MCFGraph) slope(s, t, flowLimit int) [][2]int {
	dual := make([]int, m.n)
	pv := make([]int, m.n)
	pe := make([]int, m.n)
	// 基于势能 dual 的 Dijkstra 寻找最小费用增广路
	refineDual := func() bool {
		dist := make([]int, m.n)
		vis := make([]bool, m.n)
		for i := range dist {
			dist[i] = math.MaxInt32
		}
		pq := &mcfPQ{{0, s}}
		heap.Init(pq)
		dist[s] = 0
		for pq.Len() > 0 {
			cur := heap.Pop(pq).(mcfItem)
			if vis[cur.v] {
				continue
			}
			vis[cur.v] = true
			if cur.v == t {
				break
			}
			dualV := dual[cur.v]
			for i := range m.g[cur.v] {
				e := &m.g[cur.v][i]
				w := e.dst
				if vis[w] || e.cap == 0 {
					continue
				}
				newDist := cur.dist + e.cost - dual[w] + dualV
				if newDist < dist[w] {
					dist[w] = newDist
					pv[w] = cur.v
					pe[w] = i
					heap.Push(pq, mcfItem{newDist, w})
				}
			}
		}
		if !vis[t] {
			return false
		}
		distT := dist[t]
		// 更新势能数组 dual 以保证下一轮边权非负
		for v := 0; v < m.n; v++ {
			if vis[v] {
				dual[v] -= distT - dist[v]
			}
		}
		return true
	}

	flow, cost := 0, 0
	prevCostPerFlow := math.MinInt32
	result := [][2]int{{0, 0}}
	for flow < flowLimit {
		if !refineDual() {
			break
		}
		f := flowLimit - flow
		for v := t; v != s; v = pv[v] {
			if cap := m.g[pv[v]][pe[v]].cap; cap < f {
				f = cap
			}
		}
		for v := t; v != s; v = pv[v] {
			e := &m.g[pv[v]][pe[v]]
			e.cap -= f
			m.g[v][e.rev].cap += f
		}
		c := -dual[s]
		flow += f
		cost += f * c
		if c == prevCostPerFlow {
			result = result[:len(result)-1]
		}
		result = append(result, [2]int{flow, cost})
		prevCostPerFlow = c
	}
	return result
}

func findMinimumTime(strength []int) int {
	n := len(strength)
	s := n * 2
	t := s + 1
	// 连接锁 i 到第 j+1 个开锁次序，容量为 1、费用为向上取整耗时
	g := NewMCFGraph(t + 1)
	for i := 0; i < n; i++ {
		g.AddEdge(s, i, 1, 0)
		g.AddEdge(i+n, t, 1, 0)
		for j := 0; j < n; j++ {
			g.AddEdge(i, j+n, 1, (strength[i]-1)/(j+1)+1)
		}
	}
	_, cost := g.Flow(s, t, n)
	return cost
}
