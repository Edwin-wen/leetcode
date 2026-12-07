// ============================================================================
// 3306. 元音辅音字符串计数 II - 方法一：问题转换 + 滑动窗口
// 【算法思路】
// 本题与 3305 题意相同，但 word 长度可达 2*10^5，答案可能超过 32 位整数范围，需使用 64 位整数存储计数。
// 同样将「恰好 k 个辅音」转化为 f(k) - f(k + 1)，其中 f(k) 用滑动窗口统计 5 种元音齐全且至少含 k 个辅音的子串数，线性时间完成。
// 【图示推演】
// f(k): 含 5 元音且辅音 >= k 的子串数
// 对每个右端点 r，收缩左边界 l 至恰好不满足条件，则 [0, l-1] 均合法，ans += l
// 最终答案 = f(k) - f(k + 1) (使用 64 位整数防溢出)
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n = len(word)。
// 空间复杂度：O(1)，哈希表大小不超过 5。
// ============================================================================

func countOfSubstrings(word string, k int) int64 {
	// f(k) 用 int64 统计 5 元音齐全且辅音 >= k 的子串数
	f := func(k int) int64 {
		var ans int64 = 0
		l, x := 0, 0
		cnt := make(map[rune]int)
		vowel := func(c rune) bool {
			return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
		}
		for _, c := range word {
			if vowel(c) {
				cnt[c]++
			} else {
				x++
			}
			// 满足条件时持续收缩左边界 l
			for x >= k && len(cnt) == 5 {
				d := rune(word[l])
				l++
				if vowel(d) {
					cnt[d]--
					if cnt[d] == 0 {
						delete(cnt, d)
					}
				} else {
					x--
				}
			}
			// 累加合法子串数 l
			ans += int64(l)
		}
		return ans
	}

	// 返回 f(k) - f(k + 1)
	return f(k) - f(k+1)
}
