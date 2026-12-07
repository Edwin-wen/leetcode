// ============================================================================
// 2851. 字符串转换 - 方法一：Z 函数 + 矩阵快速幂
//
// 【题目描述】
// 给你两个长度都为 n 的字符串 s 和 t 。你可以对字符串 s 执行以下操作：
//
// - 将 s 长度为 l （0 < l < n）的 后缀字符串 删除，并将它添加在 s 的开头。
//
// 比方说，s = 'abcd' ，那么一次操作中，你可以删除后缀 'cd' ，并将它添加到 s 的开头，得到 s = 'cdab' 。
//
// 给你一个整数 k ，请你返回 恰好 k 次操作将 s 变为 t 的方案数。
//
// 由于答案可能很大，返回答案对 10^9 + 7 取余 后的结果。
//
// 示例 1：
//
// 输入：s = "abcd", t = "cdab", k = 2
// 输出：2
// 解释：
// 第一种方案：
// 第一次操作，选择 index = 3 开始的后缀，得到 s = "dabc" 。
// 第二次操作，选择 index = 3 开始的后缀，得到 s = "cdab" 。
//
// 第二种方案：
// 第一次操作，选择 index = 1 开始的后缀，得到 s = "bcda" 。
// 第二次操作，选择 index = 1 开始的后缀，得到 s = "cdab" 。
//
// 示例 2：
//
// 输入：s = "ababab", t = "ababab", k = 1
// 输出：2
// 解释：
// 第一种方案：
// 选择 index = 2 开始的后缀，得到 s = "ababab" 。
//
// 第二种方案：
// 选择 index = 4 开始的后缀，得到 s = "ababab" 。
//
// 提示：
//
// - 2 <= s.length <= 5 * 10^5
//
// - 1 <= k <= 10^15
//
// - s.length == t.length
//
// - s 和 t 都只包含小写英文字母。
//
// 【算法思路】
// 每次将后缀移到开头等价于循环右移，每个旋转结果可由偏移量 idx ∈ [0, n-1] 表示。
// 构造 s + t + t 并计算 Z 函数：对 i ∈ [n, 2n)，若 z[i] >= n，说明旋转偏移 i - n 对应的字符串等于 t。
// 按偏移是否为 0 将状态分为两类：dp[0]（回到原串）和 dp[1]（任一特定非零旋转）。
// 转移方程：dp'[0] = (n-1)*dp[1]，dp'[1] = dp[0] + (n-2)*dp[1]，用 2×2 矩阵快速幂在 O(log k) 内求第 k 步方案数，再按匹配位置累加。
//
// 【图示推演】
// 以 s = 「abcd」, t = 「cdab」, k = 2 为例 (n = 4)：
//   转移矩阵 M = [[0, 1], [3, 2]]，M^2 = [[3, 2], [6, 7]] -> dp = [3, 2]
//   s + t + t = 「abcdcdabcdab」，在 [4, 8) 中仅 i=6 满足 z[6] >= 4 (偏移 2 != 0)
//   累加 dp[1] = 2 => 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n + log k)，Z 函数线性扫描 O(n)，2×2 矩阵快速幂 O(log k)。
// 空间复杂度：O(n)，用于存储拼接字符串与 Z 数组。
// ============================================================================

func numberOfWays(s string, t string, k int64) int {
	const mod = 1_000_000_007
	add := func(x, y int) int {
		x += y
		if x >= mod {
			x -= mod
		}
		return x
	}
	mul := func(x, y int) int {
		return int(int64(x) * int64(y) % mod)
	}
	// 计算 Z 函数数组，线性定位所有与 t 匹配的循环移位
	getZ := func(s string) []int {
		n := len(s)
		z := make([]int, n)
		left, right := 0, 0
		for i := 1; i < n; i++ {
			if i <= right && z[i-left] <= right-i {
				z[i] = z[i-left]
			} else {
				zI := right - i + 1
				if zI < 0 {
					zI = 0
				}
				for i+zI < n && s[i+zI] == s[zI] {
					zI++
				}
				z[i] = zI
			}
			if i+z[i]-1 > right {
				left = i
				right = i + z[i] - 1
			}
		}
		return z
	}
	matrixMultiply := func(a, b [][]int) [][]int {
		m, n, p := len(a), len(a[0]), len(b[0])
		r := make([][]int, m)
		for i := range r {
			r[i] = make([]int, p)
			for j := 0; j < p; j++ {
				for k := 0; k < n; k++ {
					r[i][j] = add(r[i][j], mul(a[i][k], b[k][j]))
				}
			}
		}
		return r
	}
	// 矩阵快速幂，O(log k) 计算 k 步转移矩阵
	matrixPower := func(a [][]int, y int64) [][]int {
		n := len(a)
		r := make([][]int, n)
		x := make([][]int, n)
		for i := 0; i < n; i++ {
			r[i] = make([]int, n)
			x[i] = make([]int, n)
			r[i][i] = 1
			copy(x[i], a[i])
		}
		for y > 0 {
			if y&1 == 1 {
				r = matrixMultiply(r, x)
			}
			x = matrixMultiply(x, x)
			y >>= 1
		}
		return r
	}
	n := len(s)
	// 求 k 步后回到原串(dp[0])与任一非零旋转(dp[1])的方案数
	dp := matrixPower([][]int{{0, 1}, {n - 1, n - 2}}, k)[0]
	s += t + t
	z := getZ(s)
	result := 0
	for i := n; i < n+n; i++ {
		// 遍历 [n, 2n) 中所有匹配位置并累加对应方案数
		if z[i] >= n {
			if i-n == 0 {
				result = add(result, dp[0])
			} else {
				result = add(result, dp[1])
			}
		}
	}
	return result
}
