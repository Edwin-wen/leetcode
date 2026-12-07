// ============================================================================
// 3851. 不违反限制的最大请求数 - 方法一：滑动窗口 + 双端队列
// 【算法思路】
// 不同用户的请求互不影响，先按用户分组并对每个用户的请求时间升序排序。
// 对同一用户用队列维护当前窗口 [t - window, t] 内已保留的请求：先弹出过期队首，若队列长度小于 k 则保留当前请求，否则贪心丢弃当前最晚请求（ans 减一）以给后续留出更多空间。
// 【图示推演】
// 以用户 1 的时间 [2, 2, 5, 6]，k = 2, window = 5 为例：
//   t=2: kept=[] -> len<2 保留 -> kept=[2]
//   t=2: kept=[2] -> len<2 保留 -> kept=[2,2]
//   t=5: 5-2<=5 无过期，len==2 满 -> 丢弃 5 (ans--)
//   t=6: 6-2<=5 无过期，len==2 满 -> 丢弃 6 (ans--) ==> 最终保留 2 个
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序占主导；空间复杂度：O(n)，其中 n 为请求总数。
// ============================================================================

func maxRequests(requests [][]int, k int, window int) int {
	// 按用户 ID 分组存储请求时间
	g := make(map[int][]int)
	for _, r := range requests {
		u, t := r[0], r[1]
		g[u] = append(g[u], t)
	}
	ans := len(requests)
	for _, ts := range g {
		// 对当前用户的请求时间排序
		sort.Ints(ts)
		kept := make([]int, 0)
		for _, t := range ts {
			// 弹出滑出 [t - window, t] 窗口的队首请求
			for len(kept) > 0 && t-kept[0] > window {
				kept = kept[1:]
			}
			// 窗口未满 k 个，保留该请求
			if len(kept) < k {
				kept = append(kept, t)
			} else {
				// 窗口已满，丢弃当前请求并扣减答案
				ans--
			}
		}
	}
	return ans
}
