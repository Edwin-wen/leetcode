// ============================================================================
// 3528. 单位转换 I - 方法一：DFS
// 【算法思路】
// n 个单位由 n - 1 条从 0 可达的有向转换关系连接，构成一棵以 0 为根的有向树。
// 使用邻接表 g 存储每个源单位 s 到目标单位 t 的转换因子 w，从根节点 0（累计转换因子 mul = 1）出发进行深度优先搜索。
// 访问节点 s 时记录 ans[s] = mul，并递归访问所有子节点 t，传递 (mul * w) % (10^9 + 7)。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [1, 2, 3]] 为例：
// 有向树结构：0 --(*2)--> 1 --(*3)--> 2
// 1. dfs(0, 1): ans[0] = 1
// 2. dfs(1, 1*2=2): ans[1] = 2
// 3. dfs(2, 2*3=6): ans[2] = 6 -> 返回 [1, 2, 6]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为单位数量，每个节点与每条边各访问一次。
// 空间复杂度：O(n)，邻接表与递归调用栈均占用 O(n) 空间。
// ============================================================================

func baseUnitConversions(conversions [][]int) []int {
	const mod = int(1e9 + 7)
	n := len(conversions) + 1

	g := make([][]struct{ t, w int }, n)
	for _, e := range conversions {
		s, t, w := e[0], e[1], e[2]
		// 建立源单位到目标单位的带权有向边
		g[s] = append(g[s], struct{ t, w int }{t, w})
	}

	ans := make([]int, n)

	var dfs func(s int, mul int)
	dfs = func(s int, mul int) {
		// 记录当前单位 s 的基准转换值
		ans[s] = mul
		for _, e := range g[s] {
			// 累乘边权并取模，递归计算子节点
			dfs(e.t, mul*e.w%mod)
		}
	}

	dfs(0, 1)
	return ans
}
