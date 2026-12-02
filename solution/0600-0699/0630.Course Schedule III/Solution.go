// ============================================================================
// 630. 课程表 III - 方法一：贪心 + 优先队列（大根堆）
//
// 【算法思路】
// 先按课程截止时间 lastDay 升序排列，保证先考虑截止更早的课程。
// 顺序遍历课程并将当前课程时长 duration 累加到总耗时 s 中、同时压入大根堆；若 s 超过当前课程截止时间 last，则从大根堆中弹出并放弃已选课程里耗时最长的一门（包括可能刚刚压入的自身），以最小代价腾出时间、保留最多门数。
//
// 【图示推演】
// courses 按 lastDay 排序: [100,200], [1000,1250], [200,1300], [2000,3200]
//   选 [100,200]:   s=100  <= 200,  堆=[100]
//   选 [1000,1250]: s=1100 <= 1250, 堆=[1000, 100]
//   选 [200,1300]:  s=1300 <= 1300, 堆=[1000, 200, 100]
//   选 [2000,3200]: s=3300 > 3200 -> 弹出堆顶 2000, s=1300, 堆大小=3
// 返回 3
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为课程总数。
// ============================================================================

func scheduleCourse(courses [][]int) int {
	// 按截止日期 lastDay 从早到晚排序
	sort.Slice(courses, func(i, j int) bool { return courses[i][1] < courses[j][1] })
	pq := &hp{}
	s := 0
	for _, e := range courses {
		duration, last := e[0], e[1]
		// 尝试加入当前课程并记录总时长
		s += duration
		pq.push(duration)
		// 总时长超出当前截止日期时，弹出大根堆堆顶最长课程以压缩耗时
		for s > last {
			s -= pq.pop()
		}
	}
	return pq.Len()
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
func (h *hp) push(v int) { heap.Push(h, v) }
func (h *hp) pop() int   { return heap.Pop(h).(int) }