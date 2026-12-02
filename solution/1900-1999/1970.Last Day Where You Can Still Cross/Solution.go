// ============================================================================
// 1970. 你能穿过矩阵的最后一天 - 方法一：二分查找 + BFS
//
// 【算法思路】
// 1. 陆地逐日被淹没，连通性具有单调性：若第 k 天能从顶行走到低行，则任意早于 k 的天数均可到达。
// 2. 在天数范围 [1, row * col] 上二分查找满足条件的最大天数 mid。
// 3. 判定函数 check(k)：将前 k 天被淹没的格子标记为水域 1，将顶行所有仍为陆地 0 的格子入队进行多源 BFS，若能到达底行（x == row - 1）则返回 true。
//
// 【图示推演】
// 示例：row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
//   二分 mid = 2：淹没 (0,0) 和 (1,0)，右列 (0,1)->(1,1) 仍连通 -> 可行，l = 2
//   二分 mid = 3：再淹没 (0,1)，顶行全为水 -> 不可行，r = 2
//   收敛返回 l = 2
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，其中 m、n 为矩阵行列数，二分 O(log(mn)) 次，每次 BFS 耗时 O(mn)。
// 空间复杂度：O(mn)，用于存储网格与 BFS 队列。
// ============================================================================

func latestDayToCross(row int, col int, cells [][]int) int {
	l, r := 1, len(cells)
	dirs := [5]int{-1, 0, 1, 0, -1}
	check := func(k int) bool {
		g := make([][]int, row)
		for i := range g {
			g[i] = make([]int, col)
		}
		for i := 0; i < k; i++ {
			// 标记前 k 天被淹没的格子为水域
			g[cells[i][0]-1][cells[i][1]-1] = 1
		}
		q := [][2]int{}
		for j := 0; j < col; j++ {
			// 将顶行所有陆地格子作为多源 BFS 起点入队
			if g[0][j] == 0 {
				g[0][j] = 1
				q = append(q, [2]int{0, j})
			}
		}
		for len(q) > 0 {
			x, y := q[0][0], q[0][1]
			q = q[1:]
			// 成功抵达底行，说明第 k 天仍可穿过矩阵
			if x == row-1 {
				return true
			}
			for i := 0; i < 4; i++ {
				nx, ny := x+dirs[i], y+dirs[i+1]
				if nx >= 0 && nx < row && ny >= 0 && ny < col && g[nx][ny] == 0 {
					g[nx][ny] = 1
					q = append(q, [2]int{nx, ny})
				}
			}
		}
		return false
	}
	for l < r {
		// 上取整二分查找最大的可行天数
		mid := (l + r + 1) >> 1
		if check(mid) {
			l = mid
		} else {
			r = mid - 1
		}
	}
	return l
}
