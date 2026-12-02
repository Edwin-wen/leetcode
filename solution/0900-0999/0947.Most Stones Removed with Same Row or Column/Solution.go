// ============================================================================
// 947. 移除最多的同行或同列石头 - 方法一：并查集
// 【算法思路】
// 同行或同列的石头可以相互连通，同一个连通块内最终只需保留 1 块石头，其余石头均可按生成树叶子顺序依次移除，因此最大移除数等于总石头数减去连通分量数。
// 枚举所有石头对 (i, j)，若同行或同列则在并查集中执行按秩合并；每成功合并一次，连通分量数减少 1，可移除石头数增加 1，累加成功合并次数即为答案。
// 【图示推演】
// 例：stones = [[0,0], [0,1], [1,0], [2,2]]（共 4 块石头）
// 石0(0,0) 与 石1(0,1) 同行 -> 合并，ans=1
// 石0(0,0) 与 石2(1,0) 同列 -> 合并，ans=2
// 石3(2,2) 与其余均不同行同列 -> 独立连通块，最终 ans=2（4 - 2 = 2）。
// 【复杂度分析】
// 时间复杂度：O(n^2 * alpha(n))，枚举石头对并查集合并。空间复杂度：O(n)。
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
	// 按秩（集合大小）合并两个连通分量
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
	n := len(stones)
	uf := newUnionFind(n)
	for i, s1 := range stones {
		for j, s2 := range stones[:i] {
			// 若两石头同行或同列则合并，成功合并次数即最大移除数
			if s1[0] == s2[0] || s1[1] == s2[1] {
				if uf.union(i, j) {
					ans++
				}
			}
		}
	}
	return
}