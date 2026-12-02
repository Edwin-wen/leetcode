// ============================================================================
// 1451. 重新排列句子中的单词 - 方法一：稳定排序
// 【算法思路】
// 将句子按空格拆分为单词列表，先把原句首单词首字母转为小写。
// 按单词长度升序进行稳定排序（保持等长单词的原相对顺序），再将新句首单词首字母大写并用空格拼接返回。
// 【图示推演】
// text = 「Leetcode is cool」
// 拆分并小写首词 -> [「leetcode」, 「is」, 「cool」]
// 按长度稳定排序 -> [「is」(2), 「cool」(4), 「leetcode」(8)]
// 首词首字母大写并拼接 -> 「Is cool leetcode」
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为句子长度。
// ============================================================================

func arrangeWords(text string) string {
	words := strings.Split(text, " ")
	words[0] = strings.ToLower(words[0])
	// 按长度升序稳定排序，保证相同长度单词相对顺序不变
	sort.SliceStable(words, func(i, j int) bool { return len(words[i]) < len(words[j]) })
	// 将重排后的第一个单词首字母大写
	words[0] = strings.Title(words[0])
	return strings.Join(words, " ")
}