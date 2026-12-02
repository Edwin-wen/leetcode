// ============================================================================
// 692. 前K个高频单词 - 方法一：哈希表 + 排序
//
// 【算法思路】
// 先遍历单词列表 words，使用哈希表 cnt 统计每个不重复单词的出现次数。
// 然后提取所有不同的单词，按照双关键字自定义排序规则排列：
// 1) 第一关键字为出现频率，频率高的排在前面（降序）；
// 2) 第二关键字为单词本身，频率相同时按字典序升序排列。
// 排序完成后截取前 k 个单词即可。
//
// 【图示推演】
// 示例：words = [「i」, 「love」, 「leetcode」, 「i」, 「love」, 「coding」], k = 2
// 频次统计：cnt = {「i」: 2, 「love」: 2, 「leetcode」: 1, 「coding」: 1}
// 排序规则 (-cnt[w], w)：
//   「i」(-2, 「i」) < 「love」(-2, 「love」) < 「coding」(-1, 「coding」) < 「leetcode」(-1, 「leetcode」)
// 截取前 k = 2 项 -> 返回 [「i」, 「love」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * l * log n)，其中 n 为单词数量，l 为单词平均长度（字符串比较耗时 O(l)）。
// - 空间复杂度：O(n * l)，哈希表与排序列表存储所有去重后的单词。
// ============================================================================

func topKFrequent(words []string, k int) (ans []string) {
	cnt := map[string]int{}
	// 统计每个单词的 pojawi 频次（出现次数）
	for _, w := range words {
		cnt[w]++
	}
	// 收集所有去重后的候选单词
	for w := range cnt {
		ans = append(ans, w)
	}
	// 自定义排序：频次高者优先，同频次字典序小者优先
	sort.Slice(ans, func(i, j int) bool { a, b := ans[i], ans[j]; return cnt[a] > cnt[b] || cnt[a] == cnt[b] && a < b })
	// 返回切片前 k 个元素
	return ans[:k]
}
