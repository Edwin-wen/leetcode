// ============================================================================
// 2065. 最大化一张图中的路径价值 - 方法一：DFS
// 【算法思路】
// 题目中 maxTime <= 100 且每条边耗时 >= 10，因此合法路径最多经过 10 条边；又每个节点度数至多为 4，直接 DFS 枚举所有不超过 maxTime 的路径总状态数很小。
// 维护当前节点 u、已耗时 cost、累计价值 value 及访问标记 vis：每次回到节点 0 时更新最大价值 ans；遍历邻居 (v, t) 且 cost + t <= maxTime 时，若 v 已访问则不重复加价值直接递归，否则标记 vis[v] 并累加 values[v] 递归，回溯时还原 vis[v]。
// 【图示推演】
// 示例：values = [0, 32, 10, 43], edges = [[0,1,10],[1,2,15],[0,3,10]], maxTime = 49
//   起点 0：vis={0}, value=0 -> 更新 ans=0
//   0 -> 1(cost=10, val=32) -> 0(cost=20, val=32, ans=32)
//     -> 3(cost=30, val=75) -> 0(cost=40, val=75, ans=75)
// 最终最大路径价值为 75。
// 【复杂度分析】
// 时间复杂度：O(n + m + 4^(maxTime / minTime))，其中 maxTime / minTime <= 10。
// 空间复杂度：O(n + m)，用于存储邻接表、访问数组及递归栈。
// ============================================================================

func maximalPathQuality(values []int, edges [][]int, maxTime int) (ans int) {
	n := len(values)
	g := make([][][2]int, n)
	for _, e := range edges {
		u, v, t := e[0], e[1], e[2]
		g[u] = append(g[u], [2]int{v, t})
		g[v] = append(g[v], [2]int{u, t})
	}
	vis := make([]bool, n)
	vis[0] = true
	var dfs func(u, cost, value int)
	dfs = func(u, cost, value int) {
		// 回到节点 0 即构成一条合法回路，更新最大价值 ans
		if u == 0 {
			ans = max(ans, value)
		}
		for _, e := range g[u] {
			v, t := e[0], e[1]
			// 剪枝：总耗时超过 maxTime 的边不再扩展
			if cost+t <= maxTime {
				if vis[v] {
					dfs(v, cost+t, value)
				} else {
					// 未访问节点首次进入时计入价值，回溯时恢复标记
					vis[v] = true
					dfs(v, cost+t, value+values[v])
					vis[v] = false
				}
			}
		}
	}
	dfs(0, 0, values[0])
	return
}