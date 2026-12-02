// ============================================================================
// 214. 最短回文串 - 方法一：双端滚动字符串哈希
//
// 【算法思路】
// 只能在字符串 s 前端添加字符使其变为回文串，为了使总长度最短，等价于找出 s 本身的最长回文前缀 s[0..idx-1]，再把剩余后缀 s[idx..n-1] 反转拼到 s 最前面。
// 正序扫描 s[0..i]，同步维护两个 base 进制滚动哈希：prefix 按从左到右把 s[i] 追加在低位，suffix 按从右到左把 s[i] 乘以 base^i 加在高位。
// 当 prefix == suffix 时说明 s[0..i] 正读反读哈希一致（极大概率为回文前缀），更新最长回文前缀长度 idx = i + 1。
//
// 【图示推演】
// 例：s = 「aacecaaa」
//   正反同步扫描前缀：
//     i=0 (「a」):       正序「a」 == 反序「a」 -> idx = 1
//     i=1 (「aa」):      正序「aa」 == 反序「aa」 -> idx = 2
//     i=2..5:          正反哈希不等，保持 idx = 2
//     i=6 (「aacecaa」): 正序 == 反序 -> idx = 7 (最长回文前缀长度 7)
//   剩余后缀 s[7..] = 「a」，反转后拼到前面得 「a」 + 「aacecaaa」 = 「aaacecaaa」
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性遍历计算滚动哈希并构造答案。
// 空间复杂度：O(1) 辅助空间（不含返回字符串）。
// ============================================================================

func shortestPalindrome(s string) string {
	n := len(s)
	base, mod := 131, int(1e9)+7
	prefix, suffix, mul := 0, 0, 1
	idx := 0
	for i, c := range s {
		t := int(c-'a') + 1
		// 计算 s[0..i] 从左到右的 base 进制哈希值
		prefix = (prefix*base + t) % mod
		// 计算 s[0..i] 从右到左（反序）的 base 进制哈希值
		suffix = (suffix + t*mul) % mod
		mul = (mul * base) % mod
		// 哈希匹配则记录当前最长回文前缀结束位置
		if prefix == suffix {
			idx = i + 1
		}
	}
	if idx == n {
		return s
	}
	// 将剩余后缀 s[idx:] 原地反转后前置拼接
	x := []byte(s[idx:])
	for i, j := 0, len(x)-1; i < j; i, j = i+1, j-1 {
		x[i], x[j] = x[j], x[i]
	}
	return string(x) + s
}