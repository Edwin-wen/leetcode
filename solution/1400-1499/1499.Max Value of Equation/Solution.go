// ============================================================================
// 1499. 满足不等式的最大值 - 方法一：优先队列（大根堆）
// 【算法思路】
// 由于横坐标 x 严格递增，当 i < j 时目标式可拆分为 (y_i - x_i) + (x_j + y_j)，且约束为 x_j - x_i <= k。
// 使用大根堆维护窗口内的 (y_i - x_i, x_i)（Python 用最小堆存相反数）：遍历到 (x, y) 时先弹出堆顶所有 x - x_i > k 的过期点，再用堆顶最大 y_i - x_i 与 x + y 相加更新答案。
// 【图示推演】
// points = [[1,3],[2,0],[5,10],[6,-10]], k = 1
// (1,3): 堆空, 入堆 (2, 1)
// (2,0): 2-1<=1 合法, ans = max(-inf, 2+0+2) = 4, 入堆 (-2, 2)
// (5,10): 弹出过期点 1,2, 入堆 (5, 5); (6,-10): ans = max(4, 6-10+5) = 4
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为点的数量。
// ============================================================================

func findMaxValueOfEquation(points [][]int, k int) int {
	ans := -(1 << 30)
	hp := hp{}
	for _, p := range points {
		x, y := p[0], p[1]
		// 移除堆顶所有不满足 x - x_i <= k 的过期点
		for hp.Len() > 0 && x-hp[0].x > k {
			heap.Pop(&hp)
		}
		if hp.Len() > 0 {
			// 用堆顶最大 y_i - x_i 组合当前 x + y 更新最大值
			ans = max(ans, x+y+hp[0].v)
		}
		// 将当前点 (y - x, x) 加入大根堆
		heap.Push(&hp, pair{y - x, x})
	}
	return ans
}

type pair struct{ v, x int }

type hp []pair

func (h hp) Len() int { return len(h) }
func (h hp) Less(i, j int) bool {
	a, b := h[i], h[j]
	return a.v > b.v
}
func (h hp) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)   { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }