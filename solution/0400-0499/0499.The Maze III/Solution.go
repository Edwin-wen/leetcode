// ============================================================================
// 499. 迷宫 III - 方法一：广度优先搜索（最短距离 + 最小字典序路径）
//
// 【算法思路】
// 与迷宫问题不同，本题球滚动途中若经过洞口 (rh, ch) 会立即掉入停止，且需要同时最小化滚动步数并在步数相同时最小化方向串字典序。
// 使用 BFS（松弛更新）维护到达各停靠格的最短步数 dist[x][y] 与最优方向串 path[x][y]；当发现更短步数或同距离更小字典序路径时更新状态，且未落入洞口才继续入队扩展。
//
// 【图示推演】
// 从 (i, j) 尝试方向 d：(x, y) 持续沿 (a, b) 滚动直到撞墙或遇洞 (x==rh && y==ch)
// 若新步数 step < dist[x][y] 或 (step == dist[x][y] && path[i][j]+d < path[x][y])：
//   更新 dist[x][y] = step, path[x][y] = path[i][j] + d
//   仅当 (x, y) != hole 时才入队；结束时若洞口未更新则返回 「impossible」
//
// 【复杂度分析】
// 时间复杂度 O(mn * max(m, n))（最坏松弛次数受状态最短路约束），空间复杂度 O(mn)。
// ============================================================================

func findShortestWay(maze [][]int, ball []int, hole []int) string {
	m, n := len(maze), len(maze[0])
	r, c := ball[0], ball[1]
	rh, ch := hole[0], hole[1]
	q := [][]int{[]int{r, c}}
	dist := make([][]int, m)
	path := make([][]string, m)
	for i := range dist {
		dist[i] = make([]int, n)
		path[i] = make([]string, n)
		for j := range dist[i] {
			dist[i][j] = math.MaxInt32
			path[i][j] = ""
		}
	}
	dist[r][c] = 0
	dirs := map[string][]int{"u": {-1, 0}, "d": {1, 0}, "l": {0, -1}, "r": {0, 1}}
	for len(q) > 0 {
		p := q[0]
		q = q[1:]
		i, j := p[0], p[1]
		for d, dir := range dirs {
			a, b := dir[0], dir[1]
			x, y := i, j
			step := dist[i][j]
			// 沿方向 (a, b) 滚到墙壁前或掉进洞口为止
			for x+a >= 0 && x+a < m && y+b >= 0 && y+b < n && maze[x+a][y+b] == 0 && (x != rh || y != ch) {
				x += a
				y += b
				step++
			}
			// 当距离更优或同距离字典序更小时更新最优路径
			if dist[x][y] > step || (dist[x][y] == step && (path[i][j]+d) < path[x][y]) {
				dist[x][y] = step
				path[x][y] = path[i][j] + d
				// 未进洞时才将新停靠位置入队
				if x != rh || y != ch {
					q = append(q, []int{x, y})
				}
			}
		}
	}
	if path[rh][ch] == "" {
		return "impossible"
	}
	return path[rh][ch]
}
