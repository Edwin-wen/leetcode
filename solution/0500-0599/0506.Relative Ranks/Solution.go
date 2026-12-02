// ============================================================================
// 506. 相对名次 - 方法一：下标排序
//
// 【算法思路】
// 为了既按分数从高到低排定名次，又能把奖牌或名次写回运动员原本所在的下标位置，构造下标数组 idx = [0..n-1] 并按 score 降序排序。
// 排序后第 i 位（0-based）对应排名 i + 1：前 3 名分别填入 「Gold Medal」、「Silver Medal」、「Bronze Medal」，其余填入字符串形式的 i + 1。
//
// 【图示推演】
// 以 score = [10, 3, 8, 9, 4] 为例：
// 原始下标：[0, 1, 2, 3, 4]
// 按 score 降序重排下标 idx = [0(10), 3(9), 2(8), 4(4), 1(3)]
// 依次回填 ans[idx[i]] -> [「Gold Medal」, 「5」, 「Bronze Medal」, 「Silver Medal」, 「4」]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
// ============================================================================

func findRelativeRanks(score []int) []string {
	n := len(score)
	idx := make([][]int, n)
	for i := 0; i < n; i++ {
		// 将得分与原始下标打包成二元组以便排序后回填
		idx[i] = []int{score[i], i}
	}
	// 按得分从高到低排序
	sort.Slice(idx, func(i1, i2 int) bool {
		return idx[i1][0] > idx[i2][0]
	})
	ans := make([]string, n)
	top3 := []string{"Gold Medal", "Silver Medal", "Bronze Medal"}
	for i := 0; i < n; i++ {
		// 按排名向原始下标写入奖牌名称或名次编号
		if i < 3 {
			ans[idx[i][1]] = top3[i]
		} else {
			ans[idx[i][1]] = strconv.Itoa(i + 1)
		}
	}
	return ans
}