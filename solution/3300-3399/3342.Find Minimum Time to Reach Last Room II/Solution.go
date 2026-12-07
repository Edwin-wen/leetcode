// ============================================================================
// 3342. 到达最后一个房间的最少时间 II - 方法一：Dijkstra 最短路
// 【算法思路】
// 与 I 相比，移动耗时在 1 秒与 2 秒之间交替变化：第 1 步耗时 1 秒，第 2 步耗时 2 秒，第 3 步耗时 1 秒……
// 由于网格是二分图，从 (0, 0) 走到任意房间 (i, j) 所走步数的奇偶性恒等于 (i + j) % 2！因此从 (i, j) 出发的下一步移动耗时恒为 (i + j) % 2 + 1。
// 仍使用小根堆优化的 Dijkstra 算法，松弛式改为 t = max(dist[i][j], moveTime[x][y]) + (i + j) % 2 + 1，终点首次出堆即为答案。
// 【图示推演】
// 示例：moveTime = [[0,4],[4,4]]
// 起点 (0,0), d=0, (0+0)%2+1=1 -> 到达 (1,0) 耗时 max(0,4)+1 = 5
// 从 (1,0), d=5, (1+0)%2+1=2 -> 到达 (1,1) 耗时 max(5,4)+2 = 7
// 终点 (1,1) 首次出堆，返回 7
// 【复杂度分析】
// 时间复杂度：O(nm log(nm))，每个格子最多松弛 4 次。
// 空间复杂度：O(nm)，存储最短时间数组 dist 与优先队列 pq。
// ============================================================================

func minTimeToReach(moveTime [][]int) int {
	n, m := len(moveTime), len(moveTime[0])
	dist := make([][]int, n)
	for i := range dist {
		dist[i] = make([]int, m)
		for j := range dist[i] {
			dist[i][j] = math.MaxInt32
		}
	}
	dist[0][0] = 0

	pq := &hp{}
	heap.Init(pq)
	heap.Push(pq, tuple{0, 0, 0})

	dirs := []int{-1, 0, 1, 0, -1}
	for {
		p := heap.Pop(pq).(tuple)
		d, i, j := p.dis, p.x, p.y

		// 小根堆首次弹出终点，即为最短到达时间
		if i == n-1 && j == m-1 {
			return d
		}
		// 跳过已过时的堆中旧状态
		if d > dist[i][j] {
			continue
		}

		for k := 0; k < 4; k++ {
			x, y := i+dirs[k], j+dirs[k+1]
			if x >= 0 && x < n && y >= 0 && y < m {
				// 根据坐标奇偶性确定本步耗时 (i+j)%2+1，等待开启后移动
				t := max(moveTime[x][y], dist[i][j]) + (i+j)%2 + 1
				if dist[x][y] > t {
					// 松弛更新最短到达时间并入堆
					dist[x][y] = t
					heap.Push(pq, tuple{t, x, y})
				}
			}
		}
	}
}

type tuple struct{ dis, x, y int }
type hp []tuple

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].dis < h[j].dis }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(tuple)) }
func (h *hp) Pop() (v any)      { a := *h; *h, v = a[:len(a)-1], a[len(a)-1]; return }
