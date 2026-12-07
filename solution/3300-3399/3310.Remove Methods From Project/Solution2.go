// ============================================================================
// 3310. 移除可疑的方法 - 方法二：两次显式栈
// 【算法思路】
// 当调用链长度达到 n = 10^5 时，递归 DFS 可能导致调用栈溢出，因此改用显式栈实现两次图遍历。
// 第一次用显式栈从 k 沿有向图 g 标记可疑集合 suspicious；第二次从所有非可疑节点出发，用显式栈沿无向图 f 将可达节点撤销可疑标记，最后收集所有非可疑节点。
// 【图示推演】
// n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]
// 显式栈 1 (有向图 g, 起点 0): 标记 suspicious = {0, 1, 2}
// 显式栈 2 (无向图 f, 非可疑起点 3): 仅访问 {3, 4}，未触及 {0, 1, 2}
// 最终移除 {0, 1, 2}，返回 [3, 4]
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为方法数，m 为调用关系数。
// 空间复杂度：O(n + m)，用于邻接表与显式栈。
// ============================================================================

func remainingMethods(n int, k int, invocations [][]int) []int {
	suspicious := make([]bool, n)
	vis := make([]bool, n)
	f := make([][]int, n)
	g := make([][]int, n)
	for _, e := range invocations {
		a, b := e[0], e[1]
		f[a] = append(f[a], b)
		f[b] = append(f[b], a)
		g[a] = append(g[a], b)
	}
	suspicious[k] = true
	// 第一次显式栈遍历：沿有向图 g 标记所有可疑方法
	stk := []int{k}
	for len(stk) > 0 {
		i := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		for _, j := range g[i] {
			if !suspicious[j] {
				suspicious[j] = true
				stk = append(stk, j)
			}
		}
	}
	for i := 0; i < n; i++ {
		if suspicious[i] || vis[i] {
			continue
		}
		vis[i] = true
		// 第二次显式栈遍历：从非可疑节点沿无向图 f 撤销可疑标记
		stk = []int{i}
		for len(stk) > 0 {
			u := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			for _, j := range f[u] {
				if !vis[j] {
					suspicious[j] = false
					vis[j] = true
					stk = append(stk, j)
				}
			}
		}
	}
	var ans []int
	// 收集所有未被移除的方法
	for i := 0; i < n; i++ {
		if !suspicious[i] {
			ans = append(ans, i)
		}
	}
	return ans
}
