// ============================================================================
// 3008. 找出数组中的美丽下标 II - 方法一：KMP 字符串匹配 + 双指针/二分查找
// 【算法思路】
// 本题数据规模扩大至 |s|, |a|, |b| <= 5 * 10^5，朴素匹配会超时，需使用线性时间的 KMP 算法分别求出 a 和 b 的所有起始匹配下标。
// 由于 KMP 输出的下标天然升序，对每个 a 的匹配位置 i，利用双指针或二分查找在 b 的下标列表中快速判断是否存在满足 |j - i| <= k 的位置 j。
// 【图示推演】
// 以 s = 「isawsquirrelnearmysquirrelhouseohmy」, a = 「my」, b = 「squirrel」, k = 15 为例：
//   1. KMP 线性扫描得 a 出现位置：[16, 33]
//   2. KMP 线性扫描得 b 出现位置：[4, 18]
//   3. 双指针/二分校验：16 邻近 4 (距离 12 <= 15)，33 邻近 18 (距离 15 <= 15)
// 最终返回 [16, 33]。
// 【复杂度分析】
// 时间复杂度 O(n + m1 + m2)（双指针）或 O(n log n + m1 + m2)（二分），空间复杂度 O(n + m1 + m2)。
// ============================================================================

func beautifulIndices(s string, a string, b string, k int) []int {

	s_len := len(s)
	a_len := len(a)
	b_len := len(b)

	final := make([]int, 0)
	lps_a := make([]int, a_len)
	lps_b := make([]int, b_len)
	a_index := make([]int, 0)
	b_index := make([]int, 0)

	var pat func(lps []int, s_l int, pattern string)

	pat = func(lps []int, s_l int, pattern string) {

		l := 0
		lps[0] = 0
		i := 1

		for i < s_l {
			if pattern[i] == pattern[l] {
				l++
				lps[i] = l
				i++
			} else {
				if l != 0 {
					l = lps[l-1]
				} else {
					lps[i] = l
					i++
				}
			}
		}
	}

	// 分别预处理模式串 a 和 b 的 LPS 最长前后缀数组
	pat(lps_a, a_len, a)
	pat(lps_b, b_len, b)

	var kmp func(pat string, pat_l int, lps []int, index *[]int)

	kmp = func(pat string, pat_l int, lps []int, index *[]int) {
		i := 0
		j := 0
		for s_len-i >= pat_l-j {
			if s[i] == pat[j] {
				i++
				j++
			}
			if j == pat_l {
				*index = append(*index, i-pat_l)
				j = lps[j-1]
			} else if s[i] != pat[j] {
				if j != 0 {
					j = lps[j-1]
				} else {
					i++
				}
			}
		}
	}

	// 执行 KMP 匹配收集 a 和 b 的有序出现下标列表
	kmp(a, a_len, lps_a, &a_index)
	kmp(b, b_len, lps_b, &b_index)

	i := 0
	j := 0

	// 双指针同步推进，判断是否存在距离不超过 k 的 b 下标
	for i < len(a_index) && j < len(b_index) {
		if a_index[i]+k >= b_index[j] && a_index[i]-k <= b_index[j] {
			final = append(final, a_index[i])
			i++
		} else if a_index[i]-k > b_index[j] {
			j++
		} else {
			i++
		}
	}

	return final
}
