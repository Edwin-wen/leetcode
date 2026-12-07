// ============================================================================
// 3123. 最短路径中的边 - 方法一：堆优化 Dijkstra + 终点反向 BFS
// 【题目描述】
// 给你一个 n 个节点的无向带权图，节点编号为 0 到 n - 1 。图中总共有 m 条边，用二维数组 edges 表示，其中 edges[i] = [a_i, b_i, w_i] 表示节点 a_i 和 b_i 之间有一条边权为 w_i 的边。
//
// 对于节点 0 为出发点，节点 n - 1 为结束点的所有最短路，你需要返回一个长度为 m 的 boolean 数组 answer ，如果 edges[i] 至少 在其中一条最短路上，那么 answer[i] 为 true ，否则 answer[i] 为 false 。
//
// 请你返回数组 answer 。
//
// 注意，图可能不连通。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 6, edges = [[0,1,4],[0,2,1],[1,3,2],[1,4,3],[1,5,1],[2,3,1],[3,5,3],[4,5,2]]
//
// 输出：[true,true,true,false,true,true,true,false]
//
// 解释：
//
// 以下为节点 0 出发到达节点 5 的 所有 最短路：
//
// - 路径 0 -> 1 -> 5 ：边权和为 4 + 1 = 5 。
//
// - 路径 0 -> 2 -> 3 -> 5 ：边权和为 1 + 1 + 3 = 5 。
//
// - 路径 0 -> 2 -> 3 -> 1 -> 5 ：边权和为 1 + 1 + 2 + 1 = 5 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[2,0,1],[0,1,1],[0,3,4],[3,2,2]]
//
// 输出：[true,false,false,true]
//
// 解释：
//
// 只有一条从节点 0 出发到达节点 3 的最短路 0 -> 2 -> 3 ，边权和为 1 + 2 = 3 。
//
// 提示：
//
// - 2 <= n <= 5 * 10^4
//
// - m == edges.length
//
// - 1 <= m <= min(5 * 10^4, n * (n - 1) / 2)
//
// - 0 <= a_i, b_i < n
//
// - a_i != b_i
//
// - 1 <= w_i <= 10^5
//
// - 图中没有重边。
//
// 【算法思路】
// 先以节点 0 为源点运行堆优化的 Dijkstra 算法，求出 0 到图中每个节点的最短距离 dist[u]（建图时在邻接表中同时记录边权 w 和原始边下标 i）。
// 若 dist[n - 1] 为无穷大，说明 0 无法到达 n - 1，所有边均为 false。
// 否则从终点 n - 1 出发进行反向 BFS：对于当前节点 a 的每条邻边 (a, b, w, i)，若满足 dist[a] == dist[b] + w，则该边必定位于某条 0 到 n - 1 的最短路径上，标记 ans[i] = true 并将 b 入队继续回溯。
// 【图示推演】
// 示例：n = 4, edges = [[2,0,1],[0,1,1],[0,3,4],[3,2,2]]
// 1. Dijkstra 求得 dist = [0, 1, 1, 3]（最短路长 3）
// 2. 反向 BFS 从节点 3 出发：
//    检查邻边 (3,2,2,idx=3): dist[3]=3 == dist[2]+2=3 -> 标记 ans[3]=true，2 入队
//    检查邻边 (2,0,1,idx=0): dist[2]=1 == dist[0]+1=1 -> 标记 ans[0]=true，0 入队
// 最终返回 [true, false, false, true]。
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为边数，Dijkstra 为主开销。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组与队列。
// ============================================================================

func findAnswer(n int, edges [][]int) []bool {
	g := make([][][3]int, n)
	for i, e := range edges {
		a, b, w := e[0], e[1], e[2]
		// 邻接表同时保存邻居节点、边权与原始边下标
		g[a] = append(g[a], [3]int{b, w, i})
		g[b] = append(g[b], [3]int{a, w, i})
	}
	dist := make([]int, n)
	const inf int = 1e18
	for i := range dist {
		dist[i] = inf
	}
	dist[0] = 0
	pq := hp{{0, 0}}
	for len(pq) > 0 {
		p := heap.Pop(&pq).(pair)
		da, a := p.dis, p.u
		// 跳过优先队列中已过时的较长距离记录
		if da > dist[a] {
			continue
		}
		for _, e := range g[a] {
			b, w := e[0], e[1]
			// 标准 Dijkstra 松弛操作，更新最短距离并入堆
			if dist[b] > dist[a]+w {
				dist[b] = dist[a] + w
				heap.Push(&pq, pair{dist[b], b})
			}
		}
	}
	ans := make([]bool, len(edges))
	if dist[n-1] == inf {
		return ans
	}
	q := []int{n - 1}
	for len(q) > 0 {
		a := q[0]
		q = q[1:]
		for _, e := range g[a] {
			b, w, i := e[0], e[1], e[2]
			// 反向回溯：满足 dist[a] == dist[b] + w 的边必在最短路上
			if dist[a] == dist[b]+w {
				ans[i] = true
				q = append(q, b)
			}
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
