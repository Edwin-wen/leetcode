// ============================================================================
// 947. 移除最多的同行或同列石头 - 方法二：并查集（行列映射优化）
// 【算法思路】
// 为避免两两枚举石头带来的 O(n^2) 开销，可将行号 x 与列号 y + m（m = 10001 作为偏移量区分行列）直接作为并查集节点。
// 遍历每块石头 (x, y)，将行节点 x 与列节点 y + m 合并；同一行或同一列的石头会自动连通到同一集合。最后统计所有石头行节点的不同根节点个数（即连通分量数），用石头总数减去该值即为答案。
// 【图示推演】
// 例：stones = [[0,0], [0,1], [1,0]]，偏移量 m = 10001
// (0,0)：合并 行0 与 列10001
// (0,1)：合并 行0 与 列10002 -> {行0, 列10001, 列10002}
// (1,0)：合并 行1 与 列10001 -> 全部连通为 1 个集合，答案 = 3 - 1 = 2。
// 【复杂度分析】
// 时间复杂度：O(n * alpha(m))，其中 m = 10001。空间复杂度：O(m)。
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
		// 路径压缩查找根节点
		uf.p[x] = uf.find(uf.p[x])
	}
	return uf.p[x]
}

func (uf *unionFind) union(a, b int) bool {
	pa, pb := uf.find(a), uf.find(b)
	if pa == pb {
		return false
	}
	if uf.size[pa] > uf.size[pb] {
		uf.p[pb] = pa
		uf.size[pa] += uf.size[pb]
	} else {
		uf.p[pa] = pb
		uf.size[pb] += uf.size[pa]
	}
	return true
}

func removeStones(stones [][]int) (ans int) {
	m := 10001
	uf := newUnionFind(m << 1)
	for _, st := range stones {
		// 合并当前石头的行节点与偏移后的列节点
		uf.union(st[0], st[1]+m)
	}
	s := map[int]bool{}
	for _, st := range stones {
		// 去重统计所有连通分量的根节点数量
		s[uf.find(st[0])] = true
	}
	// 返回总石头数减去连通块数
	return len(stones) - len(s)
}