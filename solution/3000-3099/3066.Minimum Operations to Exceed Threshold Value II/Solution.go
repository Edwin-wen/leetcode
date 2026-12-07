// ============================================================================
// 3066. 超过阈值的最少操作数 II - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 每次操作需要取出当前数组最小的两个元素 x 和 y（x <= y），删除它们并插入 2 * x + y，
// 直到所有元素均 >= k。使用小根堆（优先队列）可以 O(log n) 维护最小值。
// 将所有元素入堆后，只要堆中元素不少于 2 个且堆顶小于 k，就弹出最小的两个数 x、y，
// 将 2 * x + y（注意使用 64 位整数防止溢出）压回堆中，同时操作次数加一。
//
// 【图示推演】
// 以 nums = [2, 11, 10, 1, 3], k = 10 为例：
//   初始小根堆：[1, 2, 3, 10, 11]
//   第 1 次：弹出 1, 2 -> 压入 1*2+2 = 4 -> 堆 [3, 4, 10, 11]
//   第 2 次：弹出 3, 4 -> 压入 3*2+4 = 10 -> 堆 [10, 10, 11]
//   堆顶 10 >= k，停止 -> 返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，最多执行 n - 1 次堆弹出与压入操作。
// 空间复杂度：O(n)，小根堆存储所有元素。
// ============================================================================

func minOperations(nums []int, k int) (ans int) {
	pq := &hp{nums}
	// 原地建小根堆
	heap.Init(pq)
	// 只要堆顶仍小于 k 且至少有两个元素，就继续合并
	for ; pq.Len() > 1 && pq.IntSlice[0] < k; ans++ {
		x, y := heap.Pop(pq).(int), heap.Pop(pq).(int)
		// 将最小两数 x, y 合并为 2*x + y 后重新入堆
		heap.Push(pq, x*2+y)
	}
	return
}

type hp struct{ sort.IntSlice }

func (h *hp) Less(i, j int) bool { return h.IntSlice[i] < h.IntSlice[j] }
func (h *hp) Pop() interface{} {
	old := h.IntSlice
	n := len(old)
	x := old[n-1]
	h.IntSlice = old[0 : n-1]
	return x
}
func (h *hp) Push(x interface{}) {
	h.IntSlice = append(h.IntSlice, x.(int))
}
