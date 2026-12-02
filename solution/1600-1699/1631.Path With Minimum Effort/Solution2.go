// ============================================================================
// 1631. 最小体力消耗路径 - 方法二：二分答案 + BFS
// 【算法思路】
// 若存在最大高度差不超过 h 的路径，则对任意更大阈值也必然存在，可行性关于 h 具有单调性。
// 在 [0, 10^6] 上二分体力消耗上限 mid：每次通过 BFS 仅沿高度差 <= mid 的边从 (0, 0) 搜索，若能到达 (m-1, n-1) 则收缩右边界 r = mid，否则收缩左边界 l = mid + 1。
// 【图示推演】
// 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
// 二分试探 mid = 1：仅走差值 <= 1 的边无法到达 (2, 2) -> l = 2
// 二分试探 mid = 2：路径 (0,0)->(1,0)->(2,0)->(2,1)->(2,2) 差值均 <= 2 -> 可达，r = 2
// 区间收敛 l = r = 2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(mn log M)，其中 M = 10^6 为高度差上界，二分 O(log M) 次，每次 BFS 耗时 O(mn)。
// 空间复杂度：O(mn)，BFS 队列与访问标记数组。
// ============================================================================

func minimumEffortPath(heights [][]int) int {
	// 使用 sort.Search 在 [0, 10^6) 上二分最小可行阈值 h
	return sort.Search(1e6, func(h int) bool {
		m, n := len(heights), len(heights[0])
		vis := make([][]bool, m)
		for i := range vis {
			vis[i] = make([]bool, n)
		}
		vis[0][0] = true
		q := [][2]int{}
		q = append(q, [2]int{0, 0})
		dirs := [5]int{-1, 0, 1, 0, -1}
		for len(q) > 0 {
			p := q[0]
			q = q[1:]
			i, j := p[0], p[1]
			// BFS 到达右下角说明阈值 h 可行
			if i == m-1 && j == n-1 {
				return true
			}
			for k := 0; k < 4; k++ {
				x, y := i+dirs[k], j+dirs[k+1]
				// 仅扩展未访问且高度差不超过 h 的相邻格子
				if x >= 0 && x < m && y >= 0 && y < n && !vis[x][y] && abs(heights[x][y]-heights[i][j]) <= h {
					vis[x][y] = true
					q = append(q, [2]int{x, y})
				}
			}
		}
		return false
	})
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}