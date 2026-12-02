// ============================================================================
// 1786. 从第一个节点出发到最后一个节点的受限路径数 - 方法一：堆优化 Dijkstra + 记忆化搜索
//
// 【算法思路】
// 受限路径要求沿途节点到终点 n 的最短距离 dist 严格递减。
// 第一阶段：以节点 n 为源点运行堆优化 Dijkstra 算法，求出所有节点到 n 的最短路 dist[1..n]。
// 第二阶段：在由「dist[u] > dist[v]」构成的有向无环图（DAG）上，用记忆化搜索 dfs(i) 统计从 i 到 n 的路径数，结果对 10^9 + 7 取模。
//
// 【图示推演】
// 以 n=5 的示例 1 为例，Dijkstra 求得 dist = [_, 4, 2, 1, 6, 0]：
//   从 1(dist=4) 出发可走向 2(dist=2) 或 3(dist=1)
//   从 2(dist=2) 可走向 3(dist=1) 或 5(dist=0) -> dfs(2) = dfs(3)+dfs(5) = 1+1 = 2
//   从 3(dist=1) 仅可走向 5(dist=0) -> dfs(3) = 1
//   故 dfs(1) = dfs(2) + dfs(3) = 2 + 1 = 3
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log m)，Dijkstra 耗时 O(m log m)，DAG 记忆化搜索耗时 O(n + m)。
// 空间复杂度：O(n + m)，用于存储邻接表、最短路数组、堆与记忆化表。
// ============================================================================

const inf = math.MaxInt32
const mod = 1e9 + 7

type pair struct {
	first  int
	second int
}

var _ heap.Interface = (*pairs)(nil)

type pairs []pair

func (a pairs) Len() int { return len(a) }
func (a pairs) Less(i int, j int) bool {
	return a[i].first < a[j].first || a[i].first == a[j].first && a[i].second < a[j].second
}
func (a pairs) Swap(i int, j int) { a[i], a[j] = a[j], a[i] }
func (a *pairs) Push(x any)       { *a = append(*a, x.(pair)) }
func (a *pairs) Pop() any         { l := len(*a); t := (*a)[l-1]; *a = (*a)[:l-1]; return t }

func countRestrictedPaths(n int, edges [][]int) int {
	g := make([]pairs, n+1)
	for _, e := range edges {
		u, v, w := e[0], e[1], e[2]
		g[u] = append(g[u], pair{v, w})
		g[v] = append(g[v], pair{u, w})
	}
	dist := make([]int, n+1)
	f := make([]int, n+1)
	for i := range dist {
		dist[i] = inf
		f[i] = -1
	}
	dist[n] = 0
	h := make(pairs, 0)
	heap.Push(&h, pair{0, n})
	for len(h) > 0 {
		u := heap.Pop(&h).(pair).second
		for _, ne := range g[u] {
			v, w := ne.first, ne.second
			// 堆优化 Dijkstra 更新节点到 n 的最短路径长度
			if dist[v] > dist[u]+w {
				dist[v] = dist[u] + w
				heap.Push(&h, pair{dist[v], v})
			}
		}
	}
	var dfs func(int) int
	dfs = func(i int) int {
		// 命中记忆化缓存直接返回，到达终点 n 返回 1
		if f[i] != -1 {
			return f[i]
		}
		if i == n {
			return 1
		}
		ans := 0
		for _, ne := range g[i] {
			j := ne.first
			// 沿 dist 严格下降的邻边递归统计受限路径数并取模
			if dist[i] > dist[j] {
				ans = (ans + dfs(j)) % mod
			}
		}
		f[i] = ans
		return ans
	}
	return dfs(1)
}
