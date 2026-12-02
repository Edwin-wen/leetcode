// ============================================================================
// 1942. 最小未被占据椅子的编号 - 方法一：排序 + 双优先队列（小根堆）
//
// 【算法思路】
// 为每位朋友绑定原始编号后，按到达时间 arrival 升序排序。
// 维护两个小根堆：idle 存储当前所有空闲椅子编号（初始为 0..n-1），busy 存储 (离开时间 leaving, 椅子编号 chair)。
// 按到达顺序处理每位朋友：先将 busy 中所有 leaving <= arrival 的已离开朋友弹出并归还椅子到 idle，再从 idle 堆顶取出最小编号椅子分配给当前朋友，若为 targetFriend 则直接返回。
//
// 【图示推演】
// 以 times = [[1,4],[2,3],[4,6]], targetFriend = 1 为例：
//   初始 idle = {0, 1, 2}, busy = {}
//   朋友 0 (到达 1, 离开 4)：取椅子 0 → busy={(4,0)}, idle={1,2}
//   朋友 1 (到达 2, 离开 3)：busy 堆顶 4 > 2 无归还，取椅子 1 → 命中 targetFriend，返回 1。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与每张椅子的入堆/出堆操作均为 O(n log n)。
// 空间复杂度：O(n)，两个优先队列最多各存储 n 个元素。
// ============================================================================

func smallestChair(times [][]int, targetFriend int) int {
	idle := hp{}
	busy := hp2{}
	for i := range times {
		times[i] = append(times[i], i)
		heap.Push(&idle, i)
	}
	// 按到达时间升序排列所有朋友
	sort.Slice(times, func(i, j int) bool { return times[i][0] < times[j][0] })
	for _, e := range times {
		arrival, leaving, i := e[0], e[1], e[2]
		// 弹出所有离开时间 <= 当前到达时间的记录，归还椅子到 idle 小根堆
		for len(busy) > 0 && busy[0].t <= arrival {
			heap.Push(&idle, heap.Pop(&busy).(pair).i)
		}
		// 取出编号最小的空闲椅子，若为目标朋友则直接返回
		j := heap.Pop(&idle).(int)
		if i == targetFriend {
			return j
		}
		heap.Push(&busy, pair{leaving, j})
	}
	return -1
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

type pair struct{ t, i int }
type hp2 []pair

func (h hp2) Len() int           { return len(h) }
func (h hp2) Less(i, j int) bool { return h[i].t < h[j].t || (h[i].t == h[j].t && h[i].i < h[j].i) }
func (h hp2) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp2) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp2) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }
