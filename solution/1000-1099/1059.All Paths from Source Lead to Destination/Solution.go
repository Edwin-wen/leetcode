// ============================================================================
// 1059. 从起点到终点的所有路径 - 方法一：三色标记 DFS 判环与终点可达性
//
// 【题目描述】
// 给定有向图的边 edges，以及该图的起点 source 和目标终点 destination，确定从起点 source 出发的所有路径是否最终结束于目标终点 destination，即：
//
// - 从起点 source 到目标终点 destination 存在至少一条路径
//
// - 如果存在从起点 source 到没有出边的节点的路径，则该节点就是路径终点。
//
// - 从起点source到目标终点 destination 可能路径数是有限数字
//
// 当从起点 source 出发的所有路径都可以到达目标终点 destination 时返回 true，否则返回 false。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 3, edges = [[0,1],[0,2]], source = 0, destination = 2
// 输出：false
// 说明：节点 1 和节点 2 都可以到达，但也会卡在那里。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[0,1],[0,3],[1,2],[2,1]], source = 0, destination = 3
// 输出：false
// 说明：有两种可能：在节点 3 处结束，或是在节点 1 和节点 2 之间无限循环。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[0,1],[0,2],[1,3],[2,3]], source = 0, destination = 3
// 输出：true
//
// 提示：
//
// - 1 <= n <= 10^4
//
// - 0 <= edges.length <= 10^4
//
// - edges[i].length == 2
//
// - 0 <= a_i, b_i <= n - 1
//
// - 0 <= source <= n - 1
//
// - 0 <= destination <= n - 1
//
// - 给定的图中可能带有自环和平行边。
//
// 【算法思路】
// 满足条件当且仅当：destination 没有任何出边，且从 source 出发的所有路径都不会陷入环、也不会停在非 destination 的死胡同节点上。
// 使用三色状态数组 st 记录每个节点状态：0 表示未访问，1 表示正在当前 DFS 递归栈中，2 表示已确认从该点出发的所有路径均可达 destination。
// DFS 过程中若遇到 st[i] == 1 说明存在环，返回 false；若无出边则必须满足 i == destination；若所有后继节点均可到达终点，则将 st[i] 置为 2 并返回 true。
//
// 【图示推演】
// n = 4, edges = [[0,1],[0,2],[1,3],[2,3]], source = 0, destination = 3
// 邻接表: 0->[1,2], 1->[3], 2->[3], 3->[] (终点无出边, 通过前置检查)
// dfs(0): st[0]=1 -> dfs(1): st[1]=1 -> dfs(3): 无出边且 3==3 -> true -> st[1]=2
//         继续 dfs(2): st[2]=1 -> dfs(3): true -> st[2]=2 -> st[0]=2 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点与每条边至多访问一次；空间复杂度：O(n + m)。
// ============================================================================

func leadsToDestination(n int, edges [][]int, source int, destination int) bool {
	g := make([][]int, n)
	for _, e := range edges {
		g[e[0]] = append(g[e[0]], e[1])
	}
	// 终点不允许有出边，否则无法在终点结束路径
	if len(g[destination]) > 0 {
		return false
	}

	st := make([]int, n)

	var dfs func(i int) bool
	dfs = func(i int) bool {
		// 遇状态 1 判定成环失败，遇状态 2 直接复用已知成功结论
		if st[i] != 0 {
			return st[i] == 2
		}
		// 无出边叶子节点必须等于 destination
		if len(g[i]) == 0 {
			return i == destination
		}
		// 先置为正在访问状态 1，全部邻接点合法后再改为已确认状态 2
		st[i] = 1
		for _, j := range g[i] {
			if !dfs(j) {
				return false
			}
		}
		st[i] = 2
		return true
	}

	return dfs(source)
}
