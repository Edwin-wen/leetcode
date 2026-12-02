// ============================================================================
// 1962. 移除石子使总数最小 - 方法一：贪心 + 优先队列（大根堆）
//
// 【算法思路】
// 1. 要使 k 次操作后剩余石子总数最小，等价于每次移除尽可能多的石子，因此每一步都应贪心地选择当前石子数最多的堆。
// 2. 使用大根堆维护所有石子堆的数量，初始将 piles 中所有元素入堆。
// 3. 执行 k 次操作：每次弹出堆顶最大值 x，移除 floor(x / 2) 颗石子后，将剩余的 x - floor(x / 2) 重新入堆。
// 4. k 次操作结束后，累加堆中所有剩余石子数即为最小总数。
//
// 【图示推演】
// 示例：piles = [5, 4, 9], k = 2
//   初始大根堆：[9, 5, 4]
//   第 1 次操作：弹出 9，移除 4 剩 5 -> 堆变为 [5, 5, 4]
//   第 2 次操作：弹出 5，移除 2 剩 3 -> 堆变为 [5, 4, 3]
//   剩余石子总数 = 5 + 4 + 3 = 12
//
// 【复杂度分析】
// 时间复杂度：O(n + k log n)（逐个入堆建堆为 O(n log n + k log n)），其中 n 为石子堆数。
// 空间复杂度：O(n)，优先队列最多存储 n 个元素。
// ============================================================================

func minStoneSum(piles []int, k int) (ans int) {
	pq := &hp{piles}
	// 原地建大根堆
	heap.Init(pq)
	for ; k > 0; k-- {
		// 贪心弹出最大堆，移除 floor(x/2) 后重新入堆
		x := pq.pop()
		pq.push(x - x/2)
	}
	// 累加堆中剩余石子总数
	for pq.Len() > 0 {
		ans += pq.pop()
	}
	return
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