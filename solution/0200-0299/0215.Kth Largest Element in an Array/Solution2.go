// ============================================================================
// 215. 数组中的第K个最大元素 - 方法二：优先队列（大小为 k 的小根堆）
//
// 【算法思路】
// 维护一个容量上限为 k 的小根堆 minQ，用来动态保存目前为止见过的最大的 k 个元素。
// 遍历数组将每个元素入堆；每当堆大小超过 k 时，弹出堆顶（即当前堆中最小的元素），保证堆中始终留下前 k 大的数。
// 遍历结束后，小根堆里恰好装着全局最大的 k 个元素，堆顶即为第 k 个最大元素。
//
// 【图示推演】
// 例：nums = [3, 2, 1, 5, 6, 4], k = 2
//   入 3 -> [3]；入 2 -> [2, 3]；入 1 -> [1, 2, 3] 弹顶得 [2, 3]
//   入 5 -> 弹顶 2 得 [3, 5]；入 6 -> 弹顶 3 得 [5, 6]；入 4 -> 弹顶 4 得 [5, 6]
//   最终堆顶为 5，即第 2 大元素
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素入堆出堆最多一次，单次堆操作 O(log k)。
// 空间复杂度：O(k)，小根堆最多存储 k + 1 个元素。
// ============================================================================

func findKthLargest(nums []int, k int) int {
	minQ := hp{}
	for _, x := range nums {
		// 将当前元素压入小根堆
		heap.Push(&minQ, x)
		// 保持堆内至多 k 个元素，超过则弹出最小值
		if minQ.Len() > k {
			heap.Pop(&minQ)
		}
	}
	// 堆顶即为第 k 个最大元素
	return minQ.IntSlice[0]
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
