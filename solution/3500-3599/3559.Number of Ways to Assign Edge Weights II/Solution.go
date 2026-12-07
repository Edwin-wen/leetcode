// ============================================================================
// 3559. 给边赋权值的方案数 II - 方法一：LCA + 数学
// 【算法思路】
// 树上任意两点 u、v 之间的路径边数为 d = depth[u] + depth[v] - 2 * depth[lca(u, v)]。每条边赋权 1 或 2，总权和为奇数的方案数在 d == 0 时为 0，在 d > 0 时为 2^(d - 1) % (10^9 + 7)。
// 从根节点 1 出发做 BFS，求出每个节点的深度 depth[i]、父节点 p[i] 以及倍增祖先表 f[i][j]（节点 i 向上跳 2^j 步的祖先）。同时线性预处理 2 的幂数组 pow2。
// 回答每个查询 (u, v) 时，先用倍增将较深节点拉齐到同一深度，再同步向上倍增找到最近公共祖先 lca，算出路径长度 d 后 O(1) 查表 pow2[d - 1]。
// 【图示推演】
// 以 edges = [[1, 2], [1, 3], [3, 4], [3, 5]], queries = [[2, 5]] 为例：
// 1. BFS 深度：depth[1]=0, depth[2]=1, depth[3]=1, depth[5]=2
// 2. 查询 (2, 5)：将 5 上跳 1 步到 3 (与 2 同深)，再一起上跳找到 lca(2, 5) = 1
// 3. 路径边数 d = 1 + 2 - 2*0 = 3 -> 方案数 pow2[3 - 1] = 4
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，BFS 建倍增表 O(n log n)，每次查询 LCA 耗时 O(log n)。
// 空间复杂度：O(n log n)，倍增表 f 占用 O(n log n) 空间。
// ============================================================================

func assignEdgeWeights(edges [][]int, queries [][]int) []int {
	n := len(edges) + 1
	m := bits.Len(uint(n))
	g := make([][]int, n+1)
	for _, e := range edges {
		u, v := e[0], e[1]
		g[u] = append(g[u], v)
		g[v] = append(g[v], u)
	}
	f := make([][]int, n+1)
	for i := range f {
		f[i] = make([]int, m)
	}
	p := make([]int, n+1)
	depth := make([]int, n+1)
	q := []int{1}
	for len(q) > 0 {
		i := q[0]
		q = q[1:]
		f[i][0] = p[i]
		// BFS 同时递推倍增祖先表 f[i][j]
		for j := 1; j < m; j++ {
			f[i][j] = f[f[i][j-1]][j-1]
		}
		for _, j := range g[i] {
			if j != p[i] {
				p[j] = i
				depth[j] = depth[i] + 1
				q = append(q, j)
			}
		}
	}
	const mod = int(1e9 + 7)
	pow2 := make([]int, n)
	pow2[0] = 1
	// 预处理 2 的幂数组 pow2
	for i := 1; i < n; i++ {
		pow2[i] = pow2[i-1] * 2 % mod
	}
	ans := make([]int, len(queries))
	for i, qq := range queries {
		u, v := qq[0], qq[1]
		x, y := u, v
		if depth[x] < depth[y] {
			x, y = y, x
		}
		// 将较深节点 x 向上倍增至与 y 同深
		for j := m - 1; j >= 0; j-- {
			if depth[x]-depth[y] >= 1<<j {
				x = f[x][j]
			}
		}
		// x 与 y 同步倍增上跳求 LCA
		for j := m - 1; j >= 0; j-- {
			if f[x][j] != f[y][j] {
				x, y = f[x][j], f[y][j]
			}
		}
		if x != y {
			x = p[x]
		}
		// 计算路径边数 d 并查表 pow2[d-1]
		d := depth[u] + depth[v] - 2*depth[x]
		if d > 0 {
			ans[i] = pow2[d-1]
		}
	}
	return ans
}
