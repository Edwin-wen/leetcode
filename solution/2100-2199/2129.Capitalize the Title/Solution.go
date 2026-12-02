// ============================================================================
// 2129. 将标题首字母大写 - 方法一：模拟
// 【算法思路】
// 按单个空格将字符串 title 切分为若干单词，每个单词的处理规则相互独立。
// 若单词长度小于 3（即 1 或 2），则全部转为小写；否则将首字母转为大写、其余字母转为小写；最后用单个空格拼接所有单词返回。
// 【图示推演】
// 以 title = 「First leTTeR of EACH Word」 为例：
//   切分单词: [「First」, 「leTTeR」, 「of」, 「EACH」, 「Word」]
//   逐词转换: 「First」(长5)->「First」, 「leTTeR」(长6)->「Letter」, 「of」(长2)->「of」
//   拼接结果: 「First Letter of Each Word」
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为字符串 title 的长度。
// ============================================================================

func capitalizeTitle(title string) string {
	// 先统一转为小写并按空格切分单词
	title = strings.ToLower(title)
	words := strings.Split(title, " ")
	for i, s := range words {
		if len(s) > 2 {
			// 长度大于 2 的单词将首字母大写
			words[i] = strings.Title(s)
		}
	}
	return strings.Join(words, " ")
}