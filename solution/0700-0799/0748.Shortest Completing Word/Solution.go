// ============================================================================
// 748. 最短补全词 - 方法一：字母频次统计
//
// 【算法思路】
// 先用长度为 26 的数组（或哈希计数）cnt 统计 licensePlate 中所有英文字母（统一转为小写，忽略数字与空格）的出现次数。
// 再顺序遍历 words 中的每个单词 w：若当前已找到候选答案 ans 且 w.length >= ans.length，由于题目要求最短且靠前，直接跳过该单词无需统计。
// 否则统计 w 的各字母频次 t，检查是否对全部 26 个字母都满足 t[i] >= cnt[i]；若完全覆盖则更新 ans = w。
//
// 【图示推演】
// licensePlate = 「1s3 PSt」 -> cnt: {'s': 2, 'p': 1, 't': 1}
// words = [「step」, 「steps」, 「stripe」, 「stepple」]
// 「step」: {'s':1, 't':1, 'e':1, 'p':1} -> 缺 1 个 's', 不满足
// 「steps」: {'s':2, 't':1, 'e':1, 'p':1} -> 全覆盖, ans = 「steps」(长度 5)
// 「stripe」(6 >= 5) 跳过, 「stepple」(7 >= 5) 跳过 -> 返回 「steps」
//
// 【复杂度分析】
// 时间复杂度 O(L_p + sum(L_w) + n * |Sigma|)，空间复杂度 O(|Sigma|)，其中 |Sigma| = 26。
// ============================================================================

func shortestCompletingWord(licensePlate string, words []string) (ans string) {
	cnt := [26]int{}
	// 忽略数字和空格，统计 licensePlate 中各小写字母的出现次数
	for _, c := range licensePlate {
		if unicode.IsLetter(c) {
			cnt[unicode.ToLower(c)-'a']++
		}
	}
	for _, w := range words {
		// 已有答案且当前单词并不更短时跳过（保持最短且最靠前）
		if len(ans) > 0 && len(ans) <= len(w) {
			continue
		}
		t := [26]int{}
		for _, c := range w {
			t[c-'a']++
		}
		ok := true
		// 检查当前单词字母计数 t 是否不小于目标计数 cnt
		for i, v := range cnt {
			if t[i] < v {
				ok = false
				break
			}
		}
		if ok {
			ans = w
		}
	}
	return
}