// ============================================================================
// 1334. 阈值距离内邻居最少的城市 - 方法一：Dijkstra 算法
// 【算法思路】
// 构建无向带权图的邻接矩阵 g，对每个城市作为源点运行朴素 O(n^2) Dijkstra 算法，求出其到所有其他城市的最短距离并统计不超过 distanceThreshold 的城市数。
// 从编号 n-1 倒序枚举到 0，仅在可达城市数严格更小时更新答案，从而在数量并列时自然保留编号最大的城市。
// 【图示推演】
// 示例: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], threshold = 4
// 从 i=3 倒序跑 Dijkstra:
// i=3: dist=[5,2,1,0] -> 阈值内有 {1,2,3} 共 3 个(含自身) -> cnt=3, ans=3
// i=2: dist=[4,1,0,1] -> 阈值内共 4 个 -> 不更新
// i=1: dist=[3,0,1,2] -> 阈值内共 4 个 -> 不更新
// i=0: dist=[0,3,4,5] -> 阈值内共 3 个 (不严格小于 3) -> 保持 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n^3)，对 n 个起点分别执行 O(n^2) 朴素 Dijkstra。
// 空间复杂度：O(n^2)，存储邻接矩阵 g。
// ============================================================================

func findTheCity(n int, edges [][]int, distanceThreshold int) int {
	g := make([][]int, n)
	dist := make([]int, n)
	vis := make([]bool, n)
	const inf int = 1e7
	for i := range g {
		g[i] = make([]int, n)
		for j := range g[i] {
			g[i][j] = inf
		}
	}
	for _, e := range edges {
		f, t, w := e[0], e[1], e[2]
		g[f][t], g[t][f] = w, w
	}

	dijkstra := func(u int) (cnt int) {
		for i := range vis {
			vis[i] = false
			dist[i] = inf
		}
		dist[u] = 0
		for i := 0; i < n; i++ {
			k := -1
			for j := 0; j < n; j++ {
				// 选取未访问节点中距离源点最近的节点 k
				if !vis[j] && (k == -1 || dist[j] < dist[k]) {
					k = j
				}
			}
			vis[k] = true
			for j := 0; j < n; j++ {
				// 通过节点 k 松弛更新到其他节点的最短距离
				dist[j] = min(dist[j], dist[k]+g[k][j])
			}
		}
		for _, d := range dist {
			if d <= distanceThreshold {
				cnt++
			}
		}
		return
	}

	ans, cnt := n, inf
	// 倒序枚举城市编号，保证并列时返回较大编号
	for i := n - 1; i >= 0; i-- {
		if t := dijkstra(i); t < cnt {
			cnt = t
			ans = i
		}
	}
	return ans
}