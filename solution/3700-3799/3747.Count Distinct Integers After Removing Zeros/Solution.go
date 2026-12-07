// ============================================================================
// 3747. 统计移除零后不同整数的数目 - 方法一：数位 DP
//
// 【题目描述】
// 给你一个 正 整数 n。
//
// 对于从 1 到 n 的每个整数 x，我们记下通过移除 x 的十进制表示中的所有零而得到的整数。
//
// 返回一个整数，表示记下的 不同 整数的数量。
//
// 示例 1：
//
// 输入：n = 10
//
// 输出：9
//
// 解释：
//
// 我们记下的整数是 1, 2, 3, 4, 5, 6, 7, 8, 9, 1。有 9 个不同的整数 (1, 2, 3, 4, 5, 6, 7, 8, 9)。
//
// 示例 2：
//
// 输入：n = 3
//
// 输出：3
//
// 解释：
//
// 我们记下的整数是 1, 2, 3。有 3 个不同的整数 (1, 2, 3)。
//
// 提示：
//
// - 1 <= n <= 10^15
//
// 【算法思路】
// 任意 x in [1, n] 移除十进制中的所有 0 后，得到的数 y 不含数字 0 且满足 1 <= y <= x <= n；
// 反之，[1, n] 中任何不含 0 的整数 y 去零后仍为自身。因此问题等价于统计 [1, n] 中不含数字 0 的整数个数。
// 使用数位 DP：dfs(i, zero, lead, limit) 表示处理到第 i 位、是否已出现非前导 0、是否仍处前导零、是否贴合上界时的合法方案数。
// 仅在非贴上界（!limit）状态下进行记忆化，最终返回 dfs(0, 0, 1, 1)。
//
// 【图示推演】
// 以 n = 10 为例（s = 「10」）：
// 第 0 位 d = 0（lead=1, limit=0）：第 1 位可填 1..9 -> 贡献 9 个无零数 (1..9)。
// 第 0 位 d = 1（lead=0, limit=1）：第 1 位仅可填 0（触发 zero=1）-> 贡献 0。
// 总计返回 9。
//
// 【复杂度分析】
// 时间复杂度：O(D * log10(n))，其中 D = 10 为数位枚举个数。
// 空间复杂度：O(log10(n))，用于记忆化数组与递归栈。
// ============================================================================

func countDistinct(n int64) int64 {
	s := []byte(fmt.Sprint(n))
	m := len(s)
	var f [20][2][2][2]int64
	for i := range f {
		for j := range f[i] {
			for k := range f[i][j] {
				for t := range f[i][j][k] {
					f[i][j][k][t] = -1
				}
			}
		}
	}

	var dfs func(i, zero, lead, limit int) int64
	dfs = func(i, zero, lead, limit int) int64 {
		if i == m {
			// 到达末尾时，无非法 0 且非全零才构成有效无零整数
			if zero == 0 && lead == 0 {
				return 1
			}
			return 0
		}

		if limit == 0 && f[i][zero][lead][limit] != -1 {
			return f[i][zero][lead][limit]
		}

		up := 9
		// 根据 limit 确定当前数位的枚举上界 up
		if limit == 1 {
			up = int(s[i] - '0')
		}

		var ans int64 = 0
		for d := 0; d <= up; d++ {
			nxtZero := zero
			// 脱离前导零后遇到 0 则标记 nxtZero = 1
			if d == 0 && lead == 0 {
				nxtZero = 1
			}
			nxtLead := 0
			if lead == 1 && d == 0 {
				nxtLead = 1
			}
			nxtLimit := 0
			if limit == 1 && d == up {
				nxtLimit = 1
			}
			ans += dfs(i+1, nxtZero, nxtLead, nxtLimit)
		}

		if limit == 0 {
			f[i][zero][lead][limit] = ans
		}
		return ans
	}

	return dfs(0, 0, 1, 1)
}
