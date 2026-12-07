// ============================================================================
// 3548. 等和矩阵分割 II - 方法一：枚举分割线
// 【算法思路】
// 编写 check(g) 枚举所有水平分割线（将矩阵分为上部分 0..i 和下部分 i+1..m-1），并通过转置矩阵复用 check(rotate(grid)) 覆盖所有垂直分割线。
// 用 s1、s2 与哈希表 cnt1、cnt2 动态维护上下两部分的元素和与元素频次。若 s1 == s2 直接返回 true；否则设 diff = |s1 - s2|，在和较大的一侧查找是否存在值为 diff 的单元格。
// 为保证移除该单元格后该侧仍连通，需满足以下条件之一：(1) 该侧行数 > 1 且列数 > 1；(2) 该侧仅 1 行且 diff 位于该行首尾端点；(3) 该侧仅 1 列（n == 1）且 diff 位于该列首尾端点。
// 【图示推演】
// 以 grid = [[1, 2], [3, 4]] 为例：
// 1. 水平分割 i=0：上 [1,2] (s1=3)，下 [3,4] (s2=7)，diff = 4，下侧仅 1 行且右端 g[1][1]=4==diff -> 可移除 4 但需检查，实际上例转置后同样可切
// 2. 垂直分割（转置后 [[1,3],[2,4]]）：上 s1=4, 下 s2=6, diff=2，下侧 1 行且首端为 2 -> 移除后仍连通，返回 true
// 【复杂度分析】
// 时间复杂度：O(m * n)，水平和转置后各线性扫描一次矩阵。
// 空间复杂度：O(m * n)，哈希表与转置矩阵占用 O(m * n) 空间。
// ============================================================================

func canPartitionGrid(grid [][]int) bool {
	// 复用水平分割检查逻辑，转置矩阵以覆盖垂直分割
	return check(grid) || check(rotate(grid))
}

func check(g [][]int) bool {
	m, n := len(g), len(g[0])
	var s1, s2 int64

	cnt1 := map[int64]int{}
	cnt2 := map[int64]int{}

	for _, row := range g {
		for _, x := range row {
			v := int64(x)
			s2 += v
			cnt2[v]++
		}
	}

	for i := 0; i < m-1; i++ {
		// 逐行将元素从下部分转移到上部分并更新计数
		for _, x := range g[i] {
			v := int64(x)
			s1 += v
			s2 -= v
			cnt1[v]++
			cnt2[v]--
		}

		if s1 == s2 {
			return true
		}

		if s1 < s2 {
			diff := s2 - s1
			if cnt2[diff] > 0 {
				// 检查从下部分移除 diff 后的连通性条件（非单行单列或在边界端点）
				if (m-i-1 > 1 && n > 1) ||
					(i == m-2 && (int64(g[i+1][0]) == diff || int64(g[i+1][n-1]) == diff)) ||
					(n == 1 && (int64(g[i+1][0]) == diff || int64(g[m-1][0]) == diff)) {
					return true
				}
			}
		} else {
			diff := s1 - s2
			if cnt1[diff] > 0 {
				// 检查从上部分移除 diff 后的连通性条件
				if (i+1 > 1 && n > 1) ||
					(i == 0 && (int64(g[0][0]) == diff || int64(g[0][n-1]) == diff)) ||
					(n == 1 && (int64(g[0][0]) == diff || int64(g[i][0]) == diff)) {
					return true
				}
			}
		}
	}

	return false
}

func rotate(grid [][]int) [][]int {
	m, n := len(grid), len(grid[0])
	t := make([][]int, n)
	for i := range t {
		t[i] = make([]int, m)
	}
	for i := 0; i < m; i++ {
		for j := 0; j < n; j++ {
			t[j][i] = grid[i][j]
		}
	}
	return t
}
