// ============================================================================
// 1324. 竖直打印单词 - 方法一：模拟
// 【算法思路】
// 先按空格将字符串 s 拆分为单词数组 words，并求出最长单词的长度 n（即竖直打印后的行数）。
// 对每一行 j（0 <= j < n），依次取出每个单词的第 j 个字符（长度不足时补空格），再去除该行末尾多余的空格后加入结果列表。
// 【图示推演】
// 示例：s = 「TO BE OR NOT TO BE」 -> words = [TO, BE, OR, NOT, TO, BE], n = 3
// j = 0: 「TBONTB」
// j = 1: 「OEROOE」
// j = 2: 「   T  」 -> 去除尾随空格 -> 「   T」
// 【复杂度分析】
// 时间复杂度：O(w * n)，其中 w 为单词数，n 为最长单词长度。
// 空间复杂度：O(w * n)，用于存储拆分后的单词与构造结果。
// ============================================================================

func printVertically(s string) (ans []string) {
	words := strings.Split(s, " ")
	n := 0
	for _, w := range words {
		// 计算最长单词长度 n
		n = max(n, len(w))
	}
	for j := 0; j < n; j++ {
		t := []byte{}
		for _, w := range words {
			// 取各单词第 j 个字符，不足则补空格
			if j < len(w) {
				t = append(t, w[j])
			} else {
				t = append(t, ' ')
			}
		}
		// 去除当前行尾随空格
		for len(t) > 0 && t[len(t)-1] == ' ' {
			t = t[:len(t)-1]
		}
		ans = append(ans, string(t))
	}
	return
}