// ============================================================================
// 1627. 带阈值的图连通性 - 方法一：并查集 + 调和级数枚举倍数
// 【算法思路】
// 若两座城市存在大于 threshold 的公因数 z，则它们必然同为 z 的倍数；因此只需对每个 z ∈ (threshold, n]，将 z 与它的所有倍数 2z, 3z, ... 在并查集中合并，即可完整建立图的连通分量。
// 预处理完成后，对每个查询 [a, b]，只需在并查集中判断 find(a) == find(b) 即可在近乎 O(1) 时间内回答是否连通。
// 【图示推演】
// 以 n = 6, threshold = 2 为例：
// 枚举 z = 3：合并 (3, 6)；z = 4, 5, 6 无 <= 6 的更大倍数
// 连通块：{1}, {2}, {3, 6}, {4}, {5}
// 查询 [1,4]->false, [2,5]->false, [3,6]->true
// 【复杂度分析】
// 时间复杂度：O((n log n + q) * α(n))，枚举倍数的总次数为调和级数 O(n log n)，q 为查询数。
// 空间复杂度：O(n)，并查集父指针与秩数组占用 O(n) 空间。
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
		// 路径压缩优化并查集查找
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

func areConnected(n int, threshold int, queries [][]int) []bool {
	uf := newUnionFind(n + 1)
	// 枚举大于 threshold 的公因数 a 及其倍数并合并
	for a := threshold + 1; a <= n; a++ {
		for b := a + a; b <= n; b += a {
			uf.union(a, b)
		}
	}
	ans := make([]bool, len(queries))
	for i, q := range queries {
		// 通过根节点是否相同判断两座城市是否连通
		ans[i] = uf.find(q[0]) == uf.find(q[1])
	}
	return ans
}