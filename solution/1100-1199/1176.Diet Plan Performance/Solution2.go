// ============================================================================
// 1176. 健身计划评估 - 方法二：滑动窗口
// 【算法思路】
// 维护长度为 k 的定长滑动窗口及其元素和 s，无需额外前缀和数组。
// 先计算首个窗口 [0, k-1] 的总卡路里并计分，随后每次右移一步加上 calories[i] 并减去 calories[i - k]，再根据 lower 与 upper 更新总分。
// 【图示推演】
// 以 calories = [6, 5, 0, 0], k = 2, lower = 1, upper = 5 为例：
//   [6, 5] 0  0 -> s = 11 > 5 -> ans = +1
//    6 [5, 0] 0 -> s = 5       -> ans = +1
//    6  5 [0, 0] -> s = 0 < 1 -> ans = 0 -> 返回 0。
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组；空间复杂度：O(1)。
// ============================================================================

func dietPlanPerformance(calories []int, k int, lower int, upper int) (ans int) {
	n := len(calories)
	s := 0
	for _, x := range calories[:k] {
		// 累加首个长度为 k 的窗口卡路里和
		s += x
	}
	if s < lower {
		ans--
	} else if s > upper {
		ans++
	}
	for i := k; i < n; i++ {
		// 右移滑动窗口更新当前和 s
		s += calories[i] - calories[i-k]
		// 根据 s 与 lower、upper 的比较更新总分
		if s < lower {
			ans--
		} else if s > upper {
			ans++
		}
	}
	return
}