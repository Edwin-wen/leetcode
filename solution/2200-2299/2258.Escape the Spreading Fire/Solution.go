// ============================================================================
// 2258. 逃离火灾 - 方法一：二分答案 + 多源 BFS
// 【算法思路】
// 若在起点停留 t 分钟后仍能安全到达终点，则停留更短时间也一定可行，答案具有单调性，可在 [-1, m * n] 上二分最大停留时间。
// 判定 check(t)：先用多源 BFS 让火蔓延 t 分钟（若起点着火则直接失败）；随后人与火按分钟同步 BFS——每轮人先向未着火的相邻草地扩展一层，若到达安全屋 (m-1, n-1) 立即返回 true（允许与火同分钟抵达终点），本层结束后火再蔓延一分钟。
// 若二分结果 l == m * n，说明停留任意久都能到达，按题意返回 10^9；否则返回 l。
// 【图示推演】
// 二分上界 r = m * n, 下界 l = -1：
//   check(mid):
//     1. 火队列 q1 先执行 mid 次 spread -> 若 fire[0][0] 则返回 false
//     2. 人队列 q2 从 (0,0) 出发：每轮先扩展人一层（先跳过已着火格子，抵达 (m-1,n-1) 即成功），再执行一次 spread(q1)
//   若 l == m * n 返回 10^9，否则返回 l。
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，二分次数 O(log(mn))，每次 check 的 BFS 复杂度为 O(mn)。
// 空间复杂度：O(mn)，用于存储火势标记数组、访问标记数组及 BFS 队列。
// ============================================================================

func maximumMinutes(grid [][]int) int {
	m, n := len(grid), len(grid[0])
	fire := make([][]bool, m)
	vis := make([][]bool, m)
	dirs := [5]int{-1, 0, 1, 0, -1}
	for i := range fire {
		fire[i] = make([]bool, n)
		vis[i] = make([]bool, n)
	}
	l, r := -1, m*n
	// spread：将当前着火边界向外扩散一分钟
	spread := func(q [][2]int) [][2]int {
		nq := [][2]int{}
		for len(q) > 0 {
			p := q[0]
			q = q[1:]
			for k := 0; k < 4; k++ {
				x, y := p[0]+dirs[k], p[1]+dirs[k+1]
				if x >= 0 && x < m && y >= 0 && y < n && !fire[x][y] && grid[x][y] == 0 {
					fire[x][y] = true
					nq = append(nq, [2]int{x, y})
				}
			}
		}
		return nq
	}
	check := func(t int) bool {
		for i := range fire {
			for j := range fire[i] {
				fire[i][j] = false
				vis[i][j] = false
			}
		}
		q1 := [][2]int{}
		for i := 0; i < m; i++ {
			for j := 0; j < n; j++ {
				if grid[i][j] == 1 {
					q1 = append(q1, [2]int{i, j})
					fire[i][j] = true
				}
			}
		}
		// 先让火蔓延 t 分钟模拟在起点停留
		for ; t > 0 && len(q1) > 0; t-- {
			q1 = spread(q1)
		}
		q2 := [][2]int{{0, 0}}
		vis[0][0] = true
		// 人与火同步按层 BFS：人先扩展一层，随后火再扩散一分钟
		for ; len(q2) > 0; q1 = spread(q1) {
			for d := len(q2); d > 0; d-- {
				p := q2[0]
				q2 = q2[1:]
				if fire[p[0]][p[1]] {
					continue
				}
				for k := 0; k < 4; k++ {
					x, y := p[0]+dirs[k], p[1]+dirs[k+1]
					if x >= 0 && x < m && y >= 0 && y < n && !fire[x][y] && !vis[x][y] && grid[x][y] == 0 {
						if x == m-1 && y == n-1 {
							return true
						}
						vis[x][y] = true
						q2 = append(q2, [2]int{x, y})
					}
				}
			}
		}
		return false
	}
	for l < r {
		mid := (l + r + 1) >> 1
		if check(mid) {
			l = mid
		} else {
			r = mid - 1
		}
	}
	// 若停留 m*n 分钟仍可行，返回 1e9
	if l == m*n {
		return int(1e9)
	}
	return l
}