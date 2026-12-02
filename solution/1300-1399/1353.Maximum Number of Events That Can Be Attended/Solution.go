// ============================================================================
// 1353. 最多可以参加的会议数目 - 方法一：哈希表 + 贪心 + 优先队列
// 【算法思路】
// 用哈希表 g 按开始时间分组记录所有会议的结束时间，并统计最小开始日 l 与最大结束日 r。
// 按天 s 从 l 扫描到 r：先将小根堆中已过期（结束时间 < s）的会议弹出，再将第 s 天开始的会议结束时间入堆，最后贪心选择结束最早的会议参加。
// 【图示推演】
// events = [[1,2],[2,3],[3,4],[1,2]] -> g={1:[2,2], 2:[3], 3:[4]}
// s=1: 入堆 [2,2] -> 弹出 2, ans=1, 堆=[2]
// s=2: 入堆 [3]   -> 弹出 2, ans=2, 堆=[3]
// s=3: 入堆 [4]   -> 弹出 3, ans=3, 堆=[4]; s=4 -> 弹出 4, ans=4
// 【复杂度分析】
// 时间复杂度：O((M + n) log n)，空间复杂度：O(n)，其中 M 为最大结束时间，n 为会议数。
// ============================================================================

func maxEvents(events [][]int) (ans int) {
	g := map[int][]int{}
	l, r := math.MaxInt32, 0
	for _, event := range events {
		s, e := event[0], event[1]
		// 按开始时间分组记录会议结束时间
		g[s] = append(g[s], e)
		l = min(l, s)
		r = max(r, e)
	}

	pq := &hp{}
	heap.Init(pq)
	for s := l; s <= r; s++ {
		// 弹出所有已过期的会议
		for pq.Len() > 0 && pq.IntSlice[0] < s {
			heap.Pop(pq)
		}
		for _, e := range g[s] {
			heap.Push(pq, e)
		}
		// 贪心选择结束最早的会议参加
		if pq.Len() > 0 {
			heap.Pop(pq)
			ans++
		}
	}
	return
}

type hp struct{ sort.IntSlice }

func (h *hp) Push(v any) { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	n := len(h.IntSlice)
	v := h.IntSlice[n-1]
	h.IntSlice = h.IntSlice[:n-1]
	return v
}
func (h *hp) Less(i, j int) bool { return h.IntSlice[i] < h.IntSlice[j] }
