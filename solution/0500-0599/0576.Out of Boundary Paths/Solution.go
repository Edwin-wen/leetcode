// ============================================================================
// 576. 出界的路径数 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j, k) 表示球位于 (i, j) 且最多还能移动 k 步时，移出网格边界的路径数。
// 若当前位置已越界且 k >= 0，说明成功出界计 1 条路径；否则若仍在网格内但 k <= 0，计 0。
// 通过记忆化缓存状态 (i, j, k)，向四个方向转移并对 10^9 + 7 取模。
//
// 【图示推演】
//   m=2, n=2, maxMove=2, 起点 (0,0):
//   k=2: (0,0) 出界 2 条 (-1,0), (0,-1); 内部转移到 (1,0), (0,1) 且 k=1
//   k=1: (1,0) 出界 2 条 (2,0), (1,-1); (0,1) 出界 2 条 (-1,1), (0,2)
//   合计出界路径数 = 2 + 2 + 2 = 6
//
// 【复杂度分析】
// 时间复杂度 O(m * n * maxMove)，空间复杂度 O(m * n * maxMove)。
// ============================================================================

func findPaths(m int, n int, maxMove int, startRow int, startColumn int) int {
	f := make([][][]int, m)
	for i := range f {
		f[i] = make([][]int, n)
		for j := range f[i] {
			f[i][j] = make([]int, maxMove+1)
			for k := range f[i][j] {
				f[i][j][k] = -1
			}
		}
	}
	const mod int = 1e9 + 7
	var dfs func(int, int, int) int
	dirs := [5]int{-1, 0, 1, 0, -1}
	dfs = func(i, j, k int) int {
		// 坐标超出 [0, m) x [0, n) 范围说明已移出边界
		if i < 0 || i >= m || j < 0 || j >= n {
			if k >= 0 {
				return 1
			}
			return 0
		}
		if k <= 0 {
			return 0
		}
		// 已计算过的三元组状态直接读取缓存
		if f[i][j][k] != -1 {
			return f[i][j][k]
		}
		ans := 0
		// 遍历上下左右四个方向累加剩余 k-1 步的出界方案数
		for d := 0; d < 4; d++ {
			x, y := i+dirs[d], j+dirs[d+1]
			ans = (ans + dfs(x, y, k-1)) % mod
		}
		f[i][j][k] = ans
		return ans
	}
	return dfs(startRow, startColumn, maxMove)
}
