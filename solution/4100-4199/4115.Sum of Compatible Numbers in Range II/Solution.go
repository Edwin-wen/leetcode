// ============================================================================
// 4115. 区间内的兼容数字之和 II - 方法一：数位 DP
//
// 【算法思路】
// 兼容整数 x 需落在 [lo, hi] = [max(1, n - k), n + k] 内，且满足 (n & x) == 0（即 n 的二进制中为 1 的位，x 必须为 0）。利用前缀和思想，答案为 (calc(hi) - calc(lo - 1) + MOD) % MOD，其中 calc(x) 表示 [0, x] 内与 n 按位与为 0 的整数之和。
// 从高位到低位进行二进制数位 DP：dfs(i, lim) 返回第 i..0 位在受限状态 lim 下能构成的 (合法方案数 cnt, 数值总和 s)。若 n 的第 i 位为 1，则当前位只能填 0；否则可填 0..up。填 cur 时，该位对总和的贡献为 cnt1 * cur * (2^i)，累加并取模。
//
// 【图示推演】
// 以 n = 2 (10₂), k = 3 为例：lo = 1, hi = 5 (101₂), m = 3 位：
//   n 的第 1 位为 1，故 x 的第 1 位强制为 0（只能形如 ?0?₂）
//   calc(5): 合法数 000(0), 001(1), 100(4), 101(5) -> 和为 0+1+4+5 = 10
//   calc(0): 合法数 000(0) -> 和为 0
//   最终答案 = (10 - 0) % MOD = 10
//
// 【复杂度分析】
// 时间复杂度：O(log(n + k))，状态数为二进制位数乘以 2，每状态转移 O(1)。
// 空间复杂度：O(log(n + k))，用于存储记忆化数组与递归栈。
// ============================================================================

func sumOfGoodIntegers(n int64, k int64) int {
	const MOD int64 = 1_000_000_007
	var num int64
	var memo [64][2][2]int64

	calc := func(x int64, m int) int64 {
		num = x
		for i := range memo {
			for j := range memo[i] {
				memo[i][j] = [2]int64{-1, -1}
			}
		}

		var dfs func(int, bool) (int64, int64)
		dfs = func(i int, lim bool) (int64, int64) {
			if i < 0 {
				return 1, 0
			}
			j := 0
			if lim {
				j = 1
			}
			if memo[i][j][0] != -1 {
				return memo[i][j][0], memo[i][j][1]
			}
			up := int64(1)
			if lim {
				up = num >> i & 1
			}
			var cnt, s int64
			for cur := int64(0); cur <= up; cur++ {
				// 若 n 的第 i 位为 1，为保证 (n & x) == 0，当前位不能填 1
				if (n>>i&1) == 1 && cur == 1 {
					continue
				}
				cnt1, s1 := dfs(i-1, lim && cur == up)
				cnt = (cnt + cnt1) % MOD
				// 当前位填 cur 对总和的贡献为后续方案数 cnt1 乘以位权 2^i
				s = (s + s1 + cnt1*((1<<i)%MOD)%MOD*cur) % MOD
			}
			memo[i][j] = [2]int64{cnt, s}
			return cnt, s
		}

		_, s := dfs(m-1, true)
		return s
	}

	// 通过前缀和差分 calc(hi) - calc(lo - 1) 计算区间 [lo, hi] 的兼容数字之和
	lo := max(int64(1), n-k)
	hi := n + k
	m := 64 - bits.LeadingZeros64(uint64(hi))
	right := calc(hi, m)
	left := calc(lo-1, m)
	return int((right - left + MOD) % MOD)
}
