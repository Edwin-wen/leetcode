// ============================================================================
// 2746. 字符串连接删减字母 - 方法一：记忆化搜索
// 【算法思路】
// 1. 每次拼接只需关心已构造字符串的首字符 a 与尾字符 b，与中间字符无关。
// 2. 定义 dfs(i, a, b) 表示从 words[i] 开始向后拼接，当前串首尾为 (a, b) 时还需增加的最小长度。
// 3. 对 words[i] 有两种接法：接在右端（若首字符等于 b 则减 1，新尾为末字符）或接在左端（若末字符等于 a 则减 1，新首为首字符），取较小值并记忆化。
// 【图示推演】
// 例: words = [「aa」, 「ab」, 「bc」]
// 初始 str0 = 「aa」(len=2, a='a', b='a')
// i=1 (「ab」): 接右 -> 「aab」(-1, 新首尾 a,b) | 接左 -> 「aba」(-1, 新首尾 a,a)
// i=2 (「bc」): 从(a,b)接右 -> 「aabc」(-1, 增1) => 总长 = 2 + 1 + 1 = 4
// 【复杂度分析】
// 时间复杂度：O(n * 26^2)；空间复杂度：O(n * 26^2)，其中 n 为单词个数。
// ============================================================================

func minimizeConcatenatedLength(words []string) int {
	n := len(words)
	f := make([][26][26]int, n)
	var dfs func(i, a, b int) int
	dfs = func(i, a, b int) int {
		if i >= n {
			return 0
		}
		// 记忆化命中，直接返回已计算的最小增量
		if f[i][a][b] > 0 {
			return f[i][a][b]
		}
		s := words[i]
		m := len(s)
		// 将 words[i] 接到右侧后的剩余最小长度
		x := dfs(i+1, a, int(s[m-1]-'a'))
		// 将 words[i] 接到左侧后的剩余最小长度
		y := dfs(i+1, int(s[0]-'a'), b)
		if int(s[0]-'a') == b {
			x--
		}
		if int(s[m-1]-'a') == a {
			y--
		}
		// 取两种接法的较小值并缓存结果
		f[i][a][b] = m + min(x, y)
		return f[i][a][b]
	}
	return len(words[0]) + dfs(1, int(words[0][0]-'a'), int(words[0][len(words[0])-1]-'a'))
}
