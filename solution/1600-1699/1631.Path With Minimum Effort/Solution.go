// ============================================================================
// 1631. 最小体力消耗路径 - 方法一：Kruskal 思想 + 并查集
// 【算法思路】
// 将每个格子视为图的顶点，相邻两格的高度差绝对值视为无向边权，问题等价于求起点 (0, 0) 到终点 (m-1, n-1) 的最小瓶颈路径。
// 收集所有向右、向下的相邻边并按边权升序排序，依次用并查集合并边的两端点；一旦起点 0 与终点 m*n-1 首次连通，当前加入的边权即为最小体力消耗值。
// 【图示推演】
// 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
// 边权 0：(0,1)-(0,2), (0,2)-(1,2) 合并
// 边权 1：(0,0)-(0,1) 合并
// 边权 2：(0,0)-(1,0), (1,0)-(2,0), (2,0)-(2,1), (2,1)-(2,2) 合并 -> 起点与终点连通，返回 2
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，边数约为 2mn，排序耗时 O(mn log(mn))。
// 空间复杂度：O(mn)，存储边集与并查集数组。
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
	if uf.size[pa] > uf.size[pb] {
		uf.p[pb] = pa
		uf.size[pa] += uf.size[pb]
	} else {
		uf.p[pa] = pb
		uf.size[pb] += uf.size[pa]
	}
	return true
}

func (uf *unionFind) connected(a, b int) bool {
	return uf.find(a) == uf.find(b)
}

func minimumEffortPath(heights [][]int) int {
	m, n := len(heights), len(heights[0])
	edges := make([][3]int, 0, m*n*2)
	dirs := [3]int{0, 1, 0}
	for i, row := range heights {
		for j, h := range row {
			for k := 0; k < 2; k++ {
				x, y := i+dirs[k], j+dirs[k+1]
				if x >= 0 && x < m && y >= 0 && y < n {
					// 构建无向边：(高度差, 格子1, 格子2)
					edges = append(edges, [3]int{abs(h - heights[x][y]), i*n + j, x*n + y})
				}
			}
		}
	}
	// 按边权升序排序
	sort.Slice(edges, func(i, j int) bool { return edges[i][0] < edges[j][0] })
	uf := newUnionFind(m * n)
	for _, e := range edges {
		uf.union(e[1], e[2])
		// 起点与终点首次连通时返回当前边权
		if uf.connected(0, m*n-1) {
			return e[0]
		}
	}
	return 0
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}