// ============================================================================
// 630. 课程表 III - 方法一：贪心 + 优先队列（大根堆）
//
// 【题目描述】
// 这里有 n 门不同的在线课程，按从 1 到 n 编号。给你一个数组 courses ，其中 courses[i] = [duration_i, lastDay_i] 表示第 i 门课将会 持续 上 duration_i 天课，并且必须在不晚于 lastDay_i 的时候完成。
//
// 你的学期从第 1 天开始。且不能同时修读两门及两门以上的课程。
//
// 返回你最多可以修读的课程数目。
//
// 示例 1：
//
// 输入：courses = [[100, 200], [200, 1300], [1000, 1250], [2000, 3200]]
// 输出：3
// 解释：
// 这里一共有 4 门课程，但是你最多可以修 3 门：
// 首先，修第 1 门课，耗费 100 天，在第 100 天完成，在第 101 天开始下门课。
// 第二，修第 3 门课，耗费 1000 天，在第 1100 天完成，在第 1101 天开始下门课程。
// 第三，修第 2 门课，耗时 200 天，在第 1300 天完成。
// 第 4 门课现在不能修，因为将会在第 3300 天完成它，这已经超出了关闭日期。
//
// 示例 2：
//
// 输入：courses = [[1,2]]
// 输出：1
//
// 示例 3：
//
// 输入：courses = [[3,2],[4,3]]
// 输出：0
//
// 提示:
//
// - 1 <= courses.length <= 10^4
//
// - 1 <= duration_i, lastDay_i <= 10^4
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