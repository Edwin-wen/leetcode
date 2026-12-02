// ============================================================================
// 2389. 和有限的最长子序列 - 方法二：排序 + 离线查询 + 双指针
// 【算法思路】
// 将 nums 升序排序，同时将查询下标数组 idx 按 queries[i] 升序排列，实现离线查询。
// 维护已选元素和 s 与个数 j，按查询上限从小到大遍历 idx，单调向右累加 nums[j] 直到 s + nums[j] > queries[i]，记录 ans[i] = j。
// 【图示推演】
// 以 nums = [4, 5, 2, 1], queries = [10, 3, 21] 为例：
//   nums 排序得 [1, 2, 4, 5]，idx 按 queries 排序得 [1(q=3), 0(q=10), 2(q=21)]
//   处理 q=3 : j 推进到 2 (s=3)  -> ans[1] = 2
//   处理 q=10: j 推进到 3 (s=7)  -> ans[0] = 3
//   处理 q=21: j 推进到 4 (s=12) -> ans[2] = 4
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，排序 nums 与查询下标，双指针扫描为 O(n + m)。
// 空间复杂度：O(m)，用于存储查询下标数组 idx。
// ============================================================================

func answerQueries(nums []int, queries []int) (ans []int) {
	sort.Ints(nums)
	m := len(queries)
	idx := make([]int, m)
	for i := range idx {
		idx[i] = i
	}
	// 按 queries 值对查询下标升序排序
	sort.Slice(idx, func(i, j int) bool { return queries[idx[i]] < queries[idx[j]] })
	ans = make([]int, m)
	s, j := 0, 0
	for _, i := range idx {
		// 双指针单调累加满足和上限的最小元素
		for j < len(nums) && s+nums[j] <= queries[i] {
			s += nums[j]
			j++
		}
		// 回填当前查询对应的最长子序列长度
		ans[i] = j
	}
	return
}