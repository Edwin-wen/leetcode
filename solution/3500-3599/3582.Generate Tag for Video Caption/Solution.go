// ============================================================================
// 3582. 为视频标题生成标签 - 方法一：模拟
//
// 【算法思路】
// 按空白字符将标题 caption 拆分为单词列表，初始化结果以 '#' 开头。
// 首个单词全部转为小写，其余每个单词转为首字母大写、后续字母小写的驼峰形式并依次拼接。
// 若拼接过程中或拼接后长度超过 100，则截断保留前 100 个字符返回。
//
// 【图示推演】
// 以 caption = 「can I Go There」 为例：
// 分词结果：[「can」, 「I」, 「Go」, 「There」]
// 首词全小写：#can
// 后续词首字母大写：#can + I + Go + There -> #canIGoThere
// 长度 <= 100，直接返回 #canIGoThere
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为标题字符串长度。
// ============================================================================

func generateTag(caption string) string {
	words := strings.Fields(caption)
	var builder strings.Builder
	builder.WriteString("#")

	for i, word := range words {
		// 先将当前单词全部转为小写
		word = strings.ToLower(word)
		if i == 0 {
			builder.WriteString(word)
		} else {
			runes := []rune(word)
			if len(runes) > 0 {
				// 非首个单词将首字母转为大写，形成驼峰命名
				runes[0] = unicode.ToUpper(runes[0])
			}
			builder.WriteString(string(runes))
		}
		if builder.Len() >= 100 {
			break
		}
	}

	ans := builder.String()
	if len(ans) > 100 {
		// 若最终标签超过 100 个字符则截断
		ans = ans[:100]
	}
	return ans
}
