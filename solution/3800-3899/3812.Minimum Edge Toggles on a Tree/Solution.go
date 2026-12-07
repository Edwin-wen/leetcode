// ============================================================================
// 3812. 翻转树上最少边 - 方法一：DFS
// 【算法思路】
// 树结构无环，每个叶节点若与目标颜色不同，唯一能改变它颜色的操作就是翻转其连向父节点的边。
// 自底向上递归 DFS：dfs(a, fa) 返回子树 a 处理完毕后，节点 a 是否仍需通过翻转父边来满足目标颜色。
// 若某子节点 b 返回 true，则必须翻转边 (a, b) 并记录其下标，同时将当前节点 a 的翻转需求 rev 取反；若根节点 0 最终仍返回 true 则无解，否则将答案升序返回。
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2]], start = 「010」, target = 「100」
//   树结构：0 -(e0)- 1 -(e1)- 2，初始需求 rev: [1, 1, 0]
//   dfs(2, 1): 叶子 rev[2]=0 -> 返回 false
//   dfs(1, 0): 子节点 2 返回 false，自身 rev[1]=1 -> 返回 true
//   dfs(0, -1): 子节点 1 返回 true -> 选边 e0，rev[0] 由 1 取反为 0 -> 返回 false
// 根节点需求已消化，返回升序边集 [0]
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为树中节点数（排序耗时 O(n log n)）。
// ============================================================================

func minimumFlips(n int, edges [][]int, start string, target string) []int {
	g := make([][]struct{ to, idx int }, n)
	for i := 0; i < n-1; i++ {
		a, b := edges[i][0], edges[i][1]
		g[a] = append(g[a], struct{ to, idx int }{b, i})
		g[b] = append(g[b], struct{ to, idx int }{a, i})
	}
	ans := []int{}
	var dfs func(a, fa int) bool
	dfs = func(a, fa int) bool {
		// 记录当前节点 a 初始是否需要翻转
		rev := start[a] != target[a]
		for _, p := range g[a] {
			b, i := p.to, p.idx
			// 子节点需要翻转连向父节点的边时，记录边下标并取反当前需求
			if b != fa && dfs(b, a) {
				ans = append(ans, i)
				rev = !rev
			}
		}
		return rev
	}
	// 若根节点最终仍需翻转，说明无法达成目标
	if dfs(0, -1) {
		return []int{-1}
	}
	sort.Ints(ans)
	return ans
}
