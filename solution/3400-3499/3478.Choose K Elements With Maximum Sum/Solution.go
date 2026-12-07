// ============================================================================
// 3478. 选出和最大的 K 个元素 - 方法一：排序 + 优先队列（小根堆）
// 【算法思路】
// 将 (nums1[i], i) 组成二元组并按 nums1 值升序排序，这样遍历到当前元素 (x, i) 时，所有满足 nums1[j] < x 的候选元素都在左侧且单调递增。
// 使用双指针 j 推进：仅当 arr[j].first < x 时才将对应的 nums2[arr[j].second] 加入小根堆 pq 并累加到总和 s，从而正确处理 nums1 相等的元素（相等时暂不入堆）。
// 维护小根堆大小不超过 k：一旦堆大小大于 k，弹出堆顶最小值并从 s 中减去，使得 s 始终等于当前可用元素中最大的至多 k 个之和，将其记录到 ans[i]。
// 【图示推演】
// 以 nums1 = [4,2,1,5,3], nums2 = [10,20,30,40,50], k = 2 为例：
//   按 nums1 排序：arr = [(1,2), (2,1), (3,4), (4,0), (5,3)]
//   h=0 (x=1,i=2): 无更小元素 -> pq=[], s=0 -> ans[2]=0
//   h=1 (x=2,i=1): j=0 入堆 30 -> pq=[30], s=30 -> ans[1]=30
//   h=2 (x=3,i=4): j=1 入堆 20 -> pq=[20,30], s=50 -> ans[4]=50
//   h=3 (x=4,i=0): j=2 入堆 50 -> 弹 20 -> pq=[30,50], s=80 -> ans[0]=80
//   h=4 (x=5,i=3): j=3 入堆 10 -> 弹 10 -> pq=[30,50], s=80 -> ans[3]=80
//   最终 ans = [80, 30, 0, 80, 50]。
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，排序耗时 O(n log n)，每个元素至多入堆出堆一次耗时 O(n log k)。
// 空间复杂度：O(n)，用于存储排序二元组数组与小根堆。
// ============================================================================

func findMaxSum(nums1 []int, nums2 []int, k int) []int64 {
	n := len(nums1)
	arr := make([][2]int, n)
	for i, x := range nums1 {
		arr[i] = [2]int{x, i}
	}
	ans := make([]int64, n)
	// 将 (nums1[i], i) 按 nums1 升序排序
	sort.Slice(arr, func(i, j int) bool { return arr[i][0] < arr[j][0] })
	pq := hp{}
	var s int64
	j := 0
	for h, e := range arr {
		x, i := e[0], e[1]
		// 指针 j 推进，将所有严格小于 x 的对应 nums2 元素入小根堆
		for j < h && arr[j][0] < x {
			y := nums2[arr[j][1]]
			heap.Push(&pq, y)
			s += int64(y)
			// 维持小根堆最多保留 k 个最大元素，超出则减去堆顶最小值
			if pq.Len() > k {
				s -= int64(heap.Pop(&pq).(int))
			}
			j++
		}
		ans[i] = s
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
