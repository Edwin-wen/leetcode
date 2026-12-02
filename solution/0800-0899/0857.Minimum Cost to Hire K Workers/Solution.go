// ============================================================================
// 857. 雇佣 K 名工人的最低成本 - 方法一：贪心 + 优先队列（大根堆）
// 【算法思路】
// 若选定 k 名工人，设总工作质量为 tot、组内统一时薪（单位质量工资）为 r，则每名工人所得 r * q_i >= w_i 要求 r >= max(w_i / q_i)。
// 总成本为 tot * r，因此将所有工人按性价比倒数（单位质量期望工资 ratio = w_i / q_i）升序排列并依次枚举作为组内最大比率。
// 遍历时用大根堆维护当前已选工人的质量 q_i：当堆内超过或等于 k 人时先计算 tot * ratio 更新最小成本，随后弹出堆顶最大质量以保证后续候选人的质量总和 tot 最小。
//
// 【图示推演】
// quality = [10,20,5], wage = [70,50,30], k = 2
// 按 wage/quality 升序: (2.5, q=20), (6.0, q=5), (7.0, q=10)
// 加入 (2.5, 20): 堆=[20], tot=20 (<k)
// 加入 (6.0, 5):  堆=[20, 5], tot=25 (==k) ─> ans=25*6.0=150; 弹出堆顶 20, tot=5
// 加入 (7.0, 10): 堆=[10, 5], tot=15 (==k) ─> ans=min(150, 15*7.0)=105; 弹出 10
// 返回最低总成本 105.0
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，每个工人至多入堆出堆一次。
// 空间复杂度：O(n)，用于存储排序数组与大小为 k 的优先队列。
// ============================================================================

func mincostToHireWorkers(quality []int, wage []int, k int) float64 {
	t := []pair{}
	for i, q := range quality {
		t = append(t, pair{float64(wage[i]) / float64(q), q})
	}
	// 按单位质量期望工资升序排序，枚举小组的时薪瓶颈
	sort.Slice(t, func(i, j int) bool { return t[i].x < t[j].x })
	tot := 0
	var ans float64 = 1e18
	pq := hp{}
	for _, e := range t {
		tot += e.q
		// 将当前工人质量压入大根堆，保持堆中质量之和尽可能小
		heap.Push(&pq, e.q)
		if pq.Len() == k {
			// 达到 k 人时结算总花费，并移除质量最大者为后续腾出空间
			ans = min(ans, float64(tot)*e.x)
			tot -= heap.Pop(&pq).(int)
		}
	}
	return ans
}

type pair struct {
	x float64
	q int
}

type hp struct{ sort.IntSlice }

func (h *hp) Push(v any) { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}
func (h *hp) Less(i, j int) bool { return h.IntSlice[i] > h.IntSlice[j] }