// ============================================================================
// 685. 冗余连接 II - 方法二：入度统计 + 并查集（按秩合并模板）
//
// 【算法思路】
// 与方法一分类讨论完全一致，将并查集封装为带「路径压缩」与「按集合大小合并」的 UnionFind 模板。
// 先统计每个节点的入度，若存在入度为 2 的节点，收集指向它的两条边索引 dup[0]、dup[1]；优先假设删除靠后的 dup[1]，用 uf.union 校验其余边是否无环，若成环则改删 dup[0]。
// 若无入度为 2 的节点，则附加边必然指向原根节点形成有向环，顺序调用 uf.union 直到首次返回 false 即为冗余边。
//
// 【图示推演】
// 示例：edges = [[1,2], [1,3], [2,3]]
// 入度统计：ind = [0, 1, 2] -> 节点 3 入度为 2，dup = [1([1,3]), 2([2,3])]
// 跳过 dup[1]=[2,3]，检验 [1,2] 与 [1,3]：uf.union 均返回 true（无环）
// 因此保留前边、删去较后出现的 dup[1] = [2,3]
//
// 【复杂度分析】
// - 时间复杂度：O(n * alpha(n))，其中 alpha 为反阿克曼函数。
// - 空间复杂度：O(n)，入度数组与并查集各占用 O(n) 空间。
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
	// 已连通则成环，返回 false
	if pa == pb {
		return false
	}
	// 按集合大小合并两棵树
	if uf.size[pa] > uf.size[pb] {
		uf.p[pb] = pa
		uf.size[pa] += uf.size[pb]
	} else {
		uf.p[pa] = pb
		uf.size[pb] += uf.size[pa]
	}
	return true
}

func findRedundantDirectedConnection(edges [][]int) []int {
	n := len(edges)
	ind := make([]int, n)
	// 统计所有节点入度
	for _, e := range edges {
		ind[e[1]-1]++
	}
	dup := []int{}
	for i, e := range edges {
		// 定位入度为 2 节点的两条入边下标
		if ind[e[1]-1] == 2 {
			dup = append(dup, i)
		}
	}
	uf := newUnionFind(n)
	if len(dup) > 0 {
		for i, e := range edges {
			// 尝试忽略 dup[1]，若仍无法成树则删去 dup[0]
			if i == dup[1] {
				continue
			}
			if !uf.union(e[0]-1, e[1]-1) {
				return edges[dup[0]]
			}
		}
		return edges[dup[1]]
	}
	for _, e := range edges {
		// 无双入边时，返回首条使 union 失败的边
		if !uf.union(e[0]-1, e[1]-1) {
			return e
		}
	}
	return nil
}
