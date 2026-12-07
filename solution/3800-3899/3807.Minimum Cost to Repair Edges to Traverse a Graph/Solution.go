// ============================================================================
// 3807. 修复边以遍历图的最小成本 - 方法一：二分查找 + BFS
// 【算法思路】
// 预算 money 越大，可修复的边越多，从 0 到 n - 1 的最短边数越容易不超过 k，可行性具备单调性。
// 最小可行成本必然等于某条边的修复权值，因此先将 edges 按边权升序排序，再对边下标进行二分查找。
// 对每个二分中点 mid，用前 mid + 1 条边建图并执行按层 BFS，判断 0 到 n - 1 的最少边数是否不超过 k。
// 【图示推演】
// 示例：n = 3, edges = [[0,1,10],[1,2,10],[0,2,100]], k = 1
// 按权值排序：edges[0]=(0,1,10), edges[1]=(1,2,10), edges[2]=(0,2,100)
// 二分过程 [l=0, r=2]：
//   mid=1 (cost=10): 仅含边 0-1-2，0->2 最短路 2 > k=1 -> 不可行，l = 2
//   结束 l=r=2，验证 check(2) (cost=100): 含边 0-2，0->2 最短路 1 <= 1 -> 可行
// 返回 edges[2][2] = 100
// 【复杂度分析】
// 时间复杂度：O((m + n) log m)，空间复杂度：O(m + n)，其中 n 为节点数，m 为边数。
// ============================================================================

func minCost(n int, edges [][]int, k int) int {
	// 按修复成本对所有边升序排序
	sort.Slice(edges, func(i, j int) bool {
		return edges[i][2] < edges[j][2]
	})

	check := func(idx int) bool {
		g := make([][]int, n)
		// 使用前 idx + 1 条低成本边构建无向图
		for i := 0; i <= idx; i++ {
			u, v := edges[i][0], edges[i][1]
			g[u] = append(g[u], v)
			g[v] = append(g[v], u)
		}

		q := make([]int, 0, n)
		q = append(q, 0)
		vis := make([]bool, n)
		vis[0] = true

		dist := 0
		for len(q) > 0 {
			nq := make([]int, 0)
			for _, u := range q {
				if u == n-1 {
					// 按层 BFS 首次抵达 n - 1 时检查步数是否不超过 k
					return dist <= k
				}
				for _, v := range g[u] {
					if !vis[v] {
						vis[v] = true
						nq = append(nq, v)
					}
				}
			}
			q = nq
			dist++
		}
		return false
	}

	m := len(edges)
	l, r := 0, m-1
	for l < r {
		// 二分枚举最小可行的边下标
		mid := (l + r) >> 1
		if check(mid) {
			r = mid
		} else {
			l = mid + 1
		}
	}
	// 校验收敛后的下标 l，返回对应边权或 -1
	if check(l) {
		return edges[l][2]
	}
	return -1
}
