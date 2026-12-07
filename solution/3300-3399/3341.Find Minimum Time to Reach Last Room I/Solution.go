// ============================================================================
// 3341. 到达最后一个房间的最少时间 I - 方法一：Dijkstra 最短路
// 【题目描述】
// 有一个地窖，地窖中有 n x m 个房间，它们呈网格状排布。
//
// 给你一个大小为 n x m 的二维数组 moveTime ，其中 moveTime[i][j] 表示房间开启并可达所需的 最小 秒数。你在时刻 t = 0 时从房间 (0, 0) 出发，每次可以移动到 相邻 的一个房间。在 相邻 房间之间移动需要的时间为 1 秒。
//
// 请你返回到达房间 (n - 1, m - 1) 所需要的 最少 时间。
//
// 如果两个房间有一条公共边（可以是水平的也可以是竖直的），那么我们称这两个房间是 相邻 的。
//
// 示例 1：
//
// 输入：moveTime = [[0,4],[4,4]]
//
// 输出：6
//
// 解释：
//
// 需要花费的最少时间为 6 秒。
//
// - 在时刻 t == 4 ，从房间 (0, 0) 移动到房间 (1, 0) ，花费 1 秒。
//
// - 在时刻 t == 5 ，从房间 (1, 0) 移动到房间 (1, 1) ，花费 1 秒。
//
// 示例 2：
//
// 输入：moveTime = [[0,0,0],[0,0,0]]
//
// 输出：3
//
// 解释：
//
// 需要花费的最少时间为 3 秒。
//
// - 在时刻 t == 0 ，从房间 (0, 0) 移动到房间 (1, 0) ，花费 1 秒。
//
// - 在时刻 t == 1 ，从房间 (1, 0) 移动到房间 (1, 1) ，花费 1 秒。
//
// - 在时刻 t == 2 ，从房间 (1, 1) 移动到房间 (1, 2) ，花费 1 秒。
//
// 示例 3：
//
// 输入：moveTime = [[0,1],[1,2]]
//
// 输出：3
//
// 提示：
//
// - 2 <= n == moveTime.length <= 50
//
// - 2 <= m == moveTime[i].length <= 50
//
// - 0 <= moveTime[i][j] <= 10^9
//
// 【算法思路】
// 从 (0, 0) 出发，移动到相邻房间 (x, y) 时必须等到 moveTime[x][y] 时刻之后，再花费 1 秒到达，因此到达时刻为 max(dist[i][j], moveTime[x][y]) + 1。
// 由于到达时间单调非负递增，可用小根堆优化的 Dijkstra 算法求单源最短到达时间。
// 每次弹出当前到达时间最小的房间 (d, i, j)，若为终点 (n-1, m-1) 直接返回 d；若 d > dist[i][j] 说明为过时状态直接跳过；否则向四个方向松弛更新。
// 【图示推演】
// 示例：moveTime = [[0,4],[4,4]]
// 起点 (0,0) 入堆：d=0
// 扩展 (0,0) -> (1,0): max(0,4)+1=5；(0,1): max(0,4)+1=5
// 弹出 (1,0), d=5 -> 扩展 (1,1): max(5,4)+1=6
// 弹出终点 (1,1), d=6 -> 返回 6
// 【复杂度分析】
// 时间复杂度：O(nm log(nm))，每个格子最多松弛 4 次，堆操作耗时 O(log(nm))。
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
				// 需等到 moveTime[x][y] 开启后再花 1 秒移动
				t := max(moveTime[x][y], dist[i][j]) + 1
				if dist[x][y] > t {
					// 找到更早到达 (x, y) 的路径，松弛更新并入堆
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
