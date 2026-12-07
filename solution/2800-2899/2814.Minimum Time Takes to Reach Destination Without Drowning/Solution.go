// ============================================================================
// 2814. 避免淹死并到达目的地的最短时间 - 方法一：两次 BFS
//
// 【算法思路】
// 第一次多源 BFS：将所有初始水域 '*' 入队，向空地 '.' 与起点 'S' 扩散，计算出每个格子被洪水淹没的最早时刻 g[i][j]（终点 'D' 不会被淹，保持无穷大）。
// 第二次单源 BFS：从起点 'S' 出发，按层推进时间 t；若某格为终点 'D' 则直接返回当前时刻 t。
// 扩展邻格 (x, y) 时，仅当其为空地或终点、未访问过、且满足 g[x][y] > t + 1（人到达时水尚未淹到）才允许入队。
//
// 【图示推演】
// land = [[D, ., *], [., ., .], [., S, .]]
// 第一次 BFS 得被淹时刻 g:
//   [inf, 1, 0]
//   [  3, 2, 1]
//   [  4, 3, 2]
// 第二次 BFS 从 S(2,1) 出发: (2,1)t=0 -> (2,0)t=1 -> (1,0)t=2 -> D(0,0)t=3
// 沿途均满足 t < g[i][j]，最短时间为 3
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m, n 分别为网格的行数和列数。
// ============================================================================

func minimumSeconds(land [][]string) int {
	m, n := len(land), len(land[0])
	vis := make([][]bool, m)
	g := make([][]int, m)
	q := [][2]int{}
	var si, sj int
	for i, row := range land {
		vis[i] = make([]bool, n)
		g[i] = make([]int, n)
		for j := range g[i] {
			g[i][j] = 1 << 30
		}
		for j, c := range row {
			if c == "*" {
				q = append(q, [2]int{i, j})
			} else if c == "S" {
				si, sj = i, j
			}
		}
	}
	dirs := [5]int{-1, 0, 1, 0, -1}
	for t := 0; len(q) > 0; t++ {
		for k := len(q); k > 0; k-- {
			p := q[0]
			q = q[1:]
			i, j := p[0], p[1]
			// 多源 BFS 记录每个格子被洪水淹没的最早时刻 t
			g[i][j] = t
			for d := 0; d < 4; d++ {
				x, y := i+dirs[d], j+dirs[d+1]
				if x >= 0 && x < m && y >= 0 && y < n && !vis[x][y] {
					empty := land[x][y] == "."
					start := land[x][y] == "S"
					if empty || start {
						vis[x][y] = true
						q = append(q, [2]int{x, y})
					}
				}
			}
		}
	}
	q = append(q, [2]int{si, sj})
	vis = make([][]bool, m)
	for i := range vis {
		vis[i] = make([]bool, n)
	}
	vis[si][sj] = true
	for t := 0; len(q) > 0; t++ {
		for k := len(q); k > 0; k-- {
			p := q[0]
			q = q[1:]
			i, j := p[0], p[1]
			// 第二次 BFS 首次到达终点 D 时即为最短安全时间
			if land[i][j] == "D" {
				return t
			}
			for d := 0; d < 4; d++ {
				x, y := i+dirs[d], j+dirs[d+1]
				// 仅当到达时刻 t + 1 严格早于该格被淹时刻 g[x][y] 时才可通行
				if x >= 0 && x < m && y >= 0 && y < n && !vis[x][y] && g[x][y] > t+1 {
					empty := land[x][y] == "."
					dest := land[x][y] == "D"
					if empty || dest {
						vis[x][y] = true
						q = append(q, [2]int{x, y})
					}
				}
			}
		}
	}
	return -1
}