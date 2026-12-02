// ============================================================================
// 819. 最常见的单词 - 方法一：正则匹配/双指针 + 哈希表
// 【算法思路】
// 先将禁用词数组 banned 存入哈希集合，以便在 O(1) 时间内过滤禁用词。
// 提取段落 paragraph 中所有连续英文字母组成的单词并统一转为小写（使用双指针扫描、正则表达式 [a-z]+ 或按非字母字符切分）。
// 用哈希表统计所有非禁用词的出现频次，同时记录或最后选出出现次数最多的单词返回。
// 【图示推演】
// 输入：paragraph = 「Bob hit a ball, the hit BALL flew far after it was hit.」, banned = [「hit」]
//   转小写并切分单词 -> [bob, hit, a, ball, the, hit, ball, flew, far, after, it, was, hit]
//   跳过禁用词「hit」后统计频次: ball: 2, 其余均: 1
//   返回频次最高的单词「ball」
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为段落长度，m 为禁用词总长度。
// 空间复杂度：O(n + m)，用于存储禁用词集合及单词频次哈希表。
//
// 【语言实现说明】
// Go 版本采用双指针扫描字母并用 unicode.ToLower 逐字节小写化。
// ============================================================================

func mostCommonWord(paragraph string, banned []string) string {
	// 构建禁用词查找表 s
	s := make(map[string]bool)
	for _, w := range banned {
		s[w] = true
	}
	counter := make(map[string]int)
	var ans string
	for i, mx, n := 0, 0, len(paragraph); i < n; {
		if !unicode.IsLetter(rune(paragraph[i])) {
			i++
			continue
		}
		j := i
		var word []byte
		// 双指针提取连续英文字母并统一转换为小写
		for j < n && unicode.IsLetter(rune(paragraph[j])) {
			word = append(word, byte(unicode.ToLower(rune(paragraph[j]))))
			j++
		}
		i = j + 1
		t := string(word)
		if s[t] {
			continue
		}
		counter[t]++
		// 跳过禁用词并在计数同时维护最高频单词 ans
		if counter[t] > mx {
			ans = t
			mx = counter[t]
		}
	}
	return ans
}