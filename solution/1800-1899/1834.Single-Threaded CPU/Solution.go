// ============================================================================
// 1834. 单线程 CPU - 方法一：排序 + 优先队列（小根堆）
//
// 【算法思路】
// 1. 为每个任务附带原始下标后，按入队时间 enqueueTime 升序排序。
// 2. 维护当前时间 t 和小根堆 q（按「执行时间 processingTime 优先、原始下标次之」排序），存放所有已到达（enqueueTime <= t）的待执行任务。
// 3. 若堆为空，说明当前空闲，直接将时间 t 快进到下一未入队任务的入队时间；将所有到达时间 <= t 的任务入堆后，弹出堆顶执行并累加 t += pt。
//
// 【图示推演】
// 以 tasks = [[1,2],[2,4],[3,2],[4,1]] 为例（附下标后已按入队时间有序）：
//   初始 t=0, q=[] -> 堆空，t 跳至 1 -> 任务0(pt=2,idx=0)入堆 -> 弹出 0，ans=[0], t=3
//   t=3 -> 任务1(4,1)、任务2(2,2)入堆 -> 堆顶为 (2,2) -> 弹出 2，ans=[0,2], t=5
//   t=5 -> 任务3(1,3)入堆 -> 堆顶为 (1,3) -> 弹出 3，ans=[0,2,3], t=6
//   t=6 -> 弹出 (4,1) -> ans=[0,2,3,1], t=10，结束
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序与每个任务入堆/出堆各一次均需 O(n log n)。
// - 空间复杂度：O(n)，优先队列与结果数组占用 O(n) 空间。
// ============================================================================

func getOrder(tasks [][]int) (ans []int) {
	for i := range tasks {
		// 追加原始下标，保留任务编号
		tasks[i] = append(tasks[i], i)
	}
	// 按入队时间升序排序
	sort.Slice(tasks, func(i, j int) bool { return tasks[i][0] < tasks[j][0] })
	q := hp{}
	i, t, n := 0, 0, len(tasks)
	for len(q) > 0 || i < n {
		if len(q) == 0 {
			// 堆空说明 CPU 空闲，快进时间至下一任务入队时刻
			t = max(t, tasks[i][0])
		}
		// 将所有到达时间不超过 t 的任务入小根堆
		for i < n && tasks[i][0] <= t {
			heap.Push(&q, pair{tasks[i][1], tasks[i][2]})
			i++
		}
		// 弹出执行时间最短、下标最小的任务并推进时间 t
		p := heap.Pop(&q).(pair)
		ans = append(ans, p.i)
		t += p.t
	}
	return
}

type pair struct{ t, i int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].t < h[j].t || (h[i].t == h[j].t && h[i].i < h[j].i) }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }