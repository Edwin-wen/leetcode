// ============================================================================
// 3517. 最小回文排列 I - 方法一：计数
// 【算法思路】
// 回文字符串左右对称，因此只需确定前半部分的字符排列即可唯一确定整个回文串，且前半部分字典序最小等价于整体字典序最小。
// 统计 26 个小写字母的出现频次 cnt，按字母表从 'a' 到 'z' 遍历：将每个字符的 floor(cnt / 2) 个依次追加到前半部分 t，若某字符剩余 1 次则记为唯一中心字符 ch。
// 最后按 t + ch + reverse(t) 拼接即可得到字典序最小的回文排列。
// 【图示推演】
// 以 s = 「babab」 为例：
// 1. 频次统计：cnt['a'] = 2, cnt['b'] = 3
// 2. 构造前半部分：'a' 取 2/2=1 个 -> t = 「a」；'b' 取 3/2=1 个 -> t = 「ab」，剩余 1 个 'b' 作中心 ch = 「b」
// 3. 镜像拼接：t + ch + reverse(t) = 「ab」 + 「b」 + 「ba」 = 「abbba」
// 【复杂度分析】
// 时间复杂度：O(n + |Σ|)，其中 n 为字符串长度，|Σ| = 26 为字符集大小。
// 空间复杂度：O(|Σ|)，计数数组占用常数空间（不计返回值空间）。
// ============================================================================

func smallestPalindrome(s string) string {
	// 统计各小写字母出现次数
	cnt := make([]int, 26)
	for i := 0; i < len(s); i++ {
		cnt[s[i]-'a']++
	}

	t := make([]byte, 0, len(s)/2)
	var ch byte
	for c := byte('a'); c <= 'z'; c++ {
		// 按字母顺序将每个字符的一半放入前半部分 t
		v := cnt[c-'a'] / 2
		for i := 0; i < v; i++ {
			t = append(t, c)
		}
		cnt[c-'a'] -= v * 2
		if cnt[c-'a'] == 1 {
			// 若剩余 1 次则记为中心字符 ch
			ch = c
		}
	}

	totalLen := len(t) * 2
	if ch != 0 {
		totalLen++
	}
	var sb strings.Builder
	sb.Grow(totalLen)

	sb.Write(t)
	if ch != 0 {
		sb.WriteByte(ch)
	}
	// 逆序写入 t 完成右半部分镜像拼接
	for i := len(t) - 1; i >= 0; i-- {
		sb.WriteByte(t[i])
	}
	return sb.String()
}
