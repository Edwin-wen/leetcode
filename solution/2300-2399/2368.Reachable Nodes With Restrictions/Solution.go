// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法一：DFS
//
// 【算法思路】
// 根据无向边 edges 构建邻接表 g，并将所有受限节点预先标记在访问数组/集合 vis 中，使其在遍历时自动被跳过。
// 从节点 0 启动深度优先搜索 dfs(i)：标记 i 已访问，递归累加所有未访问邻居 j 的子树可达节点数，最终返回 dfs(0)。
//
// 【图示推演】
// 示例：n = 7, edges = [[0,1],[1,2],[3,1],[4,0],[0,5],[5,6]], restricted = [4,5]
//   初始 vis = {4, 5}
//   dfs(0): 邻居 1(未访), 4(受限), 5(受限) -> 递归 dfs(1)
//   dfs(1): 邻居 2(未访), 3(未访) -> 各自返回 1 -> dfs(1)=3 -> dfs(0)=4
//
// 【复杂度分析】
// 时间复杂度：O(n)，建图与 DFS 访问每个可达节点和边至多一次。
// 空间复杂度：O(n)，用于邻接表、访问标记及递归调用栈。
// ============================================================================

func reachableNodes(n int, edges [][]int, restricted []int) int {
	g := make([][]int, n)
	vis := make([]bool, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	for _, i := range restricted {
		// 预先标记受限节点为已访问，阻断遍历进入
		vis[i] = true
	}
	var dfs func(int) int
	dfs = func(i int) (ans int) {
		vis[i] = true
		ans = 1
		for _, j := range g[i] {
			// 递归统计所有未访问邻居的可达节点总数
			if !vis[j] {
				ans += dfs(j)
			}
		}
		return
	}
	// 从根节点 0 启动 DFS
	return dfs(0)
}
