// ============================================================================
// 2085. 统计出现过一次的公共字符串 - 方法一：哈希表计数
//
// 【算法思路】
// 1. 使用两个哈希表 cnt1 和 cnt2 分别统计 words1 与 words2 中每个字符串的出现次数。
// 2. 遍历 cnt1 中的每个键值对 (w, v)，若 v == 1 且 cnt2 中 w 的频次也为 1，则将答案加 1。
//
// 【图示推演】
// words1 = [「leetcode」, 「is」, 「amazing」, 「as」, 「is」]
// words2 = [「amazing」, 「leetcode」, 「is」]
// cnt1 = {「leetcode」:1, 「is」:2, 「amazing」:1, 「as」:1}
// cnt2 = {「amazing」:1, 「leetcode」:1, 「is」:1}
// 遍历 cnt1: 「leetcode」(1,1)✓, 「is」(2,1)✗, 「amazing」(1,1)✓, 「as」(1,0)✗ -> ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n、m 分别为两数组的总字符长度（按字符串平均长度视作常数时为数组元素个数之和）。
// 空间复杂度：O(n + m)，用于存储两个哈希表。
// ============================================================================

func countWords(words1 []string, words2 []string) (ans int) {
	cnt1 := map[string]int{}
	cnt2 := map[string]int{}
	for _, w := range words1 {
		// 统计 words1 中各字符串频次
		cnt1[w]++
	}
	for _, w := range words2 {
		// 统计 words2 中各字符串频次
		cnt2[w]++
	}
	for w, v := range cnt1 {
		// 检查该字符串是否在两个数组中均恰好出现一次
		if v == 1 && cnt2[w] == 1 {
			ans++
		}
	}
	return
}