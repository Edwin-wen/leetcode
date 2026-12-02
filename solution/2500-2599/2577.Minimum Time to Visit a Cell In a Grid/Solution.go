// ============================================================================
// 2577. 在网格图中访问一个格子的最少时间 - 方法一：最短路 + 优先队列（小根堆）
//
// 【算法思路】
// 由于不能原地停留，若起点 (0, 0) 的两个相邻格 (0, 1) 与 (1, 0) 的最早进入时间均大于 1，则第一步无法迈出，直接返回 -1。
// 否则一定可以在已访问的相邻两格之间反复横跳来「拖延时间」，每次来回耗时 2 秒。
// 因此本题转化为带等待权重的单源最短路问题，使用 Dijkstra 算法（小根堆按到达时间 t 排序）：
// 从 (i, j) 在时刻 t 走向相邻格 (x, y) 时，直接走到的时刻为 nt = t + 1：
//   - 若 nt >= grid[x][y]，则可直接进入；
//   - 若 nt < grid[x][y]，需来回拖延至不小于 grid[x][y] 且与 nt 同奇偶的最早时刻：grid[x][y] + (grid[x][y] - nt) % 2。
// 首次弹出终点 (m - 1, n - 1) 时的时刻即为最短时间。
//
// 【图示推演】
// 以 grid = [[0,1,3,2],[5,1,2,5],[4,3,8,6]] 为例：
//   起点 (0,0) t=0 -> (0,1) t=1 -> (1,1) t=2 -> (1,2) t=3
//   从 (1,2) t=3 去 (1,3) (grid=5): nt=4 < 5, 差值 1 为奇数 -> 拖延到 5+1 = 6
//   再从 (1,3) t=6 去终点 (2,3) (grid=6): nt=7 >= 6 -> 返回 7。
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，其中 m、n 为网格行列数，Dijkstra 堆操作耗时 O(mn log(mn))。
// 空间复杂度：O(mn)，距离数组 dist 与优先队列占用 O(mn) 空间。
// ============================================================================

func minimumTime(grid [][]int) int {
	// 特判起点第一步被封死的情况，直接返回 -1
	if grid[0][1] > 1 && grid[1][0] > 1 {
		return -1
	}
	m, n := len(grid), len(grid[0])
	dist := make([][]int, m)
	for i := range dist {
		dist[i] = make([]int, n)
		for j := range dist[i] {
			dist[i][j] = 1 << 30
		}
	}
	dist[0][0] = 0
	pq := hp{}
	heap.Push(&pq, tuple{0, 0, 0})
	dirs := [5]int{-1, 0, 1, 0, -1}
	for {
		p := heap.Pop(&pq).(tuple)
		i, j := p.i, p.j
		if i == m-1 && j == n-1 {
			return p.t
		}
		for k := 0; k < 4; k++ {
			x, y := i+dirs[k], j+dirs[k+1]
			if x >= 0 && x < m && y >= 0 && y < n {
				nt := p.t + 1
				if nt < grid[x][y] {
					// 若 t+1 < grid[x][y]，按奇偶差补齐来回等待时间
					nt = grid[x][y] + (grid[x][y]-nt)%2
				}
				if nt < dist[x][y] {
					// 松弛相邻格子的最早到达时间并压入小根堆
					dist[x][y] = nt
					heap.Push(&pq, tuple{nt, x, y})
				}
			}
		}
	}
}

type tuple struct{ t, i, j int }
type hp []tuple

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].t < h[j].t }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(tuple)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }