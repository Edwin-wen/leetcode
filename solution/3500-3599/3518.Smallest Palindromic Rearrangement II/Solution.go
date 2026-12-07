// ============================================================================
// 3518. 最小回文排列 II - 方法一：组合计数 + 逐位试填
// 【题目描述】
// 给你一个 回文 字符串 s 和一个整数 k。
//
// 返回 s 的按字典序排列的 第 k 小 回文排列。如果不存在 k 个不同的回文排列，则返回空字符串。
//
// 注意： 产生相同回文字符串的不同重排视为相同，仅计为一次。
//
// 如果一个字符串从前往后和从后往前读都相同，那么这个字符串是一个 回文 字符串。
//
// 排列 是字符串中所有字符的重排。
//
// 如果字符串 a 按字典序小于字符串 b，则表示在第一个不同的位置，a 中的字符比 b 中的对应字符在字母表中更靠前。
//
// 如果在前 min(a.length, b.length) 个字符中没有区别，则较短的字符串按字典序更小。
//
// 示例 1：
//
// 输入： s = "abba", k = 2
//
// 输出： "baab"
//
// 解释：
//
// - "abba" 的两个不同的回文排列是 "abba" 和 "baab"。
//
// - 按字典序，"abba" 位于 "baab" 之前。由于 k = 2，输出为 "baab"。
//
// 示例 2：
//
// 输入： s = "aa", k = 2
//
// 输出： ""
//
// 解释：
//
// - 仅有一个回文排列："aa"。
//
// - 由于 k = 2 超过了可能的排列数，输出为空字符串。
//
// 示例 3：
//
// 输入： s = "bacab", k = 1
//
// 输出： "abcba"
//
// 解释：
//
// - "bacab" 的两个不同的回文排列是 "abcba" 和 "bacab"。
//
// - 按字典序，"abcba" 位于 "bacab" 之前。由于 k = 1，输出为 "abcba"。
//
// 提示：
//
// - 1 <= s.length <= 10^4
//
// - s 由小写英文字母组成。
//
// - 保证 s 是回文字符串。
//
// - 1 <= k <= 10^6
//
// 【算法思路】
// 回文串由前半部分多重集唯一决定，因此求第 k 小不同回文排列等价于求前半部分字符多重集的第 k 小不同排列。
// 统计各字符频次并取半得到 half，若奇数频次字符超过 1 个或总排列数小于 k 则无解返回空串。
// 从左到右逐位试填 'a'..'z'：假设当前位选字母 i，计算剩余字符的多重集排列数 suffix（超过 k 上限 10^6+1 时截断防溢出）；若 suffix >= rank 则确定选 i，否则令 rank -= suffix 并尝试下一个字母。最后补上中心字符并镜像右半部分。
// 【图示推演】
// 以 s = 「abba」, k = 2 为例：half = {'a':1, 'b':1}，halfLen = 2，rank = 2：
// 1. 第 0 位试填 'a'：剩余 {'b':1}，suffix = 1 < rank(2) -> 跳过 'a'，rank = 2 - 1 = 1
// 2. 第 0 位试填 'b'：剩余 {'a':1}，suffix = 1 >= rank(1) -> 确定第 0 位为 'b'
// 3. 第 1 位试填 'a'：剩余空集，suffix = 1 >= rank(1) -> 确定第 1 位为 'a'
// 4. 镜像右半部分：「ba」 -> 「baab」
// 【复杂度分析】
// 时间复杂度：O(n * |Σ|^2)，其中 n 为字符串长度，|Σ| = 26，由于组合数在达到 k 上限时立即截断，单次计数极快。
// 空间复杂度：O(n + |Σ|)，用于存储结果串与频次数组。
// ============================================================================

func smallestPalindrome(s string, k int) string {
	const limit = 1_000_001
	freq := [26]int{}
	for i := 0; i < len(s); i++ {
		freq[s[i]-'a']++
	}
	odd, mid := 0, 26
	for i, v := range freq {
		if v&1 == 1 {
			odd++
			mid = i
		}
	}
	if odd > 1 {
		return ""
	}
	half := [26]int{}
	halfLen := 0
	for i, v := range freq {
		half[i] = v / 2
		halfLen += half[i]
	}
	// 计算给定字符计数数组的多重集排列数，超过 limit 立即截断防溢出
	countPermutations := func(counts [26]int) int {
		remaining := 0
		for _, c := range counts {
			remaining += c
		}
		perms := 1
		for _, count := range counts {
			if count == 0 {
				continue
			}
			selected := count
			if remaining-count < selected {
				selected = remaining - count
			}
			combos := 1
			for step := 1; step <= selected; step++ {
				combos = combos * (remaining - step + 1) / step
				if combos >= limit {
					combos = limit
					break
				}
			}
			perms *= combos
			if perms >= limit {
				return limit
			}
			remaining -= count
		}
		return perms
	}
	// 总排列数小于 k 时无解
	if k > countPermutations(half) {
		return ""
	}
	n := len(s)
	pal := make([]byte, n)
	rank, pos := k, 0
	for t := 0; t < halfLen; t++ {
		for i := 0; i < 26; i++ {
			if half[i] == 0 {
				continue
			}
			half[i]--
			// 试填字母 i 并统计剩余后缀排列数
			suffix := countPermutations(half)
			// 后缀排列数不少于剩余名次 rank，锁定当前位为字母 i
			if suffix >= rank {
				pal[pos] = byte('a' + i)
				pos++
				break
			}
			// 跳过当前分支并扣减 rank，恢复 half[i]
			rank -= suffix
			half[i]++
		}
	}
	if mid < 26 {
		pal[halfLen] = byte('a' + mid)
	}
	for i := 0; i < halfLen; i++ {
		pal[n-1-i] = pal[i]
	}
	return string(pal)
}
