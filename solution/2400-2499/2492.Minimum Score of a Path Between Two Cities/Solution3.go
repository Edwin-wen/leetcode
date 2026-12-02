// ============================================================================
// 2492. 两个城市间路径的最小分数 - 方法三：显式栈迭代 DFS
// 【算法思路】
// 答案等价于节点 1 所在连通块中所有边的最小权值。
// 为避免链状图导致递归深度达到 O(n) 引发栈溢出，使用显式栈从节点 1 出发迭代遍历连通块：弹出未访问节点 a 时标记为已访问，遍历其全部邻边更新最小边权 ans，并将未访问的邻居压入栈中。
// 【图示推演】
// 初始栈 stk = [1], ans = inf
// 弹出节点 a: 若已访问则跳过；否则标记 vis[a] = true
// 扫描 g[a] 中所有边 (b, w): ans = min(ans, w)，未访问的 b 入栈
// 栈空时返回 ans。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数。
// 空间复杂度：O(n + m)，邻接表、访问标记与显式栈占用 O(n + m) 空间。
// ============================================================================

func minScore(n int, roads [][]int) int {
	g := make([][][2]int, n+1)
	for _, e := range roads {
		a, b, w := e[0], e[1], e[2]
		g[a] = append(g[a], [2]int{b, w})
		g[b] = append(g[b], [2]int{a, w})
	}
	vis := make([]bool, n+1)
	ans := int(1e9)
	stk := []int{1}
	for len(stk) > 0 {
		a := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		// 已访问节点直接跳过
		if vis[a] {
			continue
		}
		vis[a] = true
		for _, nb := range g[a] {
			b, w := nb[0], nb[1]
			// 遍历邻边更新最小边权
			ans = min(ans, w)
			// 将未访问邻居压入显式栈
			if !vis[b] {
				stk = append(stk, b)
			}
		}
	}
	return ans
}
