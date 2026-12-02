// ============================================================================
// 1201. 丑数 III - 方法一：二分查找 + 容斥原理
// 【算法思路】
// 1. 记 f(x) 为 [1, x] 内能被 a、b 或 c 整除的正整数个数，由容斥原理可得 f(x) = x/a + x/b + x/c - x/lcm(a,b) - x/lcm(b,c) - x/lcm(a,c) + x/lcm(a,b,c)。
// 2. f(x) 随 x 单调不减，第 n 个丑数即为满足 f(x) >= n 的最小正整数 x；在 [1, 2*10^9] 上二分查找即可。
// 【图示推演】
// n = 3, a = 2, b = 3, c = 5 -> lcm: ab=6, bc=15, ac=10, abc=30
// 检验 x = 4: f(4) = 4/2 + 4/3 + 4/5 - 0 - 0 - 0 + 0 = 2 + 1 + 0 = 3 >= 3
// 检验 x = 3: f(3) = 1 + 1 + 0 = 2 < 3 -> 最小满足条件的 x = 4
// 【复杂度分析】
// 时间复杂度：O(log U + log(max(a,b,c)))，U = 2 * 10^9 为二分上界；空间复杂度：O(1)。
// ============================================================================

func nthUglyNumber(n int, a int, b int, c int) int {
	// 预处理两两及三者的最小公倍数
	ab, bc, ac := lcm(a, b), lcm(b, c), lcm(a, c)
	abc := lcm(ab, c)
	var l, r int = 1, 2e9
	for l < r {
		mid := (l + r) >> 1
		// 利用容斥公式统计不超过 mid 的丑数数量
		if mid/a+mid/b+mid/c-mid/ab-mid/bc-mid/ac+mid/abc >= n {
			// 满足至少 n 个丑数时收缩右边界以求最小值
			r = mid
		} else {
			l = mid + 1
		}
	}
	return l
}

func gcd(a, b int) int {
	if b == 0 {
		return a
	}
	return gcd(b, a%b)
}

func lcm(a, b int) int {
	return a * b / gcd(a, b)
}