// ============================================================================
// 2462. 雇佣 K 位工人的总代价 - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 若 candidates * 2 >= n，首尾候选区已覆盖全部工人，直接排序取最小的 k 个代价之和即可。
// 否则使用小根堆维护首尾各 candidates 名工人的 (代价, 下标)（代价相同时下标小者优先），并用双指针 l = candidates、r = n - candidates - 1 指向中间未入堆区间的左右边界。
// 进行 k 轮雇佣：每次弹出堆顶最小代价工人并累加代价；若中间仍有未入堆工人（l <= r），根据弹出工人的下标 i < l 判断其来自左侧还是右侧，从对应一侧补入一名新工人并移动指针。
//
// 【图示推演】
// 示例：costs = [17,12,10,2,7,2,11,20,8], k = 3, candidates = 4
// 初始左4人 [17,12,10,2] 与右4人 [2,11,20,8] 入堆，中间仅剩 l=r=4 (7)
// 第1轮: 弹出 (2, 3) (左侧) -> 补入 l=4 (7), l=5 > r=4
// 第2轮: 弹出 (2, 5) -> l>r 不再补入
// 第3轮: 弹出 (7, 4) -> 总代价 = 2 + 2 + 7 = 11
//
// 【复杂度分析】
// - 时间复杂度：O((k + candidates) log(candidates))（退化排序分支为 O(n log n)）。
// - 空间复杂度：O(candidates)，小根堆最多同时存储 2 * candidates 个元素。
// ============================================================================

func totalCost(costs []int, k int, candidates int) (ans int64) {
	n := len(costs)
	// 两端候选区覆盖全数组时直接排序求和
	if candidates*2 > n {
		sort.Ints(costs)
		for _, x := range costs[:k] {
			ans += int64(x)
		}
		return
	}
	pq := hp{}
	// 初始化小根堆，放入首尾各 candidates 名工人
	for i, x := range costs[:candidates] {
		heap.Push(&pq, pair{x, i})
		heap.Push(&pq, pair{costs[n-i-1], n - i - 1})
	}
	l, r := candidates, n-candidates-1
	for ; k > 0; k-- {
		p := heap.Pop(&pq).(pair)
		ans += int64(p.cost)
		if l > r {
			continue
		}
		// 若仍有未入堆工人，从刚被雇佣工人所在的一侧补入新候选人
		if p.i < l {
			heap.Push(&pq, pair{costs[l], l})
			l++
		} else {
			heap.Push(&pq, pair{costs[r], r})
			r--
		}
	}
	return
}

type pair struct{ cost, i int }
type hp []pair

func (h hp) Len() int { return len(h) }
func (h hp) Less(i, j int) bool {
	return h[i].cost < h[j].cost || (h[i].cost == h[j].cost && h[i].i < h[j].i)
}
func (h hp) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)   { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }