// ============================================================================
// 1942. 最小未被占据椅子的编号 - 方法一：排序 + 双优先队列（小根堆）
//
// 【题目描述】
// 有 n 个朋友在举办一个派对，这些朋友从 0 到 n - 1 编号。派对里有 无数 张椅子，编号为 0 到 infinity 。当一个朋友到达派对时，他会占据 编号最小 且未被占据的椅子。
//
// - 比方说，当一个朋友到达时，如果椅子 0 ，1 和 5 被占据了，那么他会占据 2 号椅子。
//
// 当一个朋友离开派对时，他的椅子会立刻变成未占据状态。如果同一时刻有另一个朋友到达，可以立即占据这张椅子。
//
// 给你一个下标从 0 开始的二维整数数组 times ，其中 times[i] = [arrival_i, leaving_i] 表示第 i 个朋友到达和离开的时刻，同时给你一个整数 targetFriend 。所有到达时间 互不相同 。
//
// 请你返回编号为 targetFriend 的朋友占据的 椅子编号 。
//
// 示例 1：
//
// 输入：times = [[1,4],[2,3],[4,6]], targetFriend = 1
// 输出：1
// 解释：
// - 朋友 0 时刻 1 到达，占据椅子 0 。
// - 朋友 1 时刻 2 到达，占据椅子 1 。
// - 朋友 1 时刻 3 离开，椅子 1 变成未占据。
// - 朋友 0 时刻 4 离开，椅子 0 变成未占据。
// - 朋友 2 时刻 4 到达，占据椅子 0 。
// 朋友 1 占据椅子 1 ，所以返回 1 。
//
// 示例 2：
//
// 输入：times = [[3,10],[1,5],[2,6]], targetFriend = 0
// 输出：2
// 解释：
// - 朋友 1 时刻 1 到达，占据椅子 0 。
// - 朋友 2 时刻 2 到达，占据椅子 1 。
// - 朋友 0 时刻 3 到达，占据椅子 2 。
// - 朋友 1 时刻 5 离开，椅子 0 变成未占据。
// - 朋友 2 时刻 6 离开，椅子 1 变成未占据。
// - 朋友 0 时刻 10 离开，椅子 2 变成未占据。
// 朋友 0 占据椅子 2 ，所以返回 2 。
//
// 提示：
//
// - n == times.length
//
// - 2 <= n <= 10^4
//
// - times[i].length == 2
//
// - 1 <= arrival_i < leaving_i <= 10^5
//
// - 0 <= targetFriend <= n - 1
//
// - 每个 arrival_i 时刻 互不相同 。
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
