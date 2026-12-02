// ============================================================================
// 490. 迷宫 - 方法二：广度优先搜索（BFS）
//
// 【算法思路】
// 与 DFS 相同，仅将「停靠点」视作图中的节点。将起点加入队列并标记已访问，每次出队后向四个方向一直滚动到墙前。
// 若某个方向滚动停下后恰好到达 destination 可立即返回 true；否则若该停靠点尚未访问，则标记并入队继续扩展。
//
// 【图示推演】
// 队列初始：[start]，vis[start] = true
// 出队 (i, j) -> 枚举 4 个方向沿空地滚动至墙前停靠点 (x, y)
// 若 (x, y) == destination -> 提前返回 true
// 否则若 !vis[x][y] -> 标记 vis[x][y]=true 并入队；队列空仍未到则返回 false
//
// 【复杂度分析】
// 时间复杂度 O(mn(m + n))，空间复杂度 O(mn)。
// ============================================================================

func hasPath(maze [][]int, start []int, destination []int) bool {
	m, n := len(maze), len(maze[0])
	vis := make([][]bool, m)
	for i := range vis {
		vis[i] = make([]bool, n)
	}
	vis[start[0]][start[1]] = true
	q := [][]int{start}
	dirs := []int{-1, 0, 1, 0, -1}
	for len(q) > 0 {
		i, j := q[0][0], q[0][1]
		q = q[1:]
		for k := 0; k < 4; k++ {
			x, y := i, j
			a, b := dirs[k], dirs[k+1]
			// 模拟球沿方向 (a, b) 一直滚到障碍物前
			for x+a >= 0 && x+a < m && y+b >= 0 && y+b < n && maze[x+a][y+b] == 0 {
				x += a
				y += b
			}
			// 在终点处停下则立刻返回 true
			if x == destination[0] && y == destination[1] {
				return true
			}
			// 未访问的新停靠点标记并压入 BFS 队列
			if !vis[x][y] {
				vis[x][y] = true
				q = append(q, []int{x, y})
			}
		}
	}
	return false
}