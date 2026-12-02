// ============================================================================
// 2208. 将数组和减半的最少操作次数 - 方法一：贪心 + 大根堆
// 【算法思路】
// 每次操作将某个数减半，对总和的减少量等于该数的一半。为用最少的操作次数使总和至少减少原总和的一半 s = sum(nums) / 2，每一步都应贪心选择当前最大的数进行减半。
// 使用大根堆（优先队列）维护数组中的所有元素：循环取出堆顶最大值，将其减半得到 t，从剩余目标减少量 s 中减去 t，再将 t 重新压回堆中，同时操作次数加 1，直到 s <= 0。
// 【图示推演】
// 以 nums = [5, 19, 8, 1] 为例，总和 33，目标减少量 s = 16.5：
// 第 1 步：弹出 19 -> 减半为 9.5，s = 16.5 - 9.5 = 7.0，堆 [9.5, 8, 5, 1]
// 第 2 步：弹出 9.5 -> 减半为 4.75，s = 7.0 - 4.75 = 2.25，堆 [8, 5, 4.75, 1]
// 第 3 步：弹出 8 -> 减半为 4.0，s = 2.25 - 4.0 = -1.75 <= 0，停止，返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，建堆 O(n)，每次操作弹出压入 O(log n)，最多操作 O(n) 次。
// 空间复杂度：O(n)，用于存储大根堆。
// ============================================================================

func halveArray(nums []int) (ans int) {
	var s float64
	pq := &hp{}
	for _, x := range nums {
		s += float64(x)
		heap.Push(pq, float64(x))
	}
	// 计算至少需要减少的总和 s = sum / 2
	s /= 2
	for s > 0 {
		// 贪心弹出堆顶最大值并减半，更新剩余目标量 s
		t := heap.Pop(pq).(float64) / 2
		s -= t
		ans++
		heap.Push(pq, t)
	}
	return
}

type hp struct{ sort.Float64Slice }

// 重写 Less 实现浮点数大根堆
func (h hp) Less(i, j int) bool { return h.Float64Slice[i] > h.Float64Slice[j] }
func (h *hp) Push(v any)        { h.Float64Slice = append(h.Float64Slice, v.(float64)) }
func (h *hp) Pop() any {
	a := h.Float64Slice
	v := a[len(a)-1]
	h.Float64Slice = a[:len(a)-1]
	return v
}
