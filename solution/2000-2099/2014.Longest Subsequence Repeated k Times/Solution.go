// ============================================================================
// 2014. 重复 K 次的最长子序列 - 方法一：BFS + 贪心校验
//
// 【算法思路】
// 因为 n < 8k，重复 k 次的子序列长度至多为 7，且每个组成字符在 s 中至少出现 k 次；先筛选出频次 >= k 的字符按字典序升序存入 cs。
// 从空串出发进行 BFS：每次从队首取出合法前缀 cur，依次按升序尝试在末尾追加 cs 中的字符得到 nxt，并用双指针 check(nxt, k) 判断 nxt*k 是否为 s 的子序列。
// 由于 BFS 按长度从小到大、同长度按字典序从小到大扩展，最后一个通过校验的 nxt 必然是最长且字典序最大的答案。
//
// 【图示推演】
// 以 s = 「letsleetcode」, k = 2 为例，频次 >= 2 的字符 cs = ['e', 'l', 't']：
//   长度 1 合法：e, l, t
//   长度 2 合法：et, le, lt, te
//   长度 3 合法：ete, let（最后入队，字典序更大） ==> 返回 「let」
//
// 【复杂度分析】
// 时间复杂度：O(n * Σ 合法候选串数)，其中长度不超过 7 且候选字符数不超过 7，合法状态数极少。
// 空间复杂度：O(合法候选串数)。
// ============================================================================

func longestSubsequenceRepeatedK(s string, k int) string {
	// 双指针判断字符串 t 能否在 s 中作为子序列连续匹配 k 次
	check := func(t string, k int) bool {
		i := 0
		for _, c := range s {
			if byte(c) == t[i] {
				i++
				if i == len(t) {
					k--
					if k == 0 {
						return true
					}
					i = 0
				}
			}
		}
		return false
	}

	cnt := [26]int{}
	for i := 0; i < len(s); i++ {
		cnt[s[i]-'a']++
	}

	cs := []byte{}
	for c := byte('a'); c <= 'z'; c++ {
		// 筛选出在 s 中至少出现 k 次的候选字符
		if cnt[c-'a'] >= k {
			cs = append(cs, c)
		}
	}

	q := []string{""}
	ans := ""
	for len(q) > 0 {
		cur := q[0]
		q = q[1:]
		for _, c := range cs {
			// 按升序追加候选字符并入队，不断覆盖更新最长且字典序最大的 ans
			nxt := cur + string(c)
			if check(nxt, k) {
				ans = nxt
				q = append(q, nxt)
			}
		}
	}
	return ans
}
