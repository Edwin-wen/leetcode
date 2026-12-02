// ============================================================================
// 2392. 给定条件下构造矩阵 - 方法一：拓扑排序
// 【算法思路】
// 行约束与列约束相互独立：每个条件 [a, b] 可视为有向边 a -> b，表示数字 a 必须排在数字 b 之前。
// 分别对 rowConditions 和 colConditions 进行 Kahn 拓扑排序，得到长度为 k 的合法行序列 row 与列序列 col；若任一拓扑序列长度不足 k（存在环），则无解返回空矩阵；否则将每个数字 v 填入其对应的 (行号, 列号) 位置。
// 【图示推演】
// 以 k = 3, rowConditions = [[1,2],[3,2]], colConditions = [[2,1],[3,2]] 为例：
//   行拓扑排序：3 -> 1 -> 2  (行号：3在第0行, 1在第1行, 2在第2行)
//   列拓扑排序：3 -> 2 -> 1  (列号：3在第0列, 2在第1列, 1在第2列)
//   构造 3x3 矩阵：ans[0][0]=3, ans[1][2]=1, ans[2][1]=2
// 【复杂度分析】
// 时间复杂度：O(k^2 + n + m)，拓扑排序耗时 O(k + n + m)，构造 k x k 矩阵耗时 O(k^2)。
// 空间复杂度：O(k + n + m)（不含返回矩阵），用于存储邻接表、入度数组与队列。
// ============================================================================

func buildMatrix(k int, rowConditions [][]int, colConditions [][]int) [][]int {
	f := func(cond [][]int) []int {
		g := make([][]int, k+1)
		indeg := make([]int, k+1)
		for _, e := range cond {
			a, b := e[0], e[1]
			// 构建有向边 a -> b 并累加节点 b 的入度
			g[a] = append(g[a], b)
			indeg[b]++
		}
		q := []int{}
		for i, v := range indeg[1:] {
			if v == 0 {
				q = append(q, i+1)
			}
		}
		res := []int{}
		for len(q) > 0 {
			for n := len(q); n > 0; n-- {
				i := q[0]
				q = q[1:]
				res = append(res, i)
				for _, j := range g[i] {
					indeg[j]--
					// Kahn 拓扑排序：后继节点入度减为 0 时入队
					if indeg[j] == 0 {
						q = append(q, j)
					}
				}
			}
		}
		if len(res) == k {
			return res
		}
		return []int{}
	}

	row := f(rowConditions)
	col := f(colConditions)
	if len(row) == 0 || len(col) == 0 {
		return [][]int{}
	}
	m := make([]int, k+1)
	for i, v := range col {
		// 映射每个数字对应的列下标
		m[v] = i
	}
	ans := make([][]int, k)
	for i := range ans {
		ans[i] = make([]int, k)
	}
	for i, v := range row {
		// 按行拓扑序填入矩阵对应坐标
		ans[i][m[v]] = v
	}
	return ans
}