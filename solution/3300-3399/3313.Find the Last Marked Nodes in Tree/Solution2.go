// ============================================================================
// 3313. 查找树中最后标记的节点 - 方法二：求树的直径 + 显式栈
// 【算法思路】
// 树上任意节点的最远点必为树直径的两个端点 a、b 之一。当树退化为链且 n = 10^5 时，递归 DFS 可能触发栈溢出，因此将三次遍历全部改为显式栈迭代实现。
// 三次显式栈遍历依次求出直径端点 a、各点到 a 的距离 dist2 及另一端点 b、各点到 b 的距离 dist3，最后对每个点 i 比较 dist2[i] 与 dist3[i] 取更远端点。
// 【图示推演】
// 显式栈保存 (当前节点 i, 父节点 fa)，避免重复回走
// 遍历 1 (起点 0) -> 最远点 a; 遍历 2 (起点 a) -> dist2 与最远点 b
// 遍历 3 (起点 b) -> dist3; 对每个 i 取 dist2[i] > dist3[i] ? a : b
// 【复杂度分析】
// 时间复杂度：O(n)，三次线性遍历。
// 空间复杂度：O(n)，用于邻接表、距离数组和显式栈。
// ============================================================================

func lastMarkedNodes(edges [][]int) (ans []int) {
	n := len(edges) + 1
	g := make([][]int, n)
	for _, e := range edges {
		u, v := e[0], e[1]
		g[u] = append(g[u], v)
		g[v] = append(g[v], u)
	}
	dfs := func(start int, dist []int) {
		// 显式栈存储 [当前节点, 父节点]，迭代计算单源距离
		stk := [][2]int{{start, -1}}
		for len(stk) > 0 {
			cur := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			i, fa := cur[0], cur[1]
			for _, j := range g[i] {
				if j != fa {
					dist[j] = dist[i] + 1
					stk = append(stk, [2]int{j, i})
				}
			}
		}
	}
	maxNode := func(dist []int) int {
		mx := 0
		for i, d := range dist {
			if dist[mx] < d {
				mx = i
			}
		}
		return mx
	}

	dist1 := make([]int, n)
	// 三次显式栈遍历分别求出直径端点 a、b 及 dist2、dist3
	dfs(0, dist1)
	a := maxNode(dist1)

	dist2 := make([]int, n)
	dfs(a, dist2)
	b := maxNode(dist2)

	dist3 := make([]int, n)
	dfs(b, dist3)

	for i, x := range dist2 {
		// 比较到 a 与 b 的距离，选取更远端点
		if x > dist3[i] {
			ans = append(ans, a)
		} else {
			ans = append(ans, b)
		}
	}
	return
}
