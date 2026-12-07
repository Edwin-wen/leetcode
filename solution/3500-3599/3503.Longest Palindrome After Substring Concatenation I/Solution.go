// ============================================================================
// 3503. 子字符串连接后的最长回文串 I - 方法一：枚举回文中点 + 动态规划
// 【算法思路】
// 将字符串 t 反转后，原问题中 「s 的某子串与 t 的某子串首尾对称匹配」 等价于 「s 与反转后的 t 存在相同的公共子串」。
// 先通过中心扩展法分别预处理 g1[i]（s 中以下标 i 开头的最长回文子串长度）和 g2[j]（反转 t 中以下标 j 开头的最长回文子串长度），并以两数组最大值初始化 ans（覆盖仅选单个字符串的情况）。
// 再用 DP 计算 f[i][j]（s 以 i-1 结尾、反转 t 以 j-1 结尾的最长公共后缀长度）：当 s[i-1] == t[j-1] 时 f[i][j] = f[i-1][j-1] + 1，此时两端对称部分总长为 2 * f[i][j]，中间还可在 s[i..] 或 t[j..] 紧接一个回文核（长度 g1[i] 或 g2[j]），据此更新 ans。
// 【图示推演】
// 以 s = 「abcde」, t = 「ecdba」 为例：
//   1. 反转 t 得 t_rev = 「abdce」
//   2. 预处理 g1 = [1,1,1,1,1], g2 = [1,1,1,1,1]
//   3. DP 求公共子串：s[0..1]=「ab」 与 t_rev[0..1]=「ab」 匹配 -> f[2][2] = 2
//      在 s[2] 接回文核 g1[2]=1（「c」） -> 拼出 「ab」 + 「c」 + 「ba」 = 「abcba」，总长 2*2 + 1 = 5。
// 【复杂度分析】
// 时间复杂度：O(m^2 + n^2 + m * n)，中心扩展预处理耗时 O(m^2 + n^2)，二维 DP 耗时 O(m * n)。
// 空间复杂度：O(m * n)，用于存储二维 DP 数组 f 及预处理数组 g1、g2。
// ============================================================================

func longestPalindrome(s, t string) int {
	m, n := len(s), len(t)
	// 反转字符串 t，便于通过最长公共后缀 DP 匹配对称两端
	t = reverse(t)

	// 预处理 s 与反转 t 中以每个位置开头的最长回文子串长度
	g1, g2 := calc(s), calc(t)
	ans := max(slices.Max(g1), slices.Max(g2))

	f := make([][]int, m+1)
	for i := range f {
		f[i] = make([]int, n+1)
	}

	for i := 1; i <= m; i++ {
		for j := 1; j <= n; j++ {
			if s[i-1] == t[j-1] {
				f[i][j] = f[i-1][j-1] + 1
				a, b := 0, 0
				if i < m {
					a = g1[i]
				}
				if j < n {
					b = g2[j]
				}
				// 将对称匹配长度 2*f[i][j] 与紧邻回文核长度相加更新答案
				ans = max(ans, f[i][j]*2+a)
				ans = max(ans, f[i][j]*2+b)
			}
		}
	}
	return ans
}

func calc(s string) []int {
	n, g := len(s), make([]int, len(s))
	for i := 0; i < n; i++ {
		expand(s, g, i, i)
		expand(s, g, i, i+1)
	}
	return g
}

func expand(s string, g []int, l, r int) {
	for l >= 0 && r < len(s) && s[l] == s[r] {
		g[l] = max(g[l], r-l+1)
		l, r = l-1, r+1
	}
}

func reverse(s string) string {
	r := []rune(s)
	slices.Reverse(r)
	return string(r)
}