// ============================================================================
// 1167. 连接木棍的最低费用 - 方法一：贪心 + 优先队列（小根堆）
// 【算法思路】
// 越早被合并的木棍，其长度在后续合并中会被重复累加越多次（哈夫曼树思想）。因此贪心策略是每次选取当前最短的两根木棍合并。
// 将所有木棍放入小根堆，循环弹出最小的两根 x、y，将合并费用 x + y 累加到答案并将新木棍 x + y 压回堆中，直到堆中仅剩一根木棍。
// 【图示推演】
// 以 sticks = [2, 4, 3] 为例，小根堆初始为 [2, 3, 4]：
//   1. 弹出 2 和 3，费用 +5，压入 5 -> 堆为 [4, 5]
//   2. 弹出 4 和 5，费用 +9，压入 9 -> 堆为 [9]（仅剩 1 根，结束）
// 总最低费用 = 5 + 9 = 14。
// 【复杂度分析】
// 时间复杂度：O(n log n)，共进行 n - 1 次合并，每次堆操作 O(log n)；空间复杂度：O(n)。
// ============================================================================

func connectSticks(sticks []int) (ans int) {
	hp := &hp{sticks}
	// 原地建小根堆
	heap.Init(hp)
	for hp.Len() > 1 {
		// 弹出当前最短的两根木棍
		x, y := heap.Pop(hp).(int), heap.Pop(hp).(int)
		// 累加合并代价并将新木棍压回小根堆
		ans += x + y
		heap.Push(hp, x+y)
	}
	return
}

type hp struct{ sort.IntSlice }

func (h hp) Less(i, j int) bool { return h.IntSlice[i] < h.IntSlice[j] }
func (h *hp) Push(v any)        { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}