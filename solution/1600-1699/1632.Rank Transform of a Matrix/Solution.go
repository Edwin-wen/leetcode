// ============================================================================
// 1632. 矩阵转换后的排名 - 方法一：按值分组排序 + 并查集
// 【题目描述】
// 给你一个 m x n 的矩阵 matrix ，请你返回一个新的矩阵 answer ，其中 answer[row][col] 是 matrix[row][col] 的排名。
//
// 每个元素的 排名 是一个整数，表示这个元素相对于其他元素的大小关系，它按照如下规则计算：
//
// - 排名是从 1 开始的一个整数。
//
// - 如果两个元素 p 和 q 在 同一行 或者 同一列 ，那么：
//
// - 如果 p < q ，那么 rank(p) < rank(q)
//
// - 如果 p == q ，那么 rank(p) == rank(q)
//
// - 如果 p > q ，那么 rank(p) > rank(q)
//
// - 排名 需要越 小 越好。
//
// 题目保证按照上面规则 answer 数组是唯一的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：matrix = [[1,2],[3,4]]
// 输出：[[1,2],[2,3]]
// 解释：
// matrix[0][0] 的排名为 1 ，因为它是所在行和列的最小整数。
// matrix[0][1] 的排名为 2 ，因为 matrix[0][1] > matrix[0][0] 且 matrix[0][0] 的排名为 1 。
// matrix[1][0] 的排名为 2 ，因为 matrix[1][0] > matrix[0][0] 且 matrix[0][0] 的排名为 1 。
// matrix[1][1] 的排名为 3 ，因为 matrix[1][1] > matrix[0][1]， matrix[1][1] > matrix[1][0] 且 matrix[0][1] 和 matrix[1][0] 的排名都为 2 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：matrix = [[7,7],[7,7]]
// 输出：[[1,1],[1,1]]
//
// 示例 3：
//
// [图示见题面]
//
// 输入：matrix = [[20,-21,14],[-19,4,19],[22,-47,24],[-19,4,19]]
// 输出：[[4,2,3],[1,3,4],[5,1,6],[1,3,4]]
//
// 提示：
//
// - m == matrix.length
//
// - n == matrix[i].length
//
// - 1 <= m, n <= 500
//
// - -10^9 <= matrix[row][col] <= 10^9
//
// 【算法思路】
// 若所有元素互不相同，按值从小到大贪心赋秩即可：每个格子的秩为所在行和列已有最大秩加 1。当存在相同元素时，同行或同列的相同元素必须拥有相同秩，且会通过行列关系产生连锁传递。
// 将矩阵元素按值分组并升序处理：对同一数值的所有位置 (i, j)，在并查集中合并行节点 i 与列节点 j + m，使连锁同值格子归入同一连通块；每个连通块共享其覆盖所有行、列的最大已有秩加 1，更新 ans、rowMax、colMax 后重置本轮用过的并查集节点。
// 【图示推演】
// 以 matrix = [[1, 2], [3, 4]] 为例：
// 值 1 在 (0,0)：rowMax[0]=0, colMax[0]=0 -> rank = 1, 更新 rowMax[0]=1, colMax[0]=1
// 值 2 在 (0,1)：max(rowMax[0]=1, colMax[1]=0) + 1 = 2；值 3 在 (1,0)：max(0, 1) + 1 = 2
// 值 4 在 (1,1)：max(rowMax[1]=2, colMax[1]=2) + 1 = 3 -> 结果 [[1,2],[2,3]]
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，按元素值排序耗时 O(mn log(mn))，每轮并查集操作与重置均摊近 O(1)。
// 空间复杂度：O(mn)，存储按值分组的坐标表、并查集与行列最大秩数组。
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

func (uf *unionFind) reset(x int) {
	uf.p[x] = x
	uf.size[x] = 1
}

func matrixRankTransform(matrix [][]int) [][]int {
	m, n := len(matrix), len(matrix[0])
	type pair struct{ i, j int }
	d := map[int][]pair{}
	for i, row := range matrix {
		for j, v := range row {
			d[v] = append(d[v], pair{i, j})
		}
	}
	rowMax := make([]int, m)
	colMax := make([]int, n)
	ans := make([][]int, m)
	for i := range ans {
		ans[i] = make([]int, n)
	}
	vs := []int{}
	for v := range d {
		vs = append(vs, v)
	}
	sort.Ints(vs)
	uf := newUnionFind(m + n)
	rank := make([]int, m+n)
	for _, v := range vs {
		ps := d[v]
		for _, p := range ps {
			// 合并当前数值格子的行 i 与偏移列 j+m，构建同值连通块
			uf.union(p.i, p.j+m)
		}
		for _, p := range ps {
			i, j := p.i, p.j
			// 汇总每个连通块覆盖的所有行与列的历史最大秩
			rank[uf.find(i)] = max(rank[uf.find(i)], max(rowMax[i], colMax[j]))
		}
		for _, p := range ps {
			i, j := p.i, p.j
			// 为连通块内所有格子统一赋新秩并更新行列最大值
			ans[i][j] = 1 + rank[uf.find(i)]
			rowMax[i], colMax[j] = ans[i][j], ans[i][j]
		}
		for _, p := range ps {
			uf.reset(p.i)
			uf.reset(p.j + m)
		}
	}
	return ans
}