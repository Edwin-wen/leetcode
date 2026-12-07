// ============================================================================
// 4068. 考虑空闲时间的会议最大收益 - 方法一：排序 + 二分 + 动态规划
// 【算法思路】
// 将会议按结束时间升序排序，设 f[i] 为最后选择第 i 场会议时的最大总收益。若前一场选满足 end_j <= start_i 的会议 j，则 f[i] = revenue_i + start_i + max(f[j] - end_j)。
// 维护前缀最大值 preMax[k] = max_{j < k}(f[j] - end_j)。处理第 i 场会议时，二分查找首个结束时间大于 start_i 的位置 j，若存在合法前驱则累加 preMax[j] + start_i，并用 f[i] - end_i 更新 preMax[i + 1]。
// 【图示推演】
// 示例: meetings = [[2, 5, 4], [6, 8, 3]] (已按 end 排序)
// i=0 [2,5,4]: 无合法前驱 -> val = 4, ans = 4, preMax[1] = 4 - 5 = -1
// i=1 [6,8,3]: start=6 >= end_0=5, 二分得 j=1 -> val = 3 + preMax[1] + 6 = 8
// ans = max(4, 8) = 8 (收益 4+3=7 加上空闲 6-5=1) -> 返回 8
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为会议数量。
// ============================================================================

func maxEarnings(meetings [][]int) int64 {
	n := len(meetings)
	// 按结束时间升序排列会议以便二分查找可衔接前缀
	sort.Slice(meetings, func(i, j int) bool {
		return meetings[i][1] < meetings[j][1]
	})

	// preMax[k] 记录前 k 场会议中最大收益减结束时间的最大值
	preMax := make([]int64, n+1)
	for i := range preMax {
		preMax[i] = -1 << 60
	}

	var ans int64

	for i, meeting := range meetings {
		start, end, revenue := meeting[0], meeting[1], meeting[2]

		val := int64(revenue)
		if start >= meetings[0][1] {
			// 二分定位首个结束时间严格大于 start 的下标 j
			j := sort.Search(i, func(j int) bool {
				return meetings[j][1] > start
			})
			val += preMax[j] + int64(start)
		}

		ans = max(ans, val)
		// 用当前会议结果 val - end 更新前缀最大值
		preMax[i+1] = max(preMax[i], val-int64(end))
	}

	return ans
}
