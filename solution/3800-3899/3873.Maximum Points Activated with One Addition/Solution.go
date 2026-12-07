// ============================================================================
// 3873. 添加一个点后可激活的最大点数 - 方法一：并查集
//
// 【算法思路】
// 激活沿相同 x 坐标或相同 y 坐标传播，因此所有能互相激活的点构成一个连通分量。我们可以把每个点的 x 坐标和 y 坐标看作图中的节点，点 (x, y) 相当于在节点 x 与节点 y 之间连一条边。
// 为防止 x 坐标与 y 坐标的数值冲突，将所有 y 坐标统一加上偏移量 m = 3e9 后再放入哈希并查集（支持动态开点、路径压缩与按秩合并）。
// 合并完所有点后，统计每个连通分量包含的原始点数。新添加的一个点 (x0, y0) 最多能同时连接两个不同的连通分量，因此最大激活点数等于最大的两个连通分量点数之和再加 1（新点本身）。
//
// 【图示推演】
// 示例: points = [[2,2], [1,1], [3,3]]
//   并查集合并 (x, y + 3e9):
//     分量 A: {x=1, y=1+m} -> 点数 = 1
//     分量 B: {x=2, y=2+m} -> 点数 = 1
//     分量 C: {x=3, y=3+m} -> 点数 = 1
//   最大的两个分量大小 mx1 = 1, mx2 = 1
//   添加点 (1, 2) 可桥接分量 A 与分量 B -> 总激活点数 = 1 + 1 + 1 = 3
//
// 【复杂度分析】
// 时间复杂度：O(n * alpha(n))，其中 n 为点的数量，alpha 为反阿克曼函数。
// 空间复杂度：O(n)，并查集与连通分量计数表最多存储 O(n) 个坐标节点。
// ============================================================================

type UnionFind struct {
	p    map[int64]int64
	size map[int64]int
}

func NewUnionFind() *UnionFind {
	return &UnionFind{
		p:    map[int64]int64{},
		size: map[int64]int{},
	}
}

func (uf *UnionFind) find(x int64) int64 {
	if _, ok := uf.p[x]; !ok {
		uf.p[x] = x
		uf.size[x] = 1
	}
	if uf.p[x] != x {
		uf.p[x] = uf.find(uf.p[x])
	}
	return uf.p[x]
}

func (uf *UnionFind) union(a, b int64) bool {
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

func maxActivated(points [][]int) int {
	uf := NewUnionFind()
	m := int64(3e9)

	for _, p := range points {
		// 将 y 坐标加上偏移量 3e9 避免与 x 撞号并合并到同一分量
		uf.union(int64(p[0]), int64(p[1])+m)
	}

	cnt := map[int64]int{}
	for _, p := range points {
		// 统计每个连通分量中的点数
		root := uf.find(int64(p[0]))
		cnt[root]++
	}

	mx1, mx2 := 0, 0
	for _, x := range cnt {
		// 找出点数最大的两个连通分量大小 mx1 与 mx2
		if mx1 < x {
			mx2 = mx1
			mx1 = x
		} else if mx2 < x {
			mx2 = x
		}
	}

	// 新点桥接两个最大分量并计入自身
	return mx1 + mx2 + 1
}
