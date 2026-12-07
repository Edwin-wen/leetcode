// ============================================================================
// 4060. 统计偶好数 - 方法一：数位 DP
// 【算法思路】
// 令 F(x) 表示 [0, x] 中偶好数的个数，答案转化为 F(r) - F(l - 1)。将 x 转为十进制字符串后，从高位到低位进行记忆化搜索 dfs(pos, st, lim)，其中 st 为已填入偶数数字个数模 2，lim 表示是否受上界约束。
// 由于 0..9 中奇偶数字各 5 个，自由位上两种奇偶方案数对称，对位数不足的数补前导零后在 [0, 10^(d-1)-1] 上与真实写法的偶好数数量恰好一致，因此无需额外维护前导零状态。
// 【图示推演】
// 示例: l = 18, r = 22 -> 计算 calc(22) - calc(17)
// dfs(pos, st, lim): 填入偶数 i 时 st 翻转 (st + (i&1^1)) % 2，填入奇数时 st 不变
// 区间 [18, 22] 逐个核对偶数数字个数:
// 18(1个偶,奇) | 19(0个偶,偶->计入) | 20(2个偶,偶->计入) | 21(1个偶,奇) | 22(2个偶,偶->计入)
// 合计 3 个偶好数 -> calc(22) - calc(17) = 3
// 【复杂度分析】
// 时间复杂度：O(log r * 10)，空间复杂度：O(log r)。
// ============================================================================

func countEvenlyGoodIntegers(l int64, r int64) int64 {
	var s string
	var f [20][2][2]int64

	calc := func(x int64) int64 {
		s = strconv.FormatInt(x, 10)
		for i := range f {
			for j := range f[i] {
				for k := range f[i][j] {
					f[i][j][k] = -1
				}
			}
		}

		var dfs func(pos, st int, lim bool) int64
		// 数位 DP：记录当前位 pos、偶数个数奇偶性 st 及是否贴合上界 lim
		dfs = func(pos, st int, lim bool) int64 {
			if pos >= len(s) {
				return int64(st ^ 1)
			}
			k := 0
			if lim {
				k = 1
			}
			if f[pos][st][k] != -1 {
				return f[pos][st][k]
			}
			// 确定当前位枚举上界 up（贴界取 s[pos]，否则取 9）
			up := 9
			if lim {
				up = int(s[pos] - '0')
			}
			var res int64
			for i := 0; i <= up; i++ {
				// 填入数字 i，偶数字翻转奇偶状态 st 并递归下一位
				res += dfs(pos+1, (st+(i&1^1))%2, lim && i == up)
			}
			f[pos][st][k] = res
			return res
		}

		return dfs(0, 0, true)
	}

	// 通过 calc(r) - calc(l - 1) 得到区间 [l, r] 答案
	return calc(r) - calc(l-1)
}
