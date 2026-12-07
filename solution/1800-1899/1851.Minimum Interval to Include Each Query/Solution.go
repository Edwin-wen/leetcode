// ============================================================================
// 1851. 包含每个查询的最小区间 - 方法一：离线排序 + 优先队列（小根堆）
//
// 【题目描述】
// 给你一个二维整数数组 intervals ，其中 intervals[i] = [left_i, right_i] 表示第 i 个区间开始于 left_i 、结束于 right_i（包含两侧取值，闭区间）。区间的 长度 定义为区间中包含的整数数目，更正式地表达是 right_i - left_i + 1 。
//
// 再给你一个整数数组 queries 。第 j 个查询的答案是满足 left_i <= queries[j] <= right_i 的 长度最小区间 i 的长度 。如果不存在这样的区间，那么答案是 -1 。
//
// 以数组形式返回对应查询的所有答案。
//
// 示例 1：
//
// 输入：intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5]
// 输出：[3,3,1,4]
// 解释：查询处理如下：
// - Query = 2 ：区间 [2,4] 是包含 2 的最小区间，答案为 4 - 2 + 1 = 3 。
// - Query = 3 ：区间 [2,4] 是包含 3 的最小区间，答案为 4 - 2 + 1 = 3 。
// - Query = 4 ：区间 [4,4] 是包含 4 的最小区间，答案为 4 - 4 + 1 = 1 。
// - Query = 5 ：区间 [3,6] 是包含 5 的最小区间，答案为 6 - 3 + 1 = 4 。
//
// 示例 2：
//
// 输入：intervals = [[2,3],[2,5],[1,8],[20,25]], queries = [2,19,5,22]
// 输出：[2,-1,4,6]
// 解释：查询处理如下：
// - Query = 2 ：区间 [2,3] 是包含 2 的最小区间，答案为 3 - 2 + 1 = 2 。
// - Query = 19：不存在包含 19 的区间，答案为 -1 。
// - Query = 5 ：区间 [2,5] 是包含 5 的最小区间，答案为 5 - 2 + 1 = 4 。
// - Query = 22：区间 [20,25] 是包含 22 的最小区间，答案为 25 - 20 + 1 = 6 。
//
// 提示：
//
// - 1 <= intervals.length <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - intervals[i].length == 2
//
// - 1 <= left_i <= right_i <= 10^7
//
// - 1 <= queries[j] <= 10^7
//
// 【算法思路】
// 1. 将所有区间按左端点升序排序，将所有查询附带原始下标后按查询值升序排序（离线处理）。
// 2. 维护一个小根堆 pq，存储候选区间的 (区间长度, 右端点)。按查询值 x 从小到大依次处理：
//    - 将所有左端点 <= x 的区间加入小根堆；
//    - 将堆顶所有右端点 < x 的已过期区间弹出；
//    - 此时若堆非空，堆顶区间必覆盖 x 且长度最小，将其长度填入对应答案位置。
//
// 【图示推演】
// 以 intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5] 为例：
//   x=2: 入堆 [1,4](len=4), [2,4](len=3) -> 堆顶 (3,4) -> ans[0]=3
//   x=3: 入堆 [3,6](len=4) -> 堆顶 (3,4) 仍有效 -> ans[1]=3
//   x=4: 入堆 [4,4](len=1) -> 堆顶 (1,4) -> ans[2]=1
//   x=5: 弹出右端 < 5 的 (1,4),(3,4),(4,4) -> 堆顶 (4,6) -> ans[3]=4
//
// 【复杂度分析】
// - 时间复杂度：O(n log n + m log m)，排序及每个区间最多入堆和出堆各一次，其中 n 为区间数，m 为查询数。
// - 空间复杂度：O(n + m)，小根堆与离线查询数组。
// ============================================================================

func minInterval(intervals [][]int, queries []int) []int {
	n, m := len(intervals), len(queries)
	// 按左端点对区间升序排序
	sort.Slice(intervals, func(i, j int) bool { return intervals[i][0] < intervals[j][0] })
	qs := make([][2]int, m)
	ans := make([]int, m)
	for i := range qs {
		qs[i] = [2]int{queries[i], i}
		ans[i] = -1
	}
	// 按查询坐标升序离线排序
	sort.Slice(qs, func(i, j int) bool { return qs[i][0] < qs[j][0] })
	pq := hp{}
	i := 0
	for _, q := range qs {
		x, j := q[0], q[1]
		// 将左端点不超过当前查询 x 的区间入小根堆
		for i < n && intervals[i][0] <= x {
			a, b := intervals[i][0], intervals[i][1]
			heap.Push(&pq, pair{b - a + 1, b})
			i++
		}
		// 弹出堆顶已无法覆盖 x 的过期区间
		for len(pq) > 0 && pq[0].r < x {
			heap.Pop(&pq)
		}
		if len(pq) > 0 {
			// 堆顶元素长度即为当前查询的最小区间长度
			ans[j] = pq[0].v
		}
	}
	return ans
}

type pair struct{ v, r int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].v < h[j].v }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }