// ============================================================================
// 1046. 最后一块石头的重量 - 方法一：优先队列（大根堆）
//
// 【算法思路】
// 每回合需要取出当前最重的两块石头相撞，使用大根堆（优先队列）可以在 O(log n) 时间内动态维护最大值。
// 将所有石头重量入堆后循环：每次弹出最重的两块 y >= x，若 y != x 则将剩余重量 y - x 重新入堆；当堆中不足两块石头时结束，堆空返回 0，否则返回堆顶元素。
//
// 【图示推演】
// 示例：stones = [2, 7, 4, 1, 8, 1]
// 大根堆 [8, 7, 4, 2, 1, 1] -> 弹 8,7，入 1 -> [4, 2, 1, 1, 1]
// 弹 4,2，入 2 -> [2, 1, 1, 1] -> 弹 2,1，入 1 -> [1, 1, 1]
// 弹 1,1（粉碎）-> [1] => 剩余 1 块，返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 n 为石头数量，至多执行 n 次入堆与出堆操作。
// - 空间复杂度：O(n)，优先队列存储所有石头。
// ============================================================================

func lastStoneWeight(stones []int) int {
	q := &hp{stones}
	// 原地构建自定义大根堆
	heap.Init(q)
	for q.Len() > 1 {
		// 每次弹出当前最重的两块石头 y >= x
		y, x := q.pop(), q.pop()
		if x != y {
			// 若未完全粉碎，将差值 y - x 重新入堆
			q.push(y - x)
		}
	}
	if q.Len() > 0 {
		return q.IntSlice[0]
	}
	return 0
}

type hp struct{ sort.IntSlice }

func (h hp) Less(i, j int) bool { return h.IntSlice[i] > h.IntSlice[j] }
func (h *hp) Push(v any)        { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}
func (h *hp) push(v int) { heap.Push(h, v) }
func (h *hp) pop() int   { return heap.Pop(h).(int) }