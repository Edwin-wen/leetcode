// ============================================================================
// 3302. 字典序最小的合法序列 - 方法一：贪心 + 双指针
// 【算法思路】
// 要使选出的下标序列字典序最小，应从左到右尽可能早地选出下标。关键在于当前字符失配时，能否消耗唯一的修改机会。
// 先从右向左双指针预处理后缀数组 suf[i]，表示 word1[i..] 最多能匹配到的 word2 后缀起始下标（即 word2[suf[i]..] 是 word1[i..] 的子序列）。再从左向右扫描 word1：若 word1[i] == word2[j] 则直接选中；否则若尚未修改且 suf[i+1] <= j+1，说明修改当前位后剩余后缀仍能完全匹配，立即消耗修改机会并选中 i。
// 【图示推演】
// word1 = 「bacdc」, word2 = 「abc」 (m=5, n=3)
// 从右往左求 suf: suf[5]=3, suf[4]=2('c'), suf[3]=2, suf[2]=2, suf[1]=2, suf[0]=2
// 从左往右贪心: i=0('b'!=a): suf[1]=2 > 1 不能改; i=1('a'==a): 选 1, j=1
//   i=2('c'!=b): 未改且 suf[3]=2 <= 2 -> 改并选 2, changed=true, j=2
//   i=4('c'==c): 选 4, j=3 == n -> 返回 [1, 2, 4]
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m = len(word1)，n = len(word2)，正反各遍历一次。
// 空间复杂度：O(m)（或 O(n)），用于存储后缀匹配信息。
// ============================================================================

func validSequence(word1 string, word2 string) []int {
	m, n := len(word1), len(word2)

	suf := make([]int, m+1)
	suf[m] = n

	j := n - 1
	// 从右向左预处理 suf[i]，表示 word1[i..] 能匹配的 word2 后缀起始位置
	for i := m - 1; i >= 0; i-- {
		if j >= 0 && word1[i] == word2[j] {
			j--
		}
		suf[i] = j + 1
	}

	ans := make([]int, 0, n)
	changed := false
	j = 0

	for i := 0; i < m; i++ {
		c := word1[i]
		// 字符匹配直接选取，或未修改且剩余后缀可补齐时消耗修改机会选取 i
		if c == word2[j] || (!changed && suf[i+1] <= j+1) {
			if c != word2[j] {
				changed = true
			}
			ans = append(ans, i)
			j++

			// 全部匹配完成后立即返回结果
			if j == n {
				return ans
			}
		}
	}

	return []int{}
}
