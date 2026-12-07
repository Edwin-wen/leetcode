// ============================================================================
// 3310. 移除可疑的方法 - 方法一：两次 DFS
// 【算法思路】
// 首先建有向图 g（a -> b）和无向图 f（a <-> b）。第一次从 k 出发沿有向图 g 做 DFS，标记所有直接或间接被 k 调用的可疑方法 suspicious。
// 若存在非可疑方法调用了可疑方法，则整组可疑方法都无法移除；等价地，第二次从所有非可疑节点出发沿无向图 f 做 DFS，将所有可达节点撤销可疑标记（置为 false），最终返回所有未被标记为可疑的方法。
// 【图示推演】
// n = 4, k = 1, invocations = [[1,2],[0,1],[3,2]]
// 第一次 DFS(g, 1): 沿有向边 1->2，suspicious = {1, 2}
// 第二次 DFS(f, 0): 0 非可疑，沿无向边 0-1-2-3 撤销 {1, 2} 的可疑标记
// 最终剩余所有方法 [0, 1, 2, 3]
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为方法数，m 为调用关系数，两次 DFS 各遍历全图一次。
// 空间复杂度：O(n + m)，用于存储有向图、无向图及递归栈。
// ============================================================================

func remainingMethods(n int, k int, invocations [][]int) []int {
	suspicious := make([]bool, n)
	vis := make([]bool, n)
	f := make([][]int, n)
	g := make([][]int, n)

	for _, e := range invocations {
		a, b := e[0], e[1]
		// 构建无向邻接表 f 与有向邻接表 g
		f[a] = append(f[a], b)
		f[b] = append(f[b], a)
		g[a] = append(g[a], b)
	}

	var dfs func(int)
	// 第一次 DFS：沿有向图 g 标记从 k 可达的可疑方法
	dfs = func(i int) {
		suspicious[i] = true
		for _, j := range g[i] {
			if !suspicious[j] {
				dfs(j)
			}
		}
	}

	dfs(k)

	var dfs2 func(int)
	// 第二次 DFS：沿无向图 f 从非可疑节点出发撤销可达节点的可疑标记
	dfs2 = func(i int) {
		vis[i] = true
		for _, j := range f[i] {
			if !vis[j] {
				suspicious[j] = false
				dfs2(j)
			}
		}
	}

	for i := 0; i < n; i++ {
		if !suspicious[i] && !vis[i] {
			dfs2(i)
		}
	}

	var ans []int
	for i := 0; i < n; i++ {
		if !suspicious[i] {
			ans = append(ans, i)
		}
	}

	return ans
}
