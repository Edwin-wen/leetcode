// ============================================================================
// 4071. 拨号的最少旋转次数 II - 方法一：枚举翻转分界点
// 【算法思路】
// 先计算原串所有相邻字符间的最短环形距离之和 total。翻转后缀 s[k..n-1] 不会改变后缀内部任何相邻边的总代价，仅改变起始边或分界边。
// 当 k = 0（整串翻转）时，总代价为 total + dist(0, s[n-1])；当 k > 0 时，原边 (s[k-1], s[k]) 被替换为 (s[k-1], s[n-1])，且仍从 0 拨到 s[0]，总代价为 total - dist(s[k-1], s[k]) + dist(0, s[0]) + dist(s[k-1], s[n-1])（其中 k = n - 1 等价于不翻转）。枚举所有 k 取最小值即可。
// 【图示推演】
// 示例: s = 「1502」, total = dist(1,5)+dist(5,0)+dist(0,2) = 4 + 5 + 2 = 11
// k=0 (翻转为「2051」): dist(0,2) + 11 = 13
// k=1 (翻转为「1205」): 断边(1,5)=4, 接边(1,2)=1, 起边(0,1)=1 -> 11 - 4 + 1 + 1 = 9
// k=2 (翻转为「1520」): 11 - 5 + 1 + 3 = 10 | k=3 (不翻转): 11 - 2 + 1 + 2 = 12
// 取全部候选最小值 -> 返回 9
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为字符串 s 的长度。
// ============================================================================

func minRotations(n int, s string) int {
	total := 0
	// 累加原串全部相邻字符之间的最短环形距离 total
	for i := 1; i < n; i++ {
		diff := int(s[i]) - int(s[i-1])
		if diff < 0 {
			diff = -diff
		}
		total += min(diff, 10-diff)
	}

	first := int(s[0] - '0')
	last := int(s[n-1] - '0')
	toFirst := min(first, 10-first)
	// 初始答案设为整串翻转（从 0 先拨到末字符）的总代价
	ans := total + min(last, 10-last)

	for i := 1; i < n; i++ {
		pre := int(s[i-1])
		cur := int(s[i])
		diff := cur - pre
		if diff < 0 {
			diff = -diff
		}
		edge := min(diff, 10-diff)

		diff = pre - int(s[n-1])
		if diff < 0 {
			diff = -diff
		}
		toLast := min(diff, 10-diff)

		// 枚举分界点 i，用替换分界边后的新代价更新最小值
		ans = min(ans, total-edge+toFirst+toLast)
	}

	return ans
}
