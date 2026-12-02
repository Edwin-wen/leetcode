// ============================================================================
// 417. 太平洋大西洋水流问题 - 方法一：多源 BFS 逆流搜索
//
// 【算法思路】
// 正向从每个格子往低处流水需要重复探索大量公共路径。逆向思考：水只能从高处或等高处流向低处，因此从太平洋边界（左、上）和大西洋边界（右、下）各自出发，逆流向「高度不低于当前格」的邻格爬坡。
// 分别用队列 q1、q2 和访问矩阵 vis1、vis2 对两大洋执行多源广度优先搜索（BFS）。
// 搜索结束后，同时被 vis1[i][j] 和 vis2[i][j] 标记为 true 的单元格即为雨水可同时流向太平洋和大西洋的坐标。
//
// 【图示推演】
// 逆流规则：当前格 (x, y) -> 邻格 (nx, ny) 需满足 heights[nx][ny] >= heights[x][y]
//   太平洋边界 (上边 & 左边) ===多源 BFS===> 标记 vis1
//   大西洋边界 (下边 & 右边) ===多源 BFS===> 标记 vis2
//   最终答案 = { (i, j) | vis1[i][j] && vis2[i][j] }
//
// 【复杂度分析】
// 时间复杂度：O(mn)，两次 BFS 中每个单元格最多入队一次。
// 空间复杂度：O(mn)，两个布尔访问矩阵与队列最多存储 mn 个元素。
// ============================================================================

func pacificAtlantic(heights [][]int) [][]int {
	m, n := len(heights), len(heights[0])
	vis1 := make([][]bool, m)
	vis2 := make([][]bool, m)
	for i := range vis1 {
		vis1[i] = make([]bool, n)
		vis2[i] = make([]bool, n)
	}
	q1, q2 := [][2]int{}, [][2]int{}
	dirs := [5]int{-1, 0, 1, 0, -1}

	// 初始化左右两列边界：左列属太平洋，右列属大西洋
	for i := 0; i < m; i++ {
		q1 = append(q1, [2]int{i, 0})
		vis1[i][0] = true
		q2 = append(q2, [2]int{i, n - 1})
		vis2[i][n-1] = true
	}
	// 初始化上下两行边界：首行属太平洋，末行属大西洋
	for j := 0; j < n; j++ {
		q1 = append(q1, [2]int{0, j})
		vis1[0][j] = true
		q2 = append(q2, [2]int{m - 1, j})
		vis2[m-1][j] = true
	}

	bfs := func(q [][2]int, vis [][]bool) {
		for len(q) > 0 {
			x, y := q[0][0], q[0][1]
			q = q[1:]
			for k := 0; k < 4; k++ {
				nx, ny := x+dirs[k], y+dirs[k+1]
				// 逆流条件：邻格高度 >= 当前格高度且未标记访问
				if nx >= 0 && nx < m && ny >= 0 && ny < n &&
					!vis[nx][ny] && heights[nx][ny] >= heights[x][y] {
					vis[nx][ny] = true
					q = append(q, [2]int{nx, ny})
				}
			}
		}
	}

	bfs(q1, vis1)
	bfs(q2, vis2)

	var ans [][]int
	for i := 0; i < m; i++ {
		for j := 0; j < n; j++ {
			// 统计 vis1 与 vis2 同为 true 的公共可达格子
			if vis1[i][j] && vis2[i][j] {
				ans = append(ans, []int{i, j})
			}
		}
	}
	return ans
}
