// ============================================================================
// 3775. 反转元音数相同的单词 - 方法一：模拟
// 【算法思路】
// 按空格将字符串 s 拆分为单词序列，先统计第一个单词中元音字母（a, e, i, o, u）的个数作为基准 cnt。
// 随后依次遍历其余每个单词，若其元音字母数与 cnt 相等，则将该单词反转，否则保持原样。
// 最后用单个空格将处理后的所有单词重新拼接返回。
// 【图示推演】
// 以 s = 「cat and mice」 为例：
// 首词 「cat」 -> 元音数 cnt = 1（保持不变）
// 单词 「and」 -> 元音数 = 1 == cnt -> 反转为 「dna」
// 单词 「mice」 -> 元音数 = 2 != cnt -> 保持 「mice」
// 拼接结果: 「cat dna mice」
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符在统计元音、反转和拼接中均只处理常数次，其中 n 为字符串长度。
// 空间复杂度：O(n)，用于存储拆分后的单词及结果字符串。
// ============================================================================

func reverseWords(s string) string {
	words := strings.Fields(s)

	// 辅助函数：统计单词中的元音字母数量
	calc := func(w string) int {
		cnt := 0
		for _, c := range w {
			switch c {
			case 'a', 'e', 'i', 'o', 'u':
				cnt++
			}
		}
		return cnt
	}

	// 以第一个单词的元音数作为匹配基准
	cnt := calc(words[0])
	var ans []string
	ans = append(ans, words[0])

	for i := 1; i < len(words); i++ {
		w := words[i]
		// 元音数相同时通过双指针反转单词
		if calc(w) == cnt {
			b := []rune(w)
			for l, r := 0, len(b)-1; l < r; l, r = l+1, r-1 {
				b[l], b[r] = b[r], b[l]
			}
			w = string(b)
		}
		ans = append(ans, w)
	}

	return strings.Join(ans, " ")
}
