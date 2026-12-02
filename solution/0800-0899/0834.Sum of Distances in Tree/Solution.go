// ============================================================================
// 834. 树中距离之和 - 方法一：换根 DP（递归 DFS）
// 【算法思路】
// 对每个节点单独 DFS 求距离和需 O(n^2)，利用换根 DP 只需两遍 DFS 即可在线性时间求出所有节点的答案。
// 第一遍 dfs1(0, -1, 0)：以节点 0 为根，累加每个节点到 0 的深度 d 得到 ans[0]，并自底向上计算每个节点的子树节点数 size[i]。
// 第二遍 dfs2(i, fa, t)：已知当前根 i 的距离和为 t，将根从 i 换到子节点 j 时，j 子树内的 size[j] 个节点距离均减 1，其余 n - size[j] 个节点距离均加 1，故 ans[j] = t - size[j] + (n - size[j])。
// 【图示推演】
// 以 n = 6, edges = [[0,1],[0,2],[2,3],[2,4],[2,5]] 为例：
//   dfs1 后: ans[0] = 1+1+2+2+2 = 8，size = [6, 1, 4, 1, 1, 1]
//   dfs2 换根:
//     0 -> 1: ans[1] = 8 - 1 + (6 - 1) = 12
//     0 -> 2: ans[2] = 8 - 4 + (6 - 4) = 6
//     2 -> 3/4/5: ans[3]=ans[4]=ans[5] = 6 - 1 + (6 - 1) = 10。
// 【复杂度分析】
// 时间复杂度：O(n)，两遍 DFS 各访问每个节点与每条边一次。
// 空间复杂度：O(n)，用于存储邻接表、size 数组及递归栈。
// ============================================================================

func sumOfDistancesInTree(n int, edges [][]int) []int {
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	ans := make([]int, n)
	size := make([]int, n)
	var dfs1 func(i, fa, d int)
	dfs1 = func(i, fa, d int) {
		// 累加各节点到根 0 的深度，同时递归汇总子树大小 size
		ans[0] += d
		size[i] = 1
		for _, j := range g[i] {
			if j != fa {
				dfs1(j, i, d+1)
				size[i] += size[j]
			}
		}
	}
	var dfs2 func(i, fa, t int)
	dfs2 = func(i, fa, t int) {
		ans[i] = t
		for _, j := range g[i] {
			if j != fa {
				// 从父节点 i 换根到子节点 j 的距离和转移公式
				dfs2(j, i, t-size[j]+n-size[j])
			}
		}
	}
	// 两遍 DFS 完成换根 DP
	dfs1(0, -1, 0)
	dfs2(0, -1, ans[0])
	return ans
}
