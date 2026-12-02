// ============================================================================
// 1263. 推箱子 - 方法一：双端队列 + 0-1 BFS
//
// 【算法思路】
// 将 (玩家位置, 箱子位置) 压缩为一维坐标对 (f(si, sj), f(bi, bj)) 作为图中的状态节点，目标是用最少的「推动次数」使箱子到达 'T'。
// 玩家在空地上自由移动不消耗推箱次数（边权为 0），当玩家走入箱子当前格并将箱子沿同方向推进一格时消耗 1 次推动（边权为 1）。
// 采用 0-1 BFS（双端队列）：边权为 0 的新状态压入队头，边权为 1 的新状态压入队尾，配合二维布尔数组 vis 去重，首次出队且箱子位于 'T' 时的推动次数 d 即为最优解。
//
// 【图示推演】
// 初始状态 (S, B, d=0) 入队
// 玩家普通移动 (sx, sy) != (bi, bj): 代价 0 -> (S', B, d) 从队头入队
// 玩家推动箱子 (sx, sy) == (bi, bj) 且 (bx, by) 可达: 代价 1 -> (B, B', d+1) 从队尾入队
// 首次弹出 grid[bi][bj] == 'T' 即返回最少推箱次数 d
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n^2)，状态总数为 (m * n)^2，每个状态最多入队出队一次。
// 空间复杂度：O(m^2 * n^2)，用于存储访问标记数组 vis 与双端队列。
// ============================================================================

func minPushBox(grid [][]byte) int {
	m, n := len(grid), len(grid[0])
	var si, sj, bi, bj int
	for i, row := range grid {
		for j, c := range row {
			if c == 'S' {
				si, sj = i, j
			} else if c == 'B' {
				bi, bj = i, j
			}
		}
	}
	f := func(i, j int) int {
		return i*n + j
	}
	check := func(i, j int) bool {
		return i >= 0 && i < m && j >= 0 && j < n && grid[i][j] != '#'
	}
	q := [][]int{[]int{f(si, sj), f(bi, bj), 0}}
	vis := make([][]bool, m*n)
	for i := range vis {
		vis[i] = make([]bool, m*n)
	}
	vis[f(si, sj)][f(bi, bj)] = true
	dirs := [5]int{-1, 0, 1, 0, -1}
	for len(q) > 0 {
		p := q[0]
		q = q[1:]
		si, sj, bi, bj = p[0]/n, p[0]%n, p[1]/n, p[1]%n
		d := p[2]
		// 箱子首次到达目标格 'T' 时直接返回最少推动次数 d
		if grid[bi][bj] == 'T' {
			return d
		}
		for k := 0; k < 4; k++ {
			sx, sy := si+dirs[k], sj+dirs[k+1]
			if !check(sx, sy) {
				continue
			}
			if sx == bi && sy == bj {
				bx, by := bi+dirs[k], bj+dirs[k+1]
				if !check(bx, by) || vis[f(sx, sy)][f(bx, by)] {
					continue
				}
				vis[f(sx, sy)][f(bx, by)] = true
				// 推动箱子属于边权 1 转移，追加到队尾
				q = append(q, []int{f(sx, sy), f(bx, by), d + 1})
			} else if !vis[f(sx, sy)][f(bi, bj)] {
				vis[f(sx, sy)][f(bi, bj)] = true
				// 玩家空走属于边权 0 转移，插入到队头优先扩展
				q = append([][]int{[]int{f(sx, sy), f(bi, bj), d}}, q...)
			}
		}
	}
	return -1
}