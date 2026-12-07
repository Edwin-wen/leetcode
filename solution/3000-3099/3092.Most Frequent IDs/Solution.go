// ============================================================================
// 3092. 最高频率的 ID - 方法一：哈希表 + 优先队列（大根堆）
//
// 【算法思路】
// 1. 用哈希表 cnt 维护每个 ID 当前的真实出现次数，用大根堆 pq 维护历史出现过的频次，用哈希表 lazy 记录每个已失效旧频次的待删除次数（懒删除）。
// 2. 每步操作 (x, f) 到来时：将旧频次 cnt[x] 在 lazy 中加 1 标记失效，更新 cnt[x] += f 并将新频次压入大根堆 pq。
// 3. 不断检查堆顶频次，若其在 lazy 中计数 > 0 则弹出并扣减 lazy；清理完毕后，堆非空则堆顶即为当前最高频率，否则为 0。
//
// 【图示推演】
// 以 nums = [2, 3, 2, 1], freq = [3, 2, -3, 1] 为例：
// i=0 (2, +3)：cnt[2]=3，pq=[3] -> ans[0]=3
// i=1 (3, +2)：cnt[3]=2，pq=[3, 2] -> ans[1]=3
// i=2 (2, -3)：lazy[3]=1, cnt[2]=0，压入 0；堆顶 3 在 lazy 中被弹出 -> 堆顶为 2 -> ans[2]=2
// i=3 (1, +1)：cnt[1]=1，堆顶仍为 2 -> ans[3]=2。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为操作次数，每个元素最多入堆、出堆各一次。
// 空间复杂度：O(n)，用于存储哈希表与大根堆。
// ============================================================================

func mostFrequentIDs(nums []int, freq []int) []int64 {
	n := len(nums)
	cnt := map[int]int{}
	lazy := map[int]int{}
	ans := make([]int64, n)
	pq := hp{}
	heap.Init(&pq)
	for i, x := range nums {
		f := freq[i]
		// 记录旧频次待删除，更新 cnt[x] 并将新频次压入大根堆
		lazy[cnt[x]]++
		cnt[x] += f
		heap.Push(&pq, cnt[x])
		// 懒删除：若堆顶频次已过期则弹出并扣减 lazy 计数
		for pq.Len() > 0 && lazy[pq.IntSlice[0]] > 0 {
			lazy[pq.IntSlice[0]]--
			heap.Pop(&pq)
		}
		// 堆非空时，堆顶即为当前最高频率
		if pq.Len() > 0 {
			ans[i] = int64(pq.IntSlice[0])
		}
	}
	return ans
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