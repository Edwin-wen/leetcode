// ============================================================================
// 347. 前 K 个高频元素 - 方法一：哈希表计数 + 小根堆
//
// 【算法思路】
// 首先遍历数组 nums，用哈希表 cnt 统计每个不同元素出现的频次。
// 随后维护一个大小为 k 的小根堆（按频次升序排列）：依次将 (频次, 元素) 压入堆中，若堆大小超过 k，则弹出堆顶频次最小的元素。
// 遍历完哈希表后，小根堆中留下的恰好是频次最高的 k 个元素。
//
// 【图示推演】
// 以 nums = [1, 1, 1, 2, 2, 3], k = 2 为例：
//   计数表 cnt = {1: 3, 2: 2, 3: 1}
//   入堆 (3, 1) -> [(3,1)]
//   入堆 (2, 2) -> [(2,2), (3,1)]
//   入堆 (1, 3) -> 堆大小 3 > 2, 弹出堆顶 (1,3) -> 剩余 [(2,2), (3,1)]
//   输出堆中元素: [2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，其中 n 为数组长度，统计频次 O(n)，维护大小为 k 的堆耗时 O(n log k)。
// 空间复杂度：O(n)，哈希表最多存储 n 个元素，小根堆占用 O(k)。
// ============================================================================

func topKFrequent(nums []int, k int) []int {
	cnt := map[int]int{}
	// 统计各元素频次
	for _, x := range nums {
		cnt[x]++
	}
	pq := hp{}
	for x, c := range cnt {
		// 将元素及频次加入小根堆
		heap.Push(&pq, pair{x, c})
		// 保持小根堆容量不超过 k，淘汰最小频次元素
		if pq.Len() > k {
			heap.Pop(&pq)
		}
	}
	ans := make([]int, k)
	for i := 0; i < k; i++ {
		// 从堆中依次取出前 k 个高频元素
		ans[i] = heap.Pop(&pq).(pair).v
	}
	return ans
}

type pair struct{ v, cnt int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].cnt < h[j].cnt }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }
