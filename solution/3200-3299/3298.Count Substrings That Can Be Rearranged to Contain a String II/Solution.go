// ============================================================================
// 3298. 统计重新排列后包含另一个字符串的子字符串数目 II - 方法一：滑动窗口
// 【算法思路】
// 本题与 3297 题意相同，但 word1 长度可达 10^6 且内存限制更紧，必须使用线性时间与 O(|Σ|) 空间的滑动窗口解法。
// 维护窗口内各字符频次 win 与未达标字符种数 need：右端扩张更新 need，当 need == 0 时尽量右移左边界 l 直至窗口不再覆盖 word2，此时 [0, l-1] 任一起点到当前右端均合法，累加 ans += l。
// 【图示推演】
// word1 = 「abcabc」, word2 = 「abc」 (need=3)
// r=2 ('c'): 覆盖 -> l 缩至 1 -> ans += 1 (「abc」)
// r=3 ('a'): 覆盖 -> l 缩至 2 -> ans += 2 (「abca」,「bca」)
// r=4 ('b'): 覆盖 -> l 缩至 3 -> ans += 3; r=5 ('c'): l 缩至 4 -> ans += 4; 总计 10
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n = len(word1)，m = len(word2)。
// 空间复杂度：O(|Σ|)，|Σ| = 26。
// ============================================================================

func validSubstringCount(word1 string, word2 string) (ans int64) {
	if len(word1) < len(word2) {
		return 0
	}
	cnt := [26]int{}
	need := 0
	for _, c := range word2 {
		cnt[c-'a']++
		// 统计 word2 字符频次与不同字符种数 need
		if cnt[c-'a'] == 1 {
			need++
		}
	}
	win := [26]int{}
	l := 0
	for _, c := range word1 {
		i := int(c - 'a')
		win[i]++
		// 右端字符数量刚达标时递减 need
		if win[i] == cnt[i] {
			need--
		}
		// 窗口满足覆盖条件时右移左边界 l 直至失效
		for need == 0 {
			i = int(word1[l] - 'a')
			if win[i] == cnt[i] {
				need++
			}
			win[i]--
			l++
		}
		// 以 [0, l-1] 为起点的 l 个子串均合法
		ans += int64(l)
	}
	return
}
