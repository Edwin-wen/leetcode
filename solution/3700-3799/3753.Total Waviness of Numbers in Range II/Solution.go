// ============================================================================
// 3753. 范围内总波动值 II - 方法一：数位 DP
//
// 【题目描述】
// 给你两个整数 num1 和 num2，表示一个 闭 区间 [num1, num2]。
//
// 一个数字的 波动值 定义为该数字中 峰 和 谷 的总数：
//
// - 如果一个数位 严格大于 其两个相邻数位，则该数位为 峰。
//
// - 如果一个数位 严格小于 其两个相邻数位，则该数位为 谷。
//
// - 数字的第一个和最后一个数位 不能 是峰或谷。
//
// - 任何少于 3 位的数字，其波动值均为 0。
//
// 返回范围 [num1, num2] 内所有数字的波动值之和。
//
// 示例 1：
//
// 输入： num1 = 120, num2 = 130
//
// 输出： 3
//
// 解释：
//
// 在范围 [120, 130] 内：
//
// - 120：中间数位 2 是峰，波动值 = 1。
//
// - 121：中间数位 2 是峰，波动值 = 1。
//
// - 130：中间数位 3 是峰，波动值 = 1。
//
// - 范围内所有其他数字的波动值均为 0。
//
// 因此，总波动值为 1 + 1 + 1 = 3。
//
// 示例 2：
//
// 输入： num1 = 198, num2 = 202
//
// 输出： 3
//
// 解释：
//
// 在范围 [198, 202] 内：
//
// - 198：中间数位 9 是峰，波动值 = 1。
//
// - 201：中间数位 0 是谷，波动值 = 1。
//
// - 202：中间数位 0 是谷，波动值 = 1。
//
// - 范围内所有其他数字的波动值均为 0。
//
// 因此，总波动值为 1 + 1 + 1 = 3。
//
// 示例 3：
//
// 输入： num1 = 4848, num2 = 4848
//
// 输出： 2
//
// 解释：
//
// 数字 4848：第二个数位 8 是峰，第三个数位 4 是谷，波动值为 2。
//
// 提示：
//
// - 1 <= num1 <= num2 <= 10^15
//
// 【算法思路】
// 数据范围增至 10^15，将区间和转化为前缀相减：calc(num2) - calc(num1 - 1)。
// 用数位 DP 从高位到低位填数，dfs(pos, prev2, prev1, started, limit) 同时返回两个值：
// (后续能构成的有效数字个数 cnt, 这些数字在后续产生的总波动值 wav)。
// 当已至少填过两位（prev2 != 10）且 prev1 严格大于或小于 prev2 与当前位 d 时，prev1 形成峰或谷（add = 1），
// 该峰/谷会对后续全部 tc 个合法数字各贡献 1 点波动值，故总波动值累加 tw + tc * add。
//
// 【图示推演】
// 以 calc(121) 为例，当高位已填 「12」(prev2=1, prev1=2) 来到个位 pos=2：
// d = 0: 2 > 1 且 2 > 0 (峰, add=1)，后续 tc=1, tw=0 -> 贡献 wav += 0 + 1*1 = 1
// d = 1: 2 > 1 且 2 > 1 (峰, add=1)，后续 tc=1, tw=0 -> 贡献 wav += 0 + 1*1 = 1
// 其余前缀同理累加，最终 calc(num2) - calc(num1 - 1) 即为区间总波动值。
//
// 【复杂度分析】
// 时间复杂度：O(L * 11 * 11 * 2 * 10)，其中 L = log10(num2) <= 16 为十进制位数。
// 空间复杂度：O(L * 11 * 11 * 2)，用于存储记忆化计数表与波动值表。
// ============================================================================

func totalWaviness(num1 int64, num2 int64) int64 {
	// 利用前缀相减求区间 [num1, num2] 总波动值
	return calc(num2) - calc(num1-1)
}

func calc(x int64) int64 {
	if x < 0 {
		return 0
	}
	s := strconv.FormatInt(x, 10)
	n := len(s)
	var fCnt, fWav [20][11][11][2]int64
	var vis [20][11][11][2]bool
	var dfs func(pos, prev2, prev1, started int, limit bool) (int64, int64)
	dfs = func(pos, prev2, prev1, started int, limit bool) (int64, int64) {
		if pos == n {
			return int64(started), 0
		}
		// 非贴上界状态命中记忆化缓存直接返回
		if !limit && vis[pos][prev2][prev1][started] {
			return fCnt[pos][prev2][prev1][started], fWav[pos][prev2][prev1][started]
		}
		up := 9
		if limit {
			up = int(s[pos] - '0')
		}
		var c, w int64
		for d := 0; d <= up; d++ {
			nlimit := limit && d == up
			ns, np2, np1, add := started, prev1, d, 0
			if started == 0 {
				if d == 0 {
					ns, np2, np1 = 0, 10, 10
				} else {
					ns, np2, np1 = 1, 10, d
				}
			// 判断 prev1 与左右相邻位 prev2、d 是否形成峰或谷
			} else if prev2 != 10 && ((prev1 > prev2 && prev1 > d) || (prev1 < prev2 && prev1 < d)) {
				add = 1
			}
			tc, tw := dfs(pos+1, np2, np1, ns, nlimit)
			c += tc
			// 汇总后续数字个数与总波动值（含当前峰/谷贡献 tc * add）
			w += tw + tc*int64(add)
		}
		if !limit {
			vis[pos][prev2][prev1][started] = true
			fCnt[pos][prev2][prev1][started] = c
			fWav[pos][prev2][prev1][started] = w
		}
		return c, w
	}
	_, wav := dfs(0, 10, 10, 0, true)
	return wav
}
