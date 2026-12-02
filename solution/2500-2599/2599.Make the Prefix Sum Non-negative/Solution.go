// ============================================================================
// 2599. 使前缀和数组非负 - 方法一：贪心 + 优先队列（小根堆）
//
// 【算法思路】
// 1. 从左到右累加前缀和 s，只有负数会导致前缀和下降；用小根堆 pq 维护已遍历过的负数。
// 2. 一旦当前前缀和 s < 0，贪心地从堆中弹出最小的负数（绝对值最大）并将其移到数组末尾，即令 s -= pq.top() 且操作次数 ans 加一，直至 s >= 0。
// 3. 由于题目保证存在可行解，所有移到末尾的负数总能被后续正数抵消，无需显式模拟末尾插入。
//
// 【图示推演】
// 示例: nums = [3, -5, -2, 6]
// x=3: s=3, pq=[] | x=-5: s=-2 < 0, pq=[-5] -> 弹出 -5, s=3, ans=1
// x=-2: s=1, pq=[-2] | x=6: s=7, pq=[-2]
// 遍历结束，返回 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)。
// ============================================================================

func makePrefSumNonNegative(nums []int) (ans int) {
	// 小根堆维护已遍历的负数
	pq := hp{}
	s := 0
	for _, x := range nums {
		s += x
		if x < 0 {
			// 负数入堆作为可移到末尾的候选
			heap.Push(&pq, x)
		}
		for s < 0 {
			// 前缀和为负时贪心弹出最小负数并计数
			s -= heap.Pop(&pq).(int)
			ans++
		}
	}
	return ans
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