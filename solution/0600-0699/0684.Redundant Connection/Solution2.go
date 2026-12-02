// ============================================================================
// 684. 冗余连接 - 方法二：并查集（按秩合并模板）
//
// 【算法思路】
// 在方法一基础上将并查集封装为独立结构 UnionFind，同时使用「路径压缩」与「按集合大小合并（按秩合并）」两种优化。
// 每次调用 union(a - 1, b - 1) 时，若两节点根节点相同则返回 false，表示该边导致成环；否则将较小集合并入较大集合并返回 true。
// 按 edges 顺序逐条合并，遇到的第一条使 union 返回 false 的边即为环中最后出现的冗余边。
//
// 【图示推演】
// 示例：edges = [[1,2], [2,3], [3,4], [1,4], [1,5]]（0-based：0..4）
// 初始 p = [0,1,2,3,4], size = [1,1,1,1,1]
// 1) [1,2] -> 合并 {0,1}，size=2
// 2) [2,3] -> 合并 {0,1,2}，size=3
// 3) [3,4] -> 合并 {0,1,2,3}，size=4
// 4) [1,4] -> find(0) 与 find(3) 根相同，union 返回 false -> 返回 [1,4]
//
// 【复杂度分析】
// - 时间复杂度：O(n * alpha(n))，其中 alpha 为反阿克曼函数，可视为近似 O(n)。
// - 空间复杂度：O(n)，维护父节点数组 p 与集合大小数组 size。
// ============================================================================

type unionFind struct {
	p, size []int
}

func newUnionFind(n int) *unionFind {
	// 初始化父切片 p 与连通分量大小切片 size
	p := make([]int, n)
	size := make([]int, n)
	for i := range p {
		p[i] = i
		size[i] = 1
	}
	return &unionFind{p, size}
}

func (uf *unionFind) find(x int) int {
	// 递归路径压缩，使查询节点直接指向树根
	if uf.p[x] != x {
		uf.p[x] = uf.find(uf.p[x])
	}
	return uf.p[x]
}

func (uf *unionFind) union(a, b int) bool {
	pa, pb := uf.find(a), uf.find(b)
	// 同一连通分量内再连边会成环，返回 false
	if pa == pb {
		return false
	}
	// 按集合大小合并，将较小树挂到较大树根节点下
	if uf.size[pa] > uf.size[pb] {
		uf.p[pb] = pa
		uf.size[pa] += uf.size[pb]
	} else {
		uf.p[pa] = pb
		uf.size[pb] += uf.size[pa]
	}
	return true
}

func findRedundantConnection(edges [][]int) []int {
	uf := newUnionFind(len(edges))
	for i := 0; ; i++ {
		// 逐边尝试合并，首次失败即返回当前冗余边
		if !uf.union(edges[i][0]-1, edges[i][1]-1) {
			return edges[i]
		}
	}
}
