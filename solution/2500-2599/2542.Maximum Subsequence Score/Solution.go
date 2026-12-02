// ============================================================================
// 2542. 最大子序列的分数 - 方法一：按 nums2 降序排序 + 小根堆
// 【算法思路】
// 将 (nums2[i], nums1[i]) 打包并按 nums2 降序排序。从左到右扫描时，当前元素的 nums2[i] 一定是已扫描集合中的最小值，因此只需从当前及之前的元素中选出最大的 k 个 nums1[j] 求和即可最大化分数。
// 使用小根堆 q 维护当前已选的最多 k 个 nums1 值及其总和 s：每加入一个元素，当堆大小达到 k 时，用 s * nums2[i] 更新最大分数 ans，然后弹出堆顶最小值（为后续元素腾出位置并保持堆中始终是最大的 k-1 个值）。
// 【图示推演】
// 以 nums1 = [1, 3, 3, 2], nums2 = [2, 1, 3, 4], k = 3 为例：
//   按 nums2 降序排序：[(4,2), (3,3), (2,1), (1,3)]
//   加入 (4,2): 堆 [2], s=2
//   加入 (3,3): 堆 [2,3], s=5
//   加入 (2,1): 堆 [1,2,3], s=6 -> ans=max(0, 6*2)=12 -> 弹出 1，s=5
//   加入 (1,3): 堆 [2,3,3], s=8 -> ans=max(12, 8*1)=12 -> 返回 12。
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与堆操作；空间复杂度：O(n)。
// ============================================================================

func maxScore(nums1 []int, nums2 []int, k int) int64 {
	type pair struct{ a, b int }
	nums := []pair{}
	for i, a := range nums1 {
		b := nums2[i]
		nums = append(nums, pair{a, b})
	}
	// 按 nums2 降序排序
	sort.Slice(nums, func(i, j int) bool { return nums[i].b > nums[j].b })
	q := hp{}
	var ans, s int
	for _, e := range nums {
		a, b := e.a, e.b
		s += a
		heap.Push(&q, a)
		if q.Len() == k {
			// 堆满 k 个元素时，以当前 nums2 为最小值更新最大分数
			ans = max(ans, s*b)
			// 弹出堆顶最小值，保留最大的 k-1 个元素供后续使用
			s -= heap.Pop(&q).(int)
		}
	}
	return int64(ans)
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