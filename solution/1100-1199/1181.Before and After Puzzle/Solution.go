// ============================================================================
// 1181. 前后拼接 - 方法一：哈希表 + 排序
// 【算法思路】
// 预处理每个短语的首单词与尾单词存入数组 ps。枚举所有有序对 (i, j)（i != j），若第 i 个短语的尾单词等于第 j 个短语的首单词，则将两者去重衔接词后拼接。
// 用哈希集合对所有拼接得到的新短语去重，最后转换为列表并按字典序升序排序返回。
// 【图示推演】
// 以 phrases = [「writing code」, 「code rocks」] 为例：
//   ps = [(「writing」, 「code」), (「code」, 「rocks」)]
//   i=0, j=1: ps[0][1] == ps[1][0] == 「code」
//   拼接: 「writing code」 + 「 rocks」 = 「writing code rocks」。
// 【复杂度分析】
// 时间复杂度：O(n^2 * m * log(n))，枚举有序对拼接并排序；空间复杂度：O(n^2 * m)。
// ============================================================================

func beforeAndAfterPuzzles(phrases []string) []string {
	n := len(phrases)
	ps := make([][2]string, n)
	for i, p := range phrases {
		ws := strings.Split(p, " ")
		// 预处理每个短语的首尾单词
		ps[i] = [2]string{ws[0], ws[len(ws)-1]}
	}
	s := map[string]bool{}
	for i := 0; i < n; i++ {
		for j := 0; j < n; j++ {
			// 枚举有序对 (i, j)，首尾匹配时拼接并存入集合去重
			if i != j && ps[i][1] == ps[j][0] {
				s[phrases[i]+phrases[j][len(ps[j][0]):]] = true
			}
		}
	}
	ans := make([]string, 0, len(s))
	for k := range s {
		ans = append(ans, k)
	}
	// 对去重后的结果按字典序排序
	sort.Strings(ans)
	return ans
}