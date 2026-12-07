// ============================================================================
// 3869. 统计区间内奇妙数的数目 - 方法一：数位 DP
//
// 【算法思路】
// 将区间 [l, r] 的计数转化为前缀差 calc(r) - calc(l - 1)，利用数位 DP 统计 [0, x] 内奇妙数的数量。
// 定义记忆化搜索 dfs(pos, s, prev, st, lim)：pos 为当前数位下标，s 为当前数位和，prev 为前一位数字，st 表示数位单调状态（0=尚未形成两位数/前导零，1=严格递增，2=严格递减，3=已破坏严格单调），lim 表示是否贴着上界。
// 当递归到达终点 pos == n 时：若 st != 3，说明数本身严格单调，直接返回 1；否则调用 check(s) 判断数位和 s 是否为好数（因为 r <= 10^15，s <= 135，s < 100 时只需 s % 11 != 0，s >= 100 时百位必为 1，仅当十位 > 1 且十位 < 个位时严格递增）。
//
// 【图示推演】
// 示例: l = 8, r = 10 -> 计算 calc(10) - calc(7)
//   calc(10) (num = 「10」):
//     pos=0 取 0 (前导零, st=0) -> pos=1 取 0..9: 均保持 st=0 (!=3) -> 贡献 10 个 (0..9)
//     pos=0 取 1 (st=0, prev=1, lim=true) -> pos=1 仅能取 0: 0 < 1 -> nxtSt=2 (严格递减, !=3) -> 贡献 1 个 (10)
//   calc(10) = 11, calc(7) = 8 (0..7)
//   最终答案 = 11 - 8 = 3 (对应 8, 9, 10)
//
// 【复杂度分析】
// 时间复杂度：O(D^3 * log^2 r)，其中 D = 10，状态数为 O(log r * 9 log r * 10 * 4)，每个状态枚举至多 10 个数字。
// 空间复杂度：O(D^2 * log^2 r)，用于记忆化数组存储不受上界限制的状态。
// ============================================================================

func countFancy(l int64, r int64) int64 {
	// 判断数位和 s 是否为严格单调的好数
	check := func(s int) bool {
		if s < 100 {
			return s%11 != 0
		}
		mid := (s / 10) % 10
		last := s % 10
		return mid > 1 && mid < last
	}

	var num string
	var n int
	var f [][][][]int64

	var dfs func(pos, s, prev, st int, lim bool) int64
	dfs = func(pos, s, prev, st int, lim bool) int64 {
		// 递归终点：若本身仍严格单调则返回 1，否则检查数位和
		if pos >= n {
			if st != 3 {
				return 1
			}
			if check(s) {
				return 1
			}
			return 0
		}

		if !lim && f[pos][s][prev][st] != -1 {
			return f[pos][s][prev][st]
		}

		up := 9
		if lim {
			up = int(num[pos] - '0')
		}

		var res int64 = 0

		for i := 0; i <= up; i++ {
			nxtSt := st

			// 根据当前单调状态 st 与前一位 prev 转移至 nxtSt
			if st == 0 {
				if prev == 0 {
					nxtSt = 0
				} else if i > prev {
					nxtSt = 1
				} else if i < prev {
					nxtSt = 2
				} else {
					nxtSt = 3
				}
			} else if st == 1 {
				if i > prev {
					nxtSt = 1
				} else {
					nxtSt = 3
				}
			} else if st == 2 {
				if i < prev {
					nxtSt = 2
				} else {
					nxtSt = 3
				}
			} else {
				nxtSt = 3
			}

			res += dfs(pos+1, s+i, i, nxtSt, lim && i == up)
		}

		if !lim {
			f[pos][s][prev][st] = res
		// 通过前缀差 calc(r) - calc(l - 1) 计算区间答案
		}

		return res
	}

	calc := func(x int64) int64 {
		num = strconv.FormatInt(x, 10)
		n = len(num)

		f = make([][][][]int64, n)
		for i := 0; i < n; i++ {
			f[i] = make([][][]int64, 9*n+1)
			for j := 0; j <= 9*n; j++ {
				f[i][j] = make([][]int64, 10)
				for k := 0; k < 10; k++ {
					f[i][j][k] = make([]int64, 4)
					for t := 0; t < 4; t++ {
						f[i][j][k][t] = -1
					}
				}
			}
		}

		return dfs(0, 0, 0, 0, true)
	}

	return calc(r) - calc(l-1)
}
