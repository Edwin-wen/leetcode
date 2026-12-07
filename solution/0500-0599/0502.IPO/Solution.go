// ============================================================================
// 502. IPO - 方法一：贪心 + 优先队列（双堆）
//
// 【题目描述】
// 假设 力扣（LeetCode）即将开始 IPO 。为了以更高的价格将股票卖给风险投资公司，力扣 希望在 IPO 之前开展一些项目以增加其资本。 由于资源有限，它只能在 IPO 之前完成最多 k 个不同的项目。帮助 力扣 设计完成最多 k 个不同项目后得到最大总资本的方式。
//
// 给你 n 个项目。对于每个项目 i ，它都有一个纯利润 profits[i] ，和启动该项目需要的最小资本 capital[i] 。
//
// 最初，你的资本为 w 。当你完成一个项目时，你将获得纯利润，且利润将被添加到你的总资本中。
//
// 总而言之，从给定项目中选择 最多 k 个不同项目的列表，以 最大化最终资本 ，并输出最终可获得的最多资本。
//
// 答案保证在 32 位有符号整数范围内。
//
// 示例 1：
//
// 输入：k = 2, w = 0, profits = [1,2,3], capital = [0,1,1]
// 输出：4
// 解释：
// 由于你的初始资本为 0，你仅可以从 0 号项目开始。
// 在完成后，你将获得 1 的利润，你的总资本将变为 1。
// 此时你可以选择开始 1 号或 2 号项目。
// 由于你最多可以选择两个项目，所以你需要完成 2 号项目以获得最大的资本。
// 因此，输出最后最大化的资本，为 0 + 1 + 3 = 4。
//
// 示例 2：
//
// 输入：k = 3, w = 0, profits = [1,2,3], capital = [0,1,2]
// 输出：6
//
// 提示：
//
// - 1 <= k <= 10^5
//
// - 0 <= w <= 10^9
//
// - n == profits.length
//
// - n == capital.length
//
// - 1 <= n <= 10^5
//
// - 0 <= profits[i] <= 10^4
//
// - 0 <= capital[i] <= 10^9
//
// 【算法思路】
// 当前总资本 w 只增不减，已满足启动门槛的项目之后始终可用。先将所有项目按启动资本 capital[i] 放入小根堆 q1。
// 每轮在最多 k 次选择内，把 q1 中所有启动资本不超过 w 的项目弹出并把纯利润压入大根堆 q2；随后贪心地从 q2 取出最大纯利润累加到 w，若 q2 为空则提前结束。
//
// 【图示推演】
// 以 k = 2, w = 0, profits = [1, 2, 3], capital = [0, 1, 1] 为例：
// 初始小根堆 q1: [(0,1), (1,2), (1,3)]，大根堆 q2: []
// 第 1 轮 (w=0)：解锁 (0,1) 入 q2=[1] -> 选利润 1，w 增至 1
// 第 2 轮 (w=1)：解锁 (1,2), (1,3) 入 q2=[3, 2] -> 选利润 3，w 增至 4 -> 返回 4
//
// 【复杂度分析】
// 时间复杂度 O((n + k) log n)，空间复杂度 O(n)，其中 n 为项目总数。
// ============================================================================

func findMaximizedCapital(k int, w int, profits []int, capital []int) int {
	q1 := hp2{}
	// 构建按启动资本升序的小根堆 q1
	for i, c := range capital {
		heap.Push(&q1, pair{c, profits[i]})
	}
	q2 := hp{}
	for k > 0 {
		// 将当前资金 w 足以启动的项目全部转移到大根堆 q2
		for len(q1) > 0 && q1[0].c <= w {
			heap.Push(&q2, heap.Pop(&q1).(pair).p)
		}
		if q2.Len() == 0 {
			break
		}
		// 取出利润最大的项目累加到当前总资本 w
		w += heap.Pop(&q2).(int)
		k--
	}
	return w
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

type pair struct{ c, p int }
type hp2 []pair

func (h hp2) Len() int           { return len(h) }
func (h hp2) Less(i, j int) bool { return h[i].c < h[j].c }
func (h hp2) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp2) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp2) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }