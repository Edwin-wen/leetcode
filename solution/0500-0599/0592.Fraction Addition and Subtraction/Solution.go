// ============================================================================
// 592. 分数加减运算 - 方法一：数学（通分求和与约分）
//
// 【算法思路】
// 若表达式首字符为数字则先在头部补上 '+'，使所有分数统一具有「符号+分子/分母」格式。
// 由于所有输入分母在 [1, 10] 内，可取公共分母 y = 6 * 7 * 8 * 9 * 10（也可逐步交叉通分）累加分子 x。
// 遍历结束后求 |x| 与 y 的最大公约数 z 约分，格式化为 「x/y」 返回。
//
// 【图示推演】
//   expression = 「1/3-1/2」 -> 补 '+' 得 「+1/3-1/2」
//   取 y = 30240 (1..10 的公倍数): +1/3 -> x = 10080; -1/2 -> x = 10080 - 15120 = -5040
//   gcd(5040, 30240) = 5040 -> 约分得 「-1/6」
//
// 【复杂度分析】
// 时间复杂度 O(n + log V)，空间复杂度 O(1)（不计输入预处理切片），n 为字符串长度，V 为通分后分母规模。
// ============================================================================

func fractionAddition(expression string) string {
	// 取包含 1..10 所有分母因子的公共分母 y，避免逐步通分
	x, y := 0, 6*7*8*9*10
	if unicode.IsDigit(rune(expression[0])) {
		expression = "+" + expression
	}
	i, n := 0, len(expression)
	for i < n {
		sign := 1
		// 逐段解析正负号与 a/b，并折算到公共分母上累加分子 x
		if expression[i] == '-' {
			sign = -1
		}
		i++
		j := i
		for j < n && expression[j] != '+' && expression[j] != '-' {
			j++
		}
		s := expression[i:j]
		t := strings.Split(s, "/")
		a, _ := strconv.Atoi(t[0])
		b, _ := strconv.Atoi(t[1])
		x += sign * a * y / b
		i = j
	}
	// 求最大公约数对分子分母约分
	z := gcd(abs(x), y)
	x /= z
	y /= z
	return fmt.Sprintf("%d/%d", x, y)
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}

func gcd(a, b int) int {
	if b == 0 {
		return a
	}
	return gcd(b, a%b)
}