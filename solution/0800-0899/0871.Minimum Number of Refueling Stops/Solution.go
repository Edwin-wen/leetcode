// ============================================================================
// 871. 最低加油次数 - 方法一：贪心 + 优先队列（大根堆）
//
// 【题目描述】
// 汽车从起点出发驶向目的地，该目的地位于出发位置东面 target 英里处。
//
// 沿途有加油站，用数组 stations 表示。其中 stations[i] = [position_i, fuel_i] 表示第 i 个加油站位于出发位置东面 position_i 英里处，并且有 fuel_i 升汽油。
//
// 假设汽车油箱的容量是无限的，其中最初有 startFuel 升燃料。它每行驶 1 英里就会用掉 1 升汽油。当汽车到达加油站时，它可能停下来加油，将所有汽油从加油站转移到汽车中。
//
// 为了到达目的地，汽车所必要的最低加油次数是多少？如果无法到达目的地，则返回 -1 。
//
// 注意：如果汽车到达加油站时剩余燃料为 0，它仍然可以在那里加油。如果汽车到达目的地时剩余燃料为 0，仍然认为它已经到达目的地。
//
// 示例 1：
//
// 输入：target = 1, startFuel = 1, stations = []
// 输出：0
// 解释：可以在不加油的情况下到达目的地。
//
// 示例 2：
//
// 输入：target = 100, startFuel = 1, stations = [[10,100]]
// 输出：-1
// 解释：无法抵达目的地，甚至无法到达第一个加油站。
//
// 示例 3：
//
// 输入：target = 100, startFuel = 10, stations = [[10,60],[20,30],[30,30],[60,40]]
// 输出：2
// 解释：
// 出发时有 10 升燃料。
// 开车来到距起点 10 英里处的加油站，消耗 10 升燃料。将汽油从 0 升加到 60 升。
// 然后，从 10 英里处的加油站开到 60 英里处的加油站（消耗 50 升燃料），
// 并将汽油从 10 升加到 50 升。然后开车抵达目的地。
// 沿途在两个加油站停靠，所以返回 2 。
//
// 提示：
//
// - 1 <= target, startFuel <= 10^9
//
// - 0 <= stations.length <= 500
//
// - 1 <= position_i < position_i+1 < target
//
// - 1 <= fuel_i < 10^9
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
