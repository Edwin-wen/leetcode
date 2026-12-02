// ============================================================================
// 1462. 课程表 IV - 方法二：拓扑排序
// 【算法思路】
// 课程依赖构成有向无环图（DAG），按拓扑序从入度为 0 的课程出发依次向后继节点传递先修关系。
// 处理边 i -> j 时，不仅标记 f[i][j] = true，还将 i 的所有先修课程 h（满足 f[h][i] = true）合并为 j 的先修课程。
// 【图示推演】
// 先修关系: 0 -> 1 -> 2, 初始入度 indeg = [0, 1, 1]
// 出队 0: 置 f[0][1]=true, indeg[1] 变为 0 入队
// 出队 1: 置 f[1][2]=true, 继承 1 的祖先 0 得 f[0][2]=true, indeg[2] 变为 0
// 查询 [0, 2] -> 查表返回 true
// 【复杂度分析】
// 时间复杂度：O(n * (n + m) + q)，最坏 O(n^3)，空间复杂度：O(n^2)，其中 m 为先修关系数。
// ============================================================================

func checkIfPrerequisite(n int, prerequisites [][]int, queries [][]int) (ans []bool) {
	f := make([][]bool, n)
	for i := range f {
		f[i] = make([]bool, n)
	}
	g := make([][]int, n)
	indeg := make([]int, n)
	for _, p := range prerequisites {
		a, b := p[0], p[1]
		g[a] = append(g[a], b)
		// 构建邻接表并累加后继节点入度
		indeg[b]++
	}
	q := []int{}
	for i, x := range indeg {
		if x == 0 {
			q = append(q, i)
		}
	}
	for len(q) > 0 {
		i := q[0]
		q = q[1:]
		for _, j := range g[i] {
			f[i][j] = true
			for h := 0; h < n; h++ {
				// 将 i 的全部祖先先修关系合并到 j
				f[h][j] = f[h][j] || f[h][i]
			}
			indeg[j]--
			if indeg[j] == 0 {
				// 入度减至 0 后加入拓扑队列
				q = append(q, j)
			}
		}
	}
	for _, q := range queries {
		ans = append(ans, f[q[0]][q[1]])
	}
	return
}