// ============================================================================
// 1192. 查找集群内的关键连接 - 方法一：Tarjan 算法求桥
// 【算法思路】
// 1. 关键连接即无向连通图中的「桥」：移除该边后图不再连通。构建邻接表后执行一次 Tarjan DFS，记录每个节点的访问时间戳 dfn[u] 与其子树能回溯到的最小时间戳 low[u]。
// 2. 遍历邻居 b 时跳过父节点 fa；若 b 未访问则递归并用 low[b] 更新 low[a]，若 low[b] > dfn[a] 说明 b 子树无法绕过边 (a, b) 回到 a 或更早祖先，故 (a, b) 为桥；若 b 已访问则用 dfn[b] 更新 low[a]。
// 【图示推演】
// n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
// DFS 0->1->2: dfn=[1,2,3,_], 2 通过返祖边连回 0 -> low[2]=1, low[1]=1
// 从 1 递归 3: dfn[3]=4, low[3]=4
// 回溯至 1: low[3]=4 > dfn[1]=2 -> 边 [1, 3] 为桥
// 【复杂度分析】
// 时间复杂度：O(n + m)，n 为节点数，m 为边数；空间复杂度：O(n + m)。
// ============================================================================

func criticalConnections(n int, connections [][]int) (ans [][]int) {
	now := 0
	g := make([][]int, n)
	dfn := make([]int, n)
	low := make([]int, n)
	for _, e := range connections {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	var tarjan func(int, int)
	tarjan = func(a, fa int) {
		now++
		// 初始化节点 a 的访问时间戳 dfn 与最低追溯值 low
		dfn[a], low[a] = now, now
		for _, b := range g[a] {
			if b == fa {
				continue
			}
			if dfn[b] == 0 {
				tarjan(b, a)
				low[a] = min(low[a], low[b])
				// 若 low[b] > dfn[a]，说明 (a, b) 是关键连接（桥）
				if low[b] > dfn[a] {
					ans = append(ans, []int{a, b})
				}
			} else {
				// 通过返祖边更新 low[a]
				low[a] = min(low[a], dfn[b])
			}
		}
	}
	tarjan(0, -1)
	return
}