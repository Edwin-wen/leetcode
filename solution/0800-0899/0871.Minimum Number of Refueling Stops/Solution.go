// ============================================================================
// 871. 最低加油次数 - 方法一：贪心 + 优先队列（大根堆）
//
// 【算法思路】
// 把终点 [target, 0] 也视作最后一个加油站，从起点出发依次驶向每个位置。每到达一个位置，油箱消耗 dist = pos - pre 升汽油。
// 只要剩余油量 startFuel < 0，就贪心地从「已经路过但尚未加油」的加油站中挑选油量最大的一个补油（用大根堆维护），每补一次油答案 ans 加 1。
// 若堆已空但油量仍小于 0，说明无法到达该位置，返回 -1；否则将当前加油站的油量入堆并继续前进。
//
// 【图示推演】
// 示例：target = 100, startFuel = 10, stations = [[10,60],[20,30],[30,30],[60,40]]
// 追加终点 [100, 0]，初始 pre=0, fuel=10, pq=[]
// 到 pos=10:  fuel=0  >=0 -> 60入堆, pq=[60]
// 到 pos=20:  fuel=-10 <0 -> 弹60(ans=1), fuel=50 -> 30入堆, pq=[30]
// 到 pos=30:  fuel=40 >=0 -> 30入堆, pq=[30,30]
// 到 pos=60:  fuel=10 >=0 -> 40入堆, pq=[40,30,30]
// 到 pos=100: fuel=-30 <0 -> 弹40(ans=2), fuel=10 >=0
// 到达终点，返回 ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 n 为加油站数量，每个加油站至多入堆和出堆各一次。
// - 空间复杂度：O(n)，优先队列最多存储 n 个加油站的油量。
// ============================================================================

func minRefuelStops(target int, startFuel int, stations [][]int) int {
	pq := &hp{}
	ans, pre := 0, 0
	// 把终点当作油量为 0 的最后一站加入遍历列表
	stations = append(stations, []int{target, 0})
	for _, station := range stations {
		pos, fuel := station[0], station[1]
		dist := pos - pre
		// 减去行驶到当前站所消耗的汽油
		startFuel -= dist
		// 油量不足时不断从大根堆取出最大油量进行补油
		for startFuel < 0 && pq.Len() > 0 {
			startFuel += heap.Pop(pq).(int)
			ans++
		}
		if startFuel < 0 {
			return -1
		}
		// 将当前站的油量压入大根堆供后续使用
		heap.Push(pq, fuel)
		pre = pos
	}
	return ans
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
