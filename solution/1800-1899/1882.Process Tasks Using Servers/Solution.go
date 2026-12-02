// ============================================================================
// 1882. 使用服务器处理任务 - 方法一：双优先队列（小根堆）模拟
//
// 【算法思路】
// 维护两个小根堆：空闲堆 idle 按 (权重, 下标) 排序，忙碌堆 busy 按 (恢复空闲时刻, 权重, 下标) 排序。初始时所有服务器均在 idle 中。
// 按时间 j = 0, 1, ..., m-1 依次处理第 j 项任务：先把 busy 中所有恢复时刻 <= j 的服务器弹出并放回 idle。
// 若 idle 非空，取出最优空闲服务器处理任务，其新恢复时刻为 j + tasks[j]；若 idle 为空，则从 busy 取出最早恢复的服务器，紧接着处理该任务，其新恢复时刻为原恢复时刻 + tasks[j]。
//
// 【图示推演】
// 示例: servers = [3, 3, 2], tasks = [1, 2, 3]
// 初始 idle = [(2,2), (3,0), (3,1)], busy = []
// j=0 (t=1): 选 idle 堆顶 (2,2) -> ans[0]=2, busy=[(1,2,2)]
// j=1 (t=2): busy 堆顶 1<=1 归还 idle -> 选 (2,2) -> ans[1]=2, busy=[(3,2,2)]
// j=2 (t=3): busy 堆顶 3>2 无归还 -> 选 idle 堆顶 (3,0) -> ans[2]=0, busy=[(3,2,2),(5,3,0)]
//
// 【复杂度分析】
// - 时间复杂度：O((n + m) log n)，其中 n 为服务器数，m 为任务数。
// - 空间复杂度：O(n)，两个堆中总共始终保存 n 台服务器。
// ============================================================================

func assignTasks(servers []int, tasks []int) (ans []int) {
	idle := hp{}
	busy := hp2{}
	for i, x := range servers {
		heap.Push(&idle, pair{x, i})
	}
	for j, t := range tasks {
		// 将恢复时刻 <= j 的忙碌服务器归还空闲堆
		for len(busy) > 0 && busy[0].w <= j {
			p := heap.Pop(&busy).(tuple)
			heap.Push(&idle, pair{p.s, p.i})
		}
		// 空闲堆非空时直接分配最优空闲服务器
		if idle.Len() > 0 {
			p := heap.Pop(&idle).(pair)
			ans = append(ans, p.i)
			heap.Push(&busy, tuple{j + t, p.s, p.i})
		} else {
			// 全部忙碌时弹出最早空闲的服务器并顺延其结束时间
			p := heap.Pop(&busy).(tuple)
			ans = append(ans, p.i)
			heap.Push(&busy, tuple{p.w + t, p.s, p.i})
		}
	}
	return
}

type pair struct {
	s int
	i int
}

type hp []pair

func (h hp) Len() int { return len(h) }
func (h hp) Less(i, j int) bool {
	a, b := h[i], h[j]
	return a.s < b.s || a.s == b.s && a.i < b.i
}
func (h hp) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)   { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }

type tuple struct {
	w int
	s int
	i int
}

type hp2 []tuple

func (h hp2) Len() int { return len(h) }
func (h hp2) Less(i, j int) bool {
	a, b := h[i], h[j]
	return a.w < b.w || a.w == b.w && (a.s < b.s || a.s == b.s && a.i < b.i)
}
func (h hp2) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp2) Push(v any)   { *h = append(*h, v.(tuple)) }
func (h *hp2) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }
