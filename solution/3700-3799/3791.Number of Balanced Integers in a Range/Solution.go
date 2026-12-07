// ============================================================================
// 3791. 给定范围内平衡整数的数目 - 方法一：数位 DP
// 【算法思路】
// 平衡整数至少有两位且奇偶位数字和相等，因此最小的平衡整数为 11；若 high < 11 直接返回 0，否则将 low 提升至 max(low, 11)。
// 采用前缀相减 calc(high) - calc(low - 1) 求解，其中 calc(x) 用记忆化数位 DP dfs(pos, diff, lim) 统计 [0, x] 内奇偶位数字和之差 diff == 0 的数字个数。
// 由于前导零不会改变奇偶位数字和之差（0 贡献为 0），且 low - 1 >= 10 已自动将 0（唯一的一位 diff==0 的数）在 b - a 中抵消，因此无需额外维护前导零状态。
// 【图示推演】
// 以 low = 120, high = 129 为例：
// 计算 calc(129) 与 calc(119) 之差：
// pos=0(偶索引, +): 选 1 -> diff = +1
// pos=1(奇索引, -): 选 2 -> diff = 1 - 2 = -1
// pos=2(偶索引, +): 选 1 -> diff = -1 + 1 = 0（平衡数 121）
// 在 [120, 129] 内仅有 121 满足 diff == 0 -> 返回 1
// 【复杂度分析】
// 时间复杂度：O(D^2 * log^2 M)，其中 M = high，D = 10，状态数约为位数乘以差值范围。
// 空间复杂度：O(D * log^2 M)，用于记忆化数组存储状态。
// ============================================================================

func countBalanced(low int64, high int64) int64 {
	if high < 11 {
		return 0
	}
	if low < 11 {
		low = 11
	}
	const base = 90

	var num []byte
	var f [20][181]int64

	var dfs func(pos int, diff int, lim bool) int64
	// 记忆化数位 DP：统计从 pos 位起能使最终 diff == 0 的方案数
	dfs = func(pos int, diff int, lim bool) int64 {
		if pos >= len(num) {
			if diff == 0 {
				return 1
			}
			return 0
		}
		if !lim && f[pos][diff+base] != -1 {
			return f[pos][diff+base]
		}
		up := 9
		if lim {
			up = int(num[pos] - '0')
		}
		var res int64 = 0
		for i := 0; i <= up; i++ {
			// 根据当前位奇偶性累加或减去数字 i
			if pos%2 == 0 {
				res += dfs(pos+1, diff+i, lim && i == up)
			} else {
				res += dfs(pos+1, diff-i, lim && i == up)
			}
		}
		if !lim {
			f[pos][diff+base] = res
		}
		return res
	}

	num = []byte(fmt.Sprint(low - 1))
	for i := range f {
		for j := range f[i] {
			f[i][j] = -1
		}
	}
	a := dfs(0, 0, true)

	num = []byte(fmt.Sprint(high))
	for i := range f {
		for j := range f[i] {
			f[i][j] = -1
		}
	}
	b := dfs(0, 0, true)

	// 前缀差分得到 [low, high] 内的平衡整数总数
	return b - a
}
