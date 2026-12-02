// ============================================================================
// 1254. 统计封闭岛屿的数目 - 方法二：并查集
//
// 【算法思路】
// 使用大小为 m * n + 1 的并查集维护陆地连通块，额外引入编号为 m * n 的虚拟节点代表「网格边界」。
// 第一遍遍历网格：若格子 (i, j) 位于边界，将其与虚拟节点 m * n 合并；若 (i, j) 为陆地，将其与下方、右方相邻的陆地合并。
// 第二遍遍历网格：对于每个陆地格子，若其所在集合的根节点恰好是它自身（说明既未与虚拟边界节点合并，又仅对每个内部连通块计数一次），则封闭岛屿数加 1。
//
// 【图示推演】
// 边界格子 -> 全部 union 到虚拟节点 m*n
// 内部陆地连通块 -> 仅内部互相 union，根为其内部某一陆地格
// 统计满足 grid[i][j]==0 且 find(i*n+j)==i*n+j 的格子数即为封闭岛屿数
//
// 【复杂度分析】
// 时间复杂度：O(m * n * alpha(m * n))，其中 alpha 为阿克曼反函数。
// 空间复杂度：O(m * n)，用于存储并查集父节点与集合大小数组。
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

func (uf *unionFind) union(a, b int) {
	pa, pb := uf.find(a), uf.find(b)
	if pa != pb {
		if uf.size[pa] > uf.size[pb] {
			uf.p[pb] = pa
			uf.size[pa] += uf.size[pb]
		} else {
			uf.p[pa] = pb
			uf.size[pb] += uf.size[pa]
		}
	}
}

func closedIsland(grid [][]int) (ans int) {
	m, n := len(grid), len(grid[0])
	uf := newUnionFind(m*n + 1)
	for i, row := range grid {
		for j, v := range row {
			if i == 0 || i == m-1 || j == 0 || j == n-1 {
				// 将边界格子与虚拟节点 m*n 连通
				uf.union(i*n+j, m*n)
			}
			if v == 0 {
				if i+1 < m && grid[i+1][j] == 0 {
					// 合并相邻的陆地格子
					uf.union(i*n+j, (i+1)*n+j)
				}
				if j+1 < n && grid[i][j+1] == 0 {
					uf.union(i*n+j, i*n+j+1)
				}
			}
		}
	}
	for i, row := range grid {
		for j, v := range row {
			// 统计根节点等于自身的陆地，即为封闭岛屿数目
			if v == 0 && uf.find(i*n+j) == i*n+j {
				ans++
			}
		}
	}
	return
}