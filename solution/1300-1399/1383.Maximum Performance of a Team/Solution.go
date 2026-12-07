// ============================================================================
// 1383. 最大的团队表现值 - 方法一：贪心 + 优先队列（小根堆）
// 【题目描述】
// 给定两个整数 n 和 k，以及两个长度为 n 的整数数组 speed 和 efficiency。现有 n 名工程师，编号从 1 到 n。其中 speed[i] 和 efficiency[i] 分别代表第 i 位工程师的速度和效率。
//
// 从这 n 名工程师中最多选择 k 名不同的工程师，使其组成的团队具有最大的团队表现值。
//
// 团队表现值 的定义为：一个团队中「所有工程师速度的和」乘以他们「效率值中的最小值」。
//
// 请你返回该团队的最大团队表现值，由于答案可能很大，请你返回结果对 10^9 + 7 取余后的结果。
//
// 示例 1：
//
// 输入：n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 2
// 输出：60
// 解释：
// 我们选择工程师 2（speed=10 且 efficiency=4）和工程师 5（speed=5 且 efficiency=7）。他们的团队表现值为 performance = (10 + 5) * min(4, 7) = 60 。
//
// 示例 2：
//
// 输入：n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 3
// 输出：68
// 解释：
// 此示例与第一个示例相同，除了 k = 3 。我们可以选择工程师 1 ，工程师 2 和工程师 5 得到最大的团队表现值。表现值为 performance = (2 + 10 + 5) * min(5, 4, 7) = 68 。
//
// 示例 3：
//
// 输入：n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 4
// 输出：72
//
// 提示：
//
// - 1 <= k <= n <= 10^5
//
// - speed.length == n
//
// - efficiency.length == n
//
// - 1 <= speed[i] <= 10^5
//
// - 1 <= efficiency[i] <= 10^8
//
// 【算法思路】
// 团队表现值 = 速度和 × 效率最小值。为消除两个变量的相互制约，将所有工程师按效率从大到小排序并依次枚举。
// 当遍历到第 i 位工程师 (s, e) 时，其效率 e 必为当前已考虑工程师中的最小效率；此时只需在已选工程师中保留速度最大的至多 k 个（包含当前工程师）。
// 使用小根堆维护已选工程师的速度，累加当前速度 tot += s 并用 tot * e 更新答案；若堆大小达到 k，则提前弹出堆顶最小速度并从 tot 中减去，为下一轮腾出位置。
// 【图示推演】
// n=6, k=2, 按效率降序: (1,9), (5,7), (2,5), (10,4), (3,3), (8,2)
// (1,9): tot=1, ans=1*9=9, 堆=[1]
// (5,7): tot=6, ans=max(9,6*7)=42, 堆=[1,5] 满k=2 -> 弹出1, tot=5, 堆=[5]
// (2,5): tot=7, ans=max(42,7*5)=42, 堆=[2,5] 满k=2 -> 弹出2, tot=5, 堆=[5]
// (10,4): tot=15, ans=max(42,15*4)=60, 堆=[5,10] 满k=2 -> 弹出5, tot=10
// 最终返回 ans % (10^9 + 7) = 60
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，每个元素最多入堆出堆一次耗时 O(n log k)。
// 空间复杂度：O(n)，用于存储排序后的工程师数组及大小不超过 k 的小根堆。
// ============================================================================

func maxPerformance(n int, speed []int, efficiency []int, k int) int {
	t := make([][]int, n)
	for i, s := range speed {
		t[i] = []int{s, efficiency[i]}
	}
	// 按效率从高到低排序，依次作为团队效率最小值
	sort.Slice(t, func(i, j int) bool { return t[i][1] > t[j][1] })
	var mod int = 1e9 + 7
	ans, tot := 0, 0
	pq := hp{}
	for _, x := range t {
		s, e := x[0], x[1]
		tot += s
		// 用当前速度和乘以当前效率更新最大表现值
		ans = max(ans, tot*e)
		heap.Push(&pq, s)
		// 小根堆大小达到 k 时弹出最小速度，维护最大速度和
		if pq.Len() == k {
			tot -= heap.Pop(&pq).(int)
		}
	}
	return ans % mod
}

type hp struct{ sort.IntSlice }

func (h *hp) Push(v any) { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}
func (h *hp) Less(i, j int) bool { return h.IntSlice[i] < h.IntSlice[j] }