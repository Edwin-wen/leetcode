// ============================================================================
// 505. 迷宫 II - 方法一：BFS 最短路松弛
//
// 【算法思路】
// 球只能停在撞墙前的位置，因此图中的边代表一次连续滚动，权重为该次滚动经过的空地步数。
// 维护 dist[i][j] 记录从起点到达停靠点 (i, j) 的最短距离（初值设为无穷大，dist[si][sj] = 0）。BFS 出队后向四个方向一直滚到撞墙，记录滚动步数 k，若 k < dist[x][y] 则松弛更新并将 (x, y) 入队。
//
// 【图示推演】
// 以起点 (0, 4) 出发：
// dist[0][4] = 0，入队 [(0,4)]
// 向左滚 1 步停在 (0,3)：k=1 < dist[0][3](inf) -> 更新 dist[0][3]=1 并入队
// 后续若从另一路径以更短累计距离 k' 再次停在某点，仍会松弛更新 dist 并重新入队
//
// 【复杂度分析】
// 时间复杂度 O(mn * max(m, n))，空间复杂度 O(mn)。
// ============================================================================

func shortestDistance(maze [][]int, start []int, destination []int) int {
	m, n := len(maze), len(maze[0])
	dist := make([][]int, m)
	const inf = 1 << 30
	for i := range dist {
		dist[i] = make([]int, n)
		for j := range dist[i] {
			dist[i][j] = inf
		}
	}
	// 起点距离置 0 并入队开始松弛
	dist[start[0]][start[1]] = 0
	q := [][]int{start}
	dirs := [5]int{-1, 0, 1, 0, -1}
	for len(q) > 0 {
		p := q[0]
		q = q[1:]
		i, j := p[0], p[1]
		for d := 0; d < 4; d++ {
			x, y, k := i, j, dist[i][j]
			a, b := dirs[d], dirs[d+1]
			// 沿方向 (a, b) 持续滚动直至撞墙，同步递增步数 k
			for x+a >= 0 && x+a < m && y+b >= 0 && y+b < n && maze[x+a][y+b] == 0 {
				x, y, k = x+a, y+b, k+1
			}
			// 仅当新路径步数更短时更新距离并再次入队
			if k < dist[x][y] {
				dist[x][y] = k
				q = append(q, []int{x, y})
			}
		}
	}
	di, dj := destination[0], destination[1]
	if dist[di][dj] == inf {
		return -1
	}
	return dist[di][dj]
}