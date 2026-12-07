// ============================================================================
// 2827. 范围中美丽整数的数目 - 方法一：数位 DP
//
// 【题目描述】
// 给你正整数 low ，high 和 k 。
//
// 如果一个数满足以下两个条件，那么它是 美丽的 ：
//
// - 偶数数位的数目与奇数数位的数目相同。
//
// - 这个整数可以被 k 整除。
//
// 请你返回范围 [low, high] 中美丽整数的数目。
//
// 示例 1：
//
// 输入：low = 10, high = 20, k = 3
// 输出：2
// 解释：给定范围中有 2 个美丽数字：[12,18]
// - 12 是美丽整数，因为它有 1 个奇数数位和 1 个偶数数位，而且可以被 k = 3 整除。
// - 18 是美丽整数，因为它有 1 个奇数数位和 1 个偶数数位，而且可以被 k = 3 整除。
// 以下是一些不是美丽整数的例子：
// - 16 不是美丽整数，因为它不能被 k = 3 整除。
// - 15 不是美丽整数，因为它的奇数数位和偶数数位的数目不相等。
// 给定范围内总共有 2 个美丽整数。
//
// 示例 2：
//
// 输入：low = 1, high = 10, k = 1
// 输出：1
// 解释：给定范围中有 1 个美丽数字：[10]
// - 10 是美丽整数，因为它有 1 个奇数数位和 1 个偶数数位，而且可以被 k = 1 整除。
// 给定范围内总共有 1 个美丽整数。
//
// 示例 3：
//
// 输入：low = 5, high = 5, k = 2
// 输出：0
// 解释：给定范围中有 0 个美丽数字。
// - 5 不是美丽整数，因为它的奇数数位和偶数数位的数目不相等。
//
// 提示：
//
// - 0 < low <= high <= 10^9
//
// - 0 < k <= 20
//
// 【算法思路】
// 将区间 [low, high] 的计数转化为 F(high) - F(low - 1)，其中 F(n) 表示 [1, n] 中美丽整数的个数。
// 使用记忆化搜索 dfs(pos, mod, diff, lead, limit)：pos 为当前数位下标，mod 为当前前缀对 k 的余数，
// diff 为奇数位与偶数位个数之差（加偏移量 10 防止负数），lead 标记是否处于前导零，limit 标记是否受上界约束。
// 前导零不计入奇偶差；仅当无前导零且不受上界约束时记忆化 f[pos][mod][diff]。
//
// 【图示推演】
// 以 low = 10, high = 20, k = 3 为例：
// F(20): s = 「20」
//   pos=0 选 1 (奇, diff=11, mod=1) -> pos=1 可选 0..9
//     选 2 (偶, diff=10, mod=(10+2)%3=0) -> 合法 (12)
//     选 8 (偶, diff=10, mod=(10+8)%3=0) -> 合法 (18)
//   F(20) = 2，F(9) = 0（一位数奇偶位不可能相等），答案 = 2 - 0 = 2
//
// 【复杂度分析】
// 时间复杂度：O(D * k * D * 10)，其中 D <= 10 为数字位数，k <= 20。
// 空间复杂度：O(D * k * D)，用于记忆化三维状态数组。
// ============================================================================

func numberOfBeautifulIntegers(low int, high int, k int) int {
	s := strconv.Itoa(high)
	f := g(len(s), k, 21)

	var dfs func(pos, mod, diff int, lead, limit bool) int
	dfs = func(pos, mod, diff int, lead, limit bool) int {
		if pos >= len(s) {
			// 所有数位填完后，余数为 0 且奇偶位数量相等(diff==10)才计数
			if mod == 0 && diff == 10 {
				return 1
			}
			return 0
		}
		// 无前导零且不受上界约束时可直接复用记忆化结果
		if !lead && !limit && f[pos][mod][diff] != -1 {
			return f[pos][mod][diff]
		}
		up := 9
		if limit {
			up = int(s[pos] - '0')
		}
		ans := 0
		for i := 0; i <= up; i++ {
			// 仍处于前导零时填 0 不计入奇偶差
			if i == 0 && lead {
				ans += dfs(pos+1, mod, diff, true, limit && i == up)
			} else {
				nxt := diff + 1
				if i%2 == 0 {
					nxt -= 2
				}
				// 根据当前位奇偶性更新 diff 并递推余数
				ans += dfs(pos+1, (mod*10+i)%k, nxt, false, limit && i == up)
			}
		}
		if !lead && !limit {
			f[pos][mod][diff] = ans
		}
		return ans
	}

	a := dfs(0, 0, 10, true, true)
	s = strconv.Itoa(low - 1)
	f = g(len(s), k, 21)
	b := dfs(0, 0, 10, true, true)
	// 前缀和思想计算区间 [low, high] 内的美丽整数个数
	return a - b
}

func g(m, n, k int) [][][]int {
	f := make([][][]int, m)
	for i := 0; i < m; i++ {
		f[i] = make([][]int, n)
		for j := 0; j < n; j++ {
			f[i][j] = make([]int, k)
			for d := 0; d < k; d++ {
				f[i][j][d] = -1
			}
		}
	}
	return f
}