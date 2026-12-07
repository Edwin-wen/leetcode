// ============================================================================
// 3372. 连接两棵树后最大目标节点数目 I - 方法一：枚举 + DFS
// 【算法思路】
// 为使第一棵树中节点 i 的目标节点数（距离 <= k）最大，最优策略一定是将节点 i 直接连到第二棵树的某个节点 j 上。连接后，目标节点数由两部分组成：第一棵树中距 i 不超过 k 的节点数，加上第二棵树中距 j 不超过 k - 1 的节点数。
// 第二棵树的贡献与 i 无关，因此先对第二棵树每个节点做深度限制为 k - 1 的 DFS 求全局最大值 t，再对第一棵树每个节点 i 做深度限制为 k 的 DFS 加上 t 即可。
// 【图示推演】
// k = 2 时：树 1 节点 i ──(新边, 耗1步)── 树 2 节点 j
// 1. 树 2 中从各点出发深度 <= k-1=1 的最大点数为 t（示例 1 中节点 0 覆盖 4 个点，t=4）
// 2. 树 1 中从节点 0 出发深度 <= k=2 的点数为 5
// 3. answer[0] = 5 + 4 = 9
// 【复杂度分析】
// 时间复杂度：O(n^2 + m^2)，其中 n、m 分别为两棵树的节点数。空间复杂度：O(n + m)。
// ============================================================================

func maxTargetNodes(edges1 [][]int, edges2 [][]int, k int) []int {
	g2 := build(edges2)
	m := len(edges2) + 1
	t := 0
	// 求第二棵树中距起点不超过 k-1 的最大节点数 t
	for i := 0; i < m; i++ {
		t = max(t, dfs(g2, i, -1, k-1))
	}

	g1 := build(edges1)
	n := len(edges1) + 1
	ans := make([]int, n)
	// 计算第一棵树各节点深度 <= k 的点数并加上 t
	for i := 0; i < n; i++ {
		ans[i] = t + dfs(g1, i, -1, k)
	}
	return ans
}

func build(edges [][]int) [][]int {
	n := len(edges) + 1
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	return g
}

// DFS 统计距节点 a 不超过 d 步的节点总数
func dfs(g [][]int, a, fa, d int) int {
	if d < 0 {
		return 0
	}
	cnt := 1
	for _, b := range g[a] {
		if b != fa {
			cnt += dfs(g, b, a, d-1)
		}
	}
	return cnt
}
