// ============================================================================
// 1067. 范围内的数字计数 - 方法一：数位 DP（前缀相减）
//
// 【题目描述】
// 给定一个在 0 到 9 之间的整数 d，和两个正整数 low 和 high 分别作为上下界。返回 d 在 low 和 high 之间的整数中出现的次数，包括边界 low 和 high。
//
// 示例 1：
//
// 输入：d = 1, low = 1, high = 13
// 输出：6
// 解释：
// 数字 d=1 在 1,10,11,12,13 中出现 6 次。注意 d=1 在数字 11 中出现两次。
//
// 示例 2：
//
// 输入：d = 3, low = 100, high = 250
// 输出：35
// 解释：
// 数字 d=3 在 103,113,123,130,131,...,238,239,243 出现 35 次。
//
// 提示：
//
// - 0 <= d <= 9
//
// - 1 <= low <= high <= 2×10^8
//
// 【算法思路】
// 统计区间 [low, high] 内所有整数中数字 d 出现的总次数，可利用前缀思想转化为 f(high) - f(low - 1)，其中 f(n) 表示 1..n 中数字 d 出现的次数。
// 在 f(n) 中将 n 从低到高拆成数位数组 a[1..len]，采用记忆化搜索 dfs(pos, cnt, lead, limit)：pos 为当前处理到的数位，cnt 为高位已填入的 d 的个数，lead 标记是否仍处于前导零状态，limit 标记当前位是否受限于原数上界 a[pos]。
// 特别注意当 lead 为真且当前位填 0 时，属于前导零而非有效数字 0，此时不累加 cnt（防止 d == 0 时误统计前导零）。
//
// 【图示推演】
// 示例: d = 1, low = 1, high = 13 -> 计算 f(13) - f(0)
// f(13): 拆位 a[2]=1, a[1]=3, 调用 dfs(pos=2, cnt=0, lead=true, limit=true)
//   pos=2 填 0(仍前导零): pos=1 可填 0..9 -> 仅 1 贡献 1 次
//   pos=2 填 1(cnt=1, limit=true): pos=1 可填 0..3 -> 10(1次), 11(2次), 12(1次), 13(1次)
// f(13) = 1 + (1 + 2 + 1 + 1) = 6, f(0) = 0 -> 最终返回 6
//
// 【复杂度分析】
// 时间复杂度：O(L^2 * 10)，其中 L = log10(high) <= 10 为十进制位数；空间复杂度：O(L^2)。
// ============================================================================

func digitsCount(d int, low int, high int) int {
	f := func(n int) int {
		a := make([]int, 11)
		dp := make([][]int, 11)
		for i := range dp {
			dp[i] = make([]int, 11)
			for j := range dp[i] {
				dp[i][j] = -1
			}
		}
		l := 0
		for n > 0 {
			l++
			a[l] = n % 10
			n /= 10
		}

		var dfs func(int, int, bool, bool) int
		dfs = func(pos, cnt int, lead, limit bool) int {
			if pos <= 0 {
				return cnt
			}
			// 未贴上界且无前导零的通用状态可直接读取记忆化缓存
			if !lead && !limit && dp[pos][cnt] != -1 {
				return dp[pos][cnt]
			}
			up := 9
			if limit {
				up = a[pos]
			}
			ans := 0
			for i := 0; i <= up; i++ {
				// 处理前导零：若继续填 0 则不更新 cnt，防止 d=0 时多算前导零
				if i == 0 && lead {
					ans += dfs(pos-1, cnt, lead, limit && i == up)
				} else {
					t := cnt
					if d == i {
						t++
					}
					// 非前导零时若填入数字 d 则将计数 t 加 1
					ans += dfs(pos-1, t, false, limit && i == up)
				}
			}
			if !lead && !limit {
				dp[pos][cnt] = ans
			}
			return ans
		}

		return dfs(l, 0, true, true)
	}
	// 通过前缀差分计算区间 [low, high] 内数字 d 的出现总次数
	return f(high) - f(low-1)
}