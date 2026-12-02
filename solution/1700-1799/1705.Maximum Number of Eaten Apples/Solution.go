// ============================================================================
// 1705. 吃苹果的最大数目 - 方法一：贪心 + 优先队列
// 【算法思路】
// 每天最多吃 1 个未腐烂苹果，贪心策略是优先吃最早腐烂的苹果，以最大化后续可食用苹果数量。
// 使用小根堆维护二元组 (最后可食用日 i + days[i] - 1, 苹果数量)：每天先把新长出的苹果入堆，再弹出已腐烂的批次，然后从堆顶吃掉 1 个苹果并写回剩余数量，直到第 n 天结束且堆为空。
// 【图示推演】
// 以 apples = [1, 2, 3], days = [3, 2, 1] 为例：
// i=0: 入堆 (2, 1) -> 吃 (2, 1) -> ans=1, 堆空
// i=1: 入堆 (2, 2) -> 吃 (2, 2) -> 剩 (2, 1), ans=2
// i=2: 入堆 (2, 3) -> 吃 (2, 1) -> ans=3；后续 i=3 时 (2, 3) 已过期弹出
// 【复杂度分析】
// 时间复杂度：O((n + M) log n)；空间复杂度：O(n)，其中 n 为天数，M = max(days)。
// ============================================================================

func eatenApples(apples []int, days []int) int {
	var h hp
	ans, n := 0, len(apples)
	for i := 0; i < n || len(h) > 0; i++ {
		if i < n && apples[i] > 0 {
			// 将当天新苹果的 (最后可食用日, 数量) 压入小根堆
			heap.Push(&h, pair{i + days[i] - 1, apples[i]})
		}
		// 弹出所有已过期的苹果批次
		for len(h) > 0 && h[0].first < i {
			heap.Pop(&h)
		}
		if len(h) > 0 {
			// 吃掉堆顶最早过期批次的 1 个苹果，耗尽或次日过期则出堆
			h[0].second--
			if h[0].first == i || h[0].second == 0 {
				heap.Pop(&h)
			}
			ans++
		}
	}
	return ans
}

type pair struct {
	first  int
	second int
}

type hp []pair

func (a hp) Len() int           { return len(a) }
func (a hp) Swap(i, j int)      { a[i], a[j] = a[j], a[i] }
func (a hp) Less(i, j int) bool { return a[i].first < a[j].first }
func (a *hp) Push(x any)        { *a = append(*a, x.(pair)) }
func (a *hp) Pop() any          { l := len(*a); t := (*a)[l-1]; *a = (*a)[:l-1]; return t }