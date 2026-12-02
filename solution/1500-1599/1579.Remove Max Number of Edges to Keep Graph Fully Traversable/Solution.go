// ============================================================================
// 1579. 保证图可完全遍历 - 方法一：贪心 + 并查集
//
// 【算法思路】
// 1. 类型 3 公共边可同时连通 Alice 与 Bob 两张图，性价比高于独占边，因此贪心优先处理所有类型 3 边。
// 2. 使用两个并查集 ufa、ufb 分别维护 Alice 与 Bob 的连通分量数：遍历类型 3 边，若两端已连通则该边冗余（ans 加 1），否则在两个并查集中同步合并。
// 3. 再遍历类型 1 与类型 2 边，分别在 ufa、ufb 中尝试合并，若两端已连通则计数删除；最后仅当 ufa.cnt == 1 且 ufb.cnt == 1 时返回 ans，否则返回 -1。
//
// 【图示推演】
// n = 4, edges = [[3,1,2],[3,2,3],[1,1,3],[1,2,4],[1,1,2],[2,3,4]]
// 公共边(type=3): 合并 (1,2),(2,3) -> ufa, ufb 连通块均为 {1,2,3}, {4}
// 独占边(type=1): (1,3)已连通->删; (2,4)合并->ufa连通; (1,2)已连通->删 (ans=2)
// 独占边(type=2): (3,4)合并->ufb连通 -> 双方连通块数均为 1，返回 2
//
// 【复杂度分析】
// - 时间复杂度：O(m * α(n))，其中 m 为边数，n 为节点数，α 为反阿克曼函数。
// - 空间复杂度：O(n)，两个并查集各需 O(n) 空间。
// ============================================================================

type unionFind struct {
	p, size []int
	cnt     int
}

func newUnionFind(n int) *unionFind {
	p := make([]int, n)
	size := make([]int, n)
	for i := range p {
		p[i] = i
		size[i] = 1
	}
	return &unionFind{p, size, n}
}

func (uf *unionFind) find(x int) int {
	if uf.p[x] != x {
		uf.p[x] = uf.find(uf.p[x])
	}
	return uf.p[x]
}

func (uf *unionFind) union(a, b int) bool {
	pa, pb := uf.find(a-1), uf.find(b-1)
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
	uf.cnt--
	return true
}

func maxNumEdgesToRemove(n int, edges [][]int) (ans int) {
	ufa := newUnionFind(n)
	ufb := newUnionFind(n)
	for _, e := range edges {
		t, u, v := e[0], e[1], e[2]
		// 优先处理类型 3 公共边：若两端尚未连通则双方同时合并，否则计为可删除
		if t == 3 {
			if ufa.union(u, v) {
				ufb.union(u, v)
			} else {
				ans++
			}
		}
	}
	for _, e := range edges {
		t, u, v := e[0], e[1], e[2]
		// 处理类型 1（Alice）与类型 2（Bob）独占边，已连通则冗余可删
		if t == 1 && !ufa.union(u, v) {
			ans++
		}
		if t == 2 && !ufb.union(u, v) {
			ans++
		}
	}
	// 仅当 Alice 与 Bob 的图均完全连通（连通分量数为 1）时有解
	if ufa.cnt == 1 && ufb.cnt == 1 {
		return
	}
	return -1
}