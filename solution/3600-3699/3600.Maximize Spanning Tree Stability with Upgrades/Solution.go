// ============================================================================
// 3600. 升级后最大生成树稳定性 - 方法一：二分查找 + 并查集
//
// 【算法思路】
// 生成树的稳定性是所有树边强度的最小值，具有单调性，因此可对答案稳定性 lim 进行二分查找。
// 先检验可行性与上界：将所有必选边加入并查集，若必选边成环则直接返回 -1，并记录必选边的最小强度 mn 作为二分上界；再加入所有边检查整图是否连通，不连通则返回 -1。
// 判定函数 check(lim) 中，先无代价合并所有强度 >= lim 的边，再最多消耗 k 次升级合并满足 2 * s >= lim 且能连通不同分量的边，最终判断连通分量数是否为 1。
//
// 【图示推演】
// 以 n = 3, edges = [[0,1,2,1], [1,2,3,0]], k = 1 为例：
// 必选边 [0,1] 强度 2 -> 上界 mn = 2，整图连通
// 二分检查 lim = 2：边 [0,1](2>=2) 与 [1,2](3>=2) 均无需升级即可连通全图 -> check(2) = true
// 最终返回最大稳定性 2
//
// 【复杂度分析】
// 时间复杂度 O((m * alpha(n) + n) * log M)，空间复杂度 O(n)，其中 n 为节点数，m 为边数，M 为边强度最大值。
// ============================================================================

type UnionFind struct {
	p    []int
	size []int
	cnt  int
}

func NewUnionFind(n int) *UnionFind {
	p := make([]int, n)
	size := make([]int, n)
	for i := range p {
		p[i] = i
		size[i] = 1
	}
	return &UnionFind{p, size, n}
}

func (uf *UnionFind) find(x int) int {
	if uf.p[x] != x {
		uf.p[x] = uf.find(uf.p[x])
	}
	return uf.p[x]
}

func (uf *UnionFind) union(a, b int) bool {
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
	uf.cnt--
	return true
}

var (
	N int
	E [][]int
	K int
)

func check(lim int) bool {
	uf := NewUnionFind(N)

	for _, e := range E {
		u, v, s := e[0], e[1], e[2]
		// 优先无代价合并所有原始强度已达到 lim 的边
		if s >= lim {
			uf.union(u, v)
		}
	}

	rem := K
	for _, e := range E {
		u, v, s := e[0], e[1], e[2]
		// 再利用至多 k 次升级机会，合并升级后满足 2*s >= lim 的边
		if s*2 >= lim && rem > 0 {
			if uf.union(u, v) {
				rem--
			}
		}
	}

	return uf.cnt == 1
}

func maxStability(n int, edges [][]int, k int) int {
	N = n
	E = edges
	K = k

	uf := NewUnionFind(n)
	mn := int(1e6)

	for _, e := range edges {
		u, v, s, must := e[0], e[1], e[2], e[3]
		if must == 1 {
			if s < mn {
				mn = s
			}
			// 必选边不能成环，且其最小强度 mn 决定稳定性的上界
			if !uf.union(u, v) {
				return -1
			}
		}
	}

	for _, e := range edges {
		uf.union(e[0], e[1])
	}

	if uf.cnt > 1 {
		return -1
	}

	l, r := 1, mn
	for l < r {
		// 在 [1, mn] 范围内二分查找最大可行稳定性
		mid := (l + r + 1) >> 1
		if check(mid) {
			l = mid
		} else {
			r = mid - 1
		}
	}

	return l
}
