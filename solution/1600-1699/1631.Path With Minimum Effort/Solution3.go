// ============================================================================
// 1631. 最小体力消耗路径 - 方法三：堆优化 Dijkstra 算法
// 【题目描述】
// 你准备参加一场远足活动。给你一个二维 rows x columns 的地图 heights ，其中 heights[row][col] 表示格子 (row, col) 的高度。一开始你在最左上角的格子 (0, 0) ，且你希望去最右下角的格子 (rows-1, columns-1) （注意下标从 0 开始编号）。你每次可以往 上，下，左，右 四个方向之一移动，你想要找到耗费 体力 最小的一条路径。
//
// 一条路径耗费的 体力值 是路径上相邻格子之间 高度差绝对值 的 最大值 决定的。
//
// 请你返回从左上角走到右下角的最小 体力消耗值 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：heights = [[1,2,2],[3,8,2],[5,3,5]]
// 输出：2
// 解释：路径 [1,3,5,3,5] 连续格子的差值绝对值最大为 2 。
// 这条路径比路径 [1,2,2,2,5] 更优，因为另一条路径差值最大值为 3 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：heights = [[1,2,3],[3,8,4],[5,3,5]]
// 输出：1
// 解释：路径 [1,2,3,4,5] 的相邻格子差值绝对值最大为 1 ，比路径 [1,3,5,3,5] 更优。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：heights = [[1,2,1,1,1],[1,2,1,2,1],[1,2,1,2,1],[1,2,1,2,1],[1,1,1,2,1]]
// 输出：0
// 解释：上图所示路径不需要消耗任何体力。
//
// 提示：
//
// - rows == heights.length
//
// - columns == heights[i].length
//
// - 1
//
// - 1
//
// 【算法思路】
// 将路径代价定义为沿途边权的最大值而非累加和，仍满足无负权边的最优子结构，可直接套用堆优化 Dijkstra 算法。
// 维护 dist[i][j] 表示从 (0, 0) 到 (i, j) 的最小体力消耗，初始 dist[0][0] = 0；每次从小根堆弹出当前代价最小的格子 (t, i, j)，向四邻松弛 d = max(t, |h[x][y] - h[i][j]|)，若 d < dist[x][y] 则更新并入堆。
// 【图示推演】
// 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
// 弹出 (0, 0,0) -> 松弛 (0,1) 得 1，(1,0) 得 2
// 弹出 (1, 0,1) -> 松弛 (0,2) 得 1 -> (1,2) 得 1 -> (2,2) 得 3
// 弹出 (2, 1,0) -> (2,0) 得 2 -> (2,1) 得 2 -> 松弛 (2,2) 由 3 降至 2 -> 最终 dist[2][2] = 2
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，堆优化 Dijkstra 处理 mn 个顶点与约 4mn 条边。
// 空间复杂度：O(mn)，存储 dist 数组与优先队列。
// ============================================================================

func minimumEffortPath(heights [][]int) int {
	m, n := len(heights), len(heights[0])
	dist := make([][]int, m)
	for i := range dist {
		dist[i] = make([]int, n)
		for j := range dist[i] {
			dist[i][j] = 1 << 30
		}
	}
	dirs := [5]int{-1, 0, 1, 0, -1}
	dist[0][0] = 0
	pq := hp{}
	heap.Push(&pq, tuple{0, 0, 0})
	for pq.Len() > 0 {
		// 从小根堆弹出当前体力消耗最小的格子
		p := heap.Pop(&pq).(tuple)
		t, i, j := p.t, p.i, p.j
		for k := 0; k < 4; k++ {
			x, y := i+dirs[k], j+dirs[k+1]
			if x >= 0 && x < m && y >= 0 && y < n {
				// 按瓶颈路径规则松弛相邻格子：max(t, 高度差)
				if d := max(t, abs(heights[x][y]-heights[i][j])); d < dist[x][y] {
					dist[x][y] = d
					// 更新更小消耗并推入优先队列
					heap.Push(&pq, tuple{d, x, y})
				}
			}
		}
	}
	return dist[m-1][n-1]
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}

type tuple struct{ t, i, j int }
type hp []tuple

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].t < h[j].t }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(tuple)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }