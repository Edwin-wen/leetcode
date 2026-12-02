// ============================================================================
// 1773. 统计匹配检索规则的物品数量 - 方法一：计数模拟
//
// 【算法思路】
// ruleKey 只有 「type」、「color」、「name」 三种可能，分别对应每个物品三元组的下标 0、1、2，且三者首字母互不相同。
// 先将 ruleKey 映射为目标下标 k，再一次遍历 items 统计满足 items[i][k] == ruleValue 的物品数量即可。
//
// 【图示推演】
// 以 items = [[「phone」,「blue」,「pixel」], [「computer」,「silver」,「lenovo」]]，ruleKey = 「color」, ruleValue = 「silver」 为例：
//   ruleKey = 「color」 -> 映射到下标 k = 1
//   物品 0: items[0][1] = 「blue」   != 「silver」 -> 跳过
//   物品 1: items[1][1] = 「silver」 == 「silver」 -> 计数 +1
//   返回总计 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为物品总数。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================

func countMatches(items [][]string, ruleKey string, ruleValue string) (ans int) {
	// 通过首字母映射表确定要检查的属性下标 i
	i := map[byte]int{'t': 0, 'c': 1, 'n': 2}[ruleKey[0]]
	for _, v := range items {
		// 若当前物品对应属性值匹配 ruleValue 则累加计数
		if v[i] == ruleValue {
			ans++
		}
	}
	return
}