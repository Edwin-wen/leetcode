// ============================================================================
// 1168. 水资源分配优化 - 方法二：Kruskal 算法（按秩合并并查集）
// 【算法思路】
// 与方法一相同，引入虚拟水源节点 0 并将其到各房子的建井边加入边集，按边权升序排序后执行 Kruskal 最小生成树算法。
// 本方法将并查集封装为支持路径压缩与按大小合并的 UnionFind 类，由 union 返回是否发生有效合并，使主循环逻辑更清晰。
// 【图示推演】
// 以 n = 3, wells = [1, 2, 2], pipes = [[1,2,1],[2,3,1]] 为例：
//   边集排序后依次尝试 uf.union(a, b)：
//   (0,1,1) -> true, ans=1; (1,2,1) -> true, ans=2; (2,3,1) -> true, ans=3
//   成功合并 n=3 条边后全部连通，返回 3。
// 【复杂度分析】
// 时间复杂度：O((m + n) log(m + n))；空间复杂度：O(m + n)。
// ============================================================================

type unionFind struct {
	p, size []int
}

func newUnionFind(n int) *unionFind {
	p := make([]int, n)
	size := make([]int, n)
	for i := range p {
		p[i] = i
		size[i] = 1
	}
	return &unionFind{p, size}
}

func (uf *unionFind) find(x int) int {
	if uf.p[x] != x {
		uf.p[x] = uf.find(uf.p[x])
	}
	return uf.p[x]
}

func (uf *unionFind) union(a, b int) bool {
	pa, pb := uf.find(a), uf.find(b)
	if pa == pb {
		return false
	}
	// 按集合大小合并以优化并查集高度
	if uf.size[pa] > uf.size[pb] {
		uf.p[pb] = pa
		uf.size[pa] += uf.size[pb]
	} else {
		uf.p[pa] = pb
		uf.size[pb] += uf.size[pa]
	}
	return true
}

func minCostToSupplyWater(n int, wells []int, pipes [][]int) (ans int) {
	for i, w := range wells {
		// 添加虚拟水源 0 到各房子的建井边
		pipes = append(pipes, []int{0, i + 1, w})
	}
	sort.Slice(pipes, func(i, j int) bool { return pipes[i][2] < pipes[j][2] })
	uf := newUnionFind(n + 1)
	for _, x := range pipes {
		// 合并不同连通分量并累加边权，合并 n 次即结束
		if uf.union(x[0], x[1]) {
			ans += x[2]
			n--
			if n == 0 {
				break
			}
		}
	}
	return
}