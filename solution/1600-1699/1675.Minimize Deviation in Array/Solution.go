// ============================================================================
// 1675. 数组的最小偏移量 - 方法一：贪心 + 优先队列
//
// 【算法思路】
// 奇数只能乘 2 一次变为偶数，偶数可不断除以 2。先将所有奇数乘 2，使问题统一为只能对偶数执行除以 2 操作。
// 为了缩小最大值与最小值的差，只能不断减小当前最大值：用大根堆维护当前最大值，同时维护全局最小值 mi。
// 每次将堆顶偶数折半后重新入堆，更新 mi 与最小偏移量 ans，直到堆顶为奇数无法继续缩小为止。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 4] 为例，奇数乘 2 后入堆：[6, 4, 2, 2]，mi = 2，ans = 6-2 = 4
// 弹出堆顶 6 -> 折半得 3 入堆：[4, 3, 2, 2]，mi = 2，ans = min(4, 4-2) = 2
// 弹出堆顶 4 -> 折半得 2 入堆：[3, 2, 2, 2]，mi = 2，ans = min(2, 3-2) = 1
// 堆顶 3 为奇数，循环结束，返回 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n log m)，其中 n 为数组长度，m 为数组最大值，每个数最多除 2 共 O(log m) 次。
// 空间复杂度：O(n)，大根堆存储 n 个元素。
// ============================================================================

func minimumDeviation(nums []int) int {
	q := hp{}
	mi := math.MaxInt32
	for _, v := range nums {
		// 奇数先乘 2 转为偶数，统一后续只做除法操作
		if v%2 == 1 {
			v <<= 1
		}
		heap.Push(&q, v)
		mi = min(mi, v)
	}
	ans := q.IntSlice[0] - mi
	// 堆顶为偶数时不断折半放回堆中，更新最小值与最小偏移量
	for q.IntSlice[0]%2 == 0 {
		x := heap.Pop(&q).(int) >> 1
		heap.Push(&q, x)
		mi = min(mi, x)
		ans = min(ans, q.IntSlice[0]-mi)
	}
	return ans
}

type hp struct{ sort.IntSlice }

func (h *hp) Push(v any) { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}
// 重载 Less 实现大根堆
func (h *hp) Less(i, j int) bool { return h.IntSlice[i] > h.IntSlice[j] }