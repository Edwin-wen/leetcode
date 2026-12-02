// ============================================================================
// 2532. 过桥的时间 - 方法一：四个优先队列 + 事件驱动模拟
// 【算法思路】
// 先按效率从高到低（left + right 升序，相同时原下标升序）对工人排序，排序后下标越大效率越低、过桥优先级越高。
// 使用四个优先队列模拟状态：waitInLeft / waitInRight（大根堆，按效率最低优先）存放两岸等待过桥的工人；workInLeft / workInRight（小根堆，按完成时刻最早优先）存放正在仓库装卸箱子的工人。
// 事件驱动推进时钟 cur：每轮先把完成时刻 <= cur 的装卸工人移回对应等待堆；若两岸均无等待过桥者，直接将 cur 快进到最早的装卸完成时刻；否则优先让右岸等待者过桥（若所有箱子已搬完且右岸无人，直接返回 cur），若右岸无人且还有剩余箱子 n > 0 则派左岸等待者过桥并令 n 减 1。
// 【图示推演】
// 以 n=1, k=3, time=[[1,1,2,1],[1,1,3,1],[1,1,4,1]] 为例（排序后 0,1,2 效率递减）：
//   t=0: 派效率最低的工人 2 左->右 (耗时 1)，n=0，t=1 开始 pick (完成于 t=2)
//   t=1: 无等待者 -> 快进 cur=2 -> 工人 2 进入 waitInRight
//   t=2: 工人 2 右->左 (耗时 4) -> cur=6，此时 n=0 且右岸空 -> 返回 6。
// 【复杂度分析】
// 时间复杂度：O((n + k) log k)；空间复杂度：O(k)。
// ============================================================================

func findCrossingTime(n int, k int, time [][]int) int {
	// 按过桥总耗时稳定升序排序，下标越大效率越低
	sort.SliceStable(time, func(i, j int) bool { return time[i][0]+time[i][2] < time[j][0]+time[j][2] })
	waitInLeft := hp{}
	waitInRight := hp{}
	workInLeft := hp2{}
	workInRight := hp2{}
	for i := range time {
		heap.Push(&waitInLeft, i)
	}
	cur := 0
	for {
		for len(workInLeft) > 0 {
			if workInLeft[0].t > cur {
				break
			}
			heap.Push(&waitInLeft, heap.Pop(&workInLeft).(pair).i)
		}
		for len(workInRight) > 0 {
			if workInRight[0].t > cur {
				break
			}
			heap.Push(&waitInRight, heap.Pop(&workInRight).(pair).i)
		}
		leftToGo := n > 0 && waitInLeft.Len() > 0
		rightToGo := waitInRight.Len() > 0
		// 当前两岸均无可过桥工人，将时钟快进到最早的装卸完成时刻
		if !leftToGo && !rightToGo {
			nxt := 1 << 30
			if len(workInLeft) > 0 {
				nxt = min(nxt, workInLeft[0].t)
			}
			if len(workInRight) > 0 {
				nxt = min(nxt, workInRight[0].t)
			}
			cur = nxt
			continue
		}
		// 右岸等待者优先过桥；若已无剩余箱子且右岸清空则返回 cur
		if rightToGo {
			i := heap.Pop(&waitInRight).(int)
			cur += time[i][2]
			if n == 0 && waitInRight.Len() == 0 && len(workInRight) == 0 {
				return cur
			}
			heap.Push(&workInLeft, pair{cur + time[i][3], i})
		} else {
			// 左岸派出效率最低的工人去右岸搬运下一个箱子
			i := heap.Pop(&waitInLeft).(int)
			cur += time[i][0]
			n--
			heap.Push(&workInRight, pair{cur + time[i][1], i})
		}
	}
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

type pair struct{ t, i int }
type hp2 []pair

func (h hp2) Len() int           { return len(h) }
func (h hp2) Less(i, j int) bool { return h[i].t < h[j].t }
func (h hp2) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp2) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp2) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }