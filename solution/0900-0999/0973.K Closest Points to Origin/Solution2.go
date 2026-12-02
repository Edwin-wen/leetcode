// ============================================================================
// 973. 最接近原点的 K 个点 - 方法二：优先队列（大根堆）
//
// 【算法思路】
// 无需对全部 n 个点做完整排序，只需维护一个容量为 k 的大根堆，保存当前遇到的距离最小的 k 个点。
// 遍历每个点将其（距离, 索引或坐标）压入大根堆；每当堆大小超过 k 时弹出堆顶（当前最大的距离），从而始终保留最近的 k 个点。
// 遍历结束后堆中剩余的 k 个元素即为答案。
//
// 【图示推演】
// 以 points = [[3,3],[5,-1],[-2,4]], k = 2 为例（堆按距离平方建大顶堆）：
//   1. 入堆 (18, [3,3]) -> 堆大小 1
//   2. 入堆 (26, [5,-1]) -> 堆大小 2
//   3. 入堆 (20, [-2,4]) -> 堆大小 3 > k，弹出堆顶 (26, [5,-1])
//   堆中剩 (20, [-2,4]) 与 (18, [3,3])，即为最终结果。
//
// 【复杂度分析】
// 时间复杂度 O(n log k)，空间复杂度 O(k)，其中 n 为点数。
// ============================================================================

func kClosest(points [][]int, k int) [][]int {
	maxQ := hp{}
	for i, p := range points {
		// 计算当前点到原点的距离并推入自定义大根堆
		dist := math.Hypot(float64(p[0]), float64(p[1]))
		heap.Push(&maxQ, pair{dist, i})
		// 维持堆大小不超过 k，超出时弹出当前最远点
		if len(maxQ) > k {
			heap.Pop(&maxQ)
		}
	}
	// 将堆中保留的 k 个点索引映射回原坐标返回
	ans := make([][]int, k)
	for i, p := range maxQ {
		ans[i] = points[p.i]
	}
	return ans
}

type pair struct {
	dist float64
	i    int
}

type hp []pair

func (h hp) Len() int { return len(h) }
func (h hp) Less(i, j int) bool {
	a, b := h[i], h[j]
	return a.dist > b.dist
}
func (h hp) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)   { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }
