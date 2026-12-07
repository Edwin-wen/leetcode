// ============================================================================
// 2473. 购买苹果的最低成本 - 方法一：堆优化版 Dijkstra 算法
// 【题目描述】
// 给你一个正整数 n，表示从 1 到 n 的 n 个城市。还给你一个 二维 数组 roads，其中 roads[i] = [a_i, b_i, cost_i] 表示在城市 a_i 和 b_i 之间有一条双向道路，其旅行成本等于 cost_i。
//
// 你可以在 任何 城市买到苹果，但是有些城市买苹果的费用不同。给定数组 appleCost ，其中 appleCost[i] 是从城市 i 购买一个苹果的成本。
//
// 你从某个城市开始，穿越各种道路，最终从 任何一个 城市买 一个 苹果。在你买了那个苹果之后，你必须回到你 开始的 城市，但现在所有道路的成本将 乘以 一个给定的因子 k。
//
// 给定整数 k，返回一个大小为 n 的从 1 开始的数组 answer，其中 answer[i] 是从城市 i 开始购买一个苹果的 最小 总成本。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: n = 4, roads = [[1,2,4],[2,3,2],[2,4,5],[3,4,1],[1,3,4]], appleCost = [56,42,102,301], k = 2
// 输出: [54,42,48,51]
// 解释: 每个起始城市的最低费用如下:
// - 从城市 1 开始:你走路径 1 -> 2，在城市 2 买一个苹果，最后走路径 2 -> 1。总成本是 4 + 42 + 4 * 2 = 54。
// - 从城市 2 开始:你直接在城市 2 买一个苹果。总费用是 42。
// - 从城市 3 开始:你走路径 3 -> 2，在城市 2 买一个苹果，最后走路径 2 -> 3。总成本是 2 + 42 + 2 * 2 = 48。
// - 从城市 4 开始:你走路径 4 -> 3 -> 2，然后你在城市 2 购买，最后走路径 2 -> 3 -> 4。总成本是 1 + 2 + 42 + 1 * 2 + 2 * 2 = 51。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: n = 3, roads = [[1,2,5],[2,3,1],[3,1,2]], appleCost = [2,3,1], k = 3
// 输出: [2,3,1]
// 解释: 在起始城市买苹果总是最优的。
//
// 提示:
//
// - 2 <= n <= 1000
//
// - 1 <= roads.length <= 1000
//
// - 1 <= a_i, b_i <= n
//
// - a_i != b_i
//
// - 1 <= cost_i <= 10^5
//
// - appleCost.length == n
//
// - 1 <= appleCost[i] <= 10^5
//
// - 1 <= k <= 100
//
// -
//
// 没有重复的边。
//
// 【算法思路】
// 从起点 s 出发到城市 u 购买苹果并原路返回 s，去程每条边耗费 w，返程每条边耗费 k * w，因此总路费为 (k + 1) * dist(s, u)。
// 于是从起点 s 购买苹果的最低总成本为 min_u { appleCost[u] + (k + 1) * dist(s, u) }。
// 枚举每个城市作为起点，运行一次堆优化版 Dijkstra 求出到所有城市的最短距离 dist，并在出堆时更新最小总成本。
// 【图示推演】
// 示例: n = 4, k = 2, appleCost = [56, 42, 102, 301]
// 从城市 1 (下标 0) 跑 Dijkstra:
//   u=0 (d=0): 56 + 0*3 = 56 -> ans=56
//   u=1 (d=4): 42 + 4*3 = 54 -> ans=54
//   u=2 (d=4): 102 + 4*3 = 114
//   u=3 (d=5): 301 + 5*3 = 316
// 城市 1 的最低成本为 54。
// 【复杂度分析】
// 时间复杂度：O(n * m log m)，其中 n 为城市数，m 为道路数，共执行 n 次堆优化 Dijkstra。
// 空间复杂度：O(n + m)，邻接表、距离数组与优先队列占用 O(n + m) 空间。
// ============================================================================

func minCost(n int, roads [][]int, appleCost []int, k int) []int64 {
	g := make([]pairs, n)
	for _, e := range roads {
		a, b, c := e[0]-1, e[1]-1, e[2]
		g[a] = append(g[a], pair{b, c})
		g[b] = append(g[b], pair{a, c})
	}
	const inf int = 0x3f3f3f3f
	dist := make([]int, n)
	dijkstra := func(u int) int64 {
		var ans int64 = math.MaxInt64
		for i := range dist {
			dist[i] = inf
		}
		dist[u] = 0
		q := make(pairs, 0)
		heap.Push(&q, pair{0, u})
		for len(q) > 0 {
			p := heap.Pop(&q).(pair)
			d := p.first
			u = p.second
			// 用当前城市 u 买苹果的往返总成本更新最小值
			ans = min(ans, int64(appleCost[u]+d*(k+1)))
			for _, ne := range g[u] {
				v, w := ne.first, ne.second
				// 尝试通过 u 松弛邻居 v 的最短距离
				if dist[v] > dist[u]+w {
					dist[v] = dist[u] + w
					heap.Push(&q, pair{dist[v], v})
				}
			}
		}
		return ans
	}
	ans := make([]int64, n)
	for i := range ans {
		// 依次以每个城市为起点求解最小花费
		ans[i] = dijkstra(i)
	}
	return ans
}

type pair struct{ first, second int }

var _ heap.Interface = (*pairs)(nil)

type pairs []pair

func (a pairs) Len() int { return len(a) }
func (a pairs) Less(i int, j int) bool {
	return a[i].first < a[j].first || a[i].first == a[j].first && a[i].second < a[j].second
}
func (a pairs) Swap(i int, j int) { a[i], a[j] = a[j], a[i] }
func (a *pairs) Push(x any)       { *a = append(*a, x.(pair)) }
func (a *pairs) Pop() any         { l := len(*a); t := (*a)[l-1]; *a = (*a)[:l-1]; return t }