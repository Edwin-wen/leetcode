// ============================================================================
// 1499. 满足不等式的最大值 - 方法一：优先队列（大根堆）
// 【题目描述】
// 给你一个数组 points 和一个整数 k 。数组中每个元素都表示二维平面上的点的坐标，并按照横坐标 x 的值从小到大排序。也就是说 points[i] = [x_i, y_i] ，并且在 1 <= i < j <= points.length 的前提下， x_i < x_j 总成立。
//
// 请你找出 y_i + y_j + |x_i - x_j| 的 最大值，其中 |x_i - x_j| <= k 且 1 <= i < j <= points.length。
//
// 题目测试数据保证至少存在一对能够满足 |x_i - x_j| <= k 的点。
//
// 示例 1：
//
// 输入：points = [[1,3],[2,0],[5,10],[6,-10]], k = 1
// 输出：4
// 解释：前两个点满足 |x_i - x_j| <= 1 ，代入方程计算，则得到值 3 + 0 + |1 - 2| = 4 。第三个和第四个点也满足条件，得到值 10 + -10 + |5 - 6| = 1 。
// 没有其他满足条件的点，所以返回 4 和 1 中最大的那个。
//
// 示例 2：
//
// 输入：points = [[0,0],[3,0],[9,2]], k = 3
// 输出：3
// 解释：只有前两个点满足 |x_i - x_j| <= 3 ，代入方程后得到值 0 + 0 + |0 - 3| = 3 。
//
// 提示：
//
// - 2 <= points.length <= 10^5
//
// - points[i].length == 2
//
// - -10^8 <= x_i, y_i <= 10^8
//
// - 0 <= k <= 2 * 10^8
//
// - 对于所有的 1 <= i < j <= points.length，均有 x_i < x_j。
//
// - x_i 构成一个严格递增序列。
//
// 【算法思路】
// 由于横坐标 x 严格递增，当 i < j 时目标式可拆分为 (y_i - x_i) + (x_j + y_j)，且约束为 x_j - x_i <= k。
// 使用大根堆维护窗口内的 (y_i - x_i, x_i)（Python 用最小堆存相反数）：遍历到 (x, y) 时先弹出堆顶所有 x - x_i > k 的过期点，再用堆顶最大 y_i - x_i 与 x + y 相加更新答案。
// 【图示推演】
// points = [[1,3],[2,0],[5,10],[6,-10]], k = 1
// (1,3): 堆空, 入堆 (2, 1)
// (2,0): 2-1<=1 合法, ans = max(-inf, 2+0+2) = 4, 入堆 (-2, 2)
// (5,10): 弹出过期点 1,2, 入堆 (5, 5); (6,-10): ans = max(4, 6-10+5) = 4
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为点的数量。
// ============================================================================

func findMaxValueOfEquation(points [][]int, k int) int {
	ans := -(1 << 30)
	hp := hp{}
	for _, p := range points {
		x, y := p[0], p[1]
		// 移除堆顶所有不满足 x - x_i <= k 的过期点
		for hp.Len() > 0 && x-hp[0].x > k {
			heap.Pop(&hp)
		}
		if hp.Len() > 0 {
			// 用堆顶最大 y_i - x_i 组合当前 x + y 更新最大值
			ans = max(ans, x+y+hp[0].v)
		}
		// 将当前点 (y - x, x) 加入大根堆
		heap.Push(&hp, pair{y - x, x})
	}
	return ans
}

type pair struct{ v, x int }

type hp []pair

func (h hp) Len() int { return len(h) }
func (h hp) Less(i, j int) bool {
	a, b := h[i], h[j]
	return a.v > b.v
}
func (h hp) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)   { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }