// ============================================================================
// 640. 求解方程 - 方法一：数学
//
// 【算法思路】
// 将方程按等号 '=' 拆分为左右两部分，分别解析出「未知数 x 的总系数」和「常数总和」，将方程化简为 x1 * x + y1 = x2 * x + y2。
// 比较系数：若 x1 == x2 且 y1 == y2，方程恒成立返回 Infinite solutions；若 x1 == x2 且 y1 != y2，方程矛盾返回 No solution；否则唯一整数解为 (y2 - y1) / (x1 - x2)。
//
// 【图示推演】
// equation = 「x+5-3+x=6+x-2」
//   左式解析: x1 = 1 + 1 = 2, y1 = 5 - 3 = 2  => 2x + 2
//   右式解析: x2 = 1,         y2 = 6 - 2 = 4  => 1x + 4
//   x1 != x2 => x = (4 - 2) / (2 - 1) = 2 => 「x=2」
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（拆分字符串与切片），其中 n 为方程字符串长度。
// ============================================================================

func solveEquation(equation string) string {
	f := func(s string) []int {
		x, y := 0, 0
		// 若表达式首字符不是负号，则补全正号以统一「符号 + 项」解析逻辑
		if s[0] != '-' {
			s = "+" + s
		}
		i, n := 0, len(s)
		for i < n {
			sign := 1
			if s[i] == '-' {
				sign = -1
			}
			i++
			j := i
			// 向后扫描直至遇到下一个运算符，切出当前完整项 v
			for j < n && s[j] != '+' && s[j] != '-' {
				j++
			}
			v := s[i:j]
			// 若以 x 结尾则归入 x 系数（省略数字时默认系数为 1），否则归入常数项
			if s[j-1] == 'x' {
				a := 1
				if len(v) > 1 {
					a, _ = strconv.Atoi(v[:len(v)-1])
				}
				x += sign * a
			} else {
				a, _ := strconv.Atoi(v)
				y += sign * a
			}
			i = j
		}
		return []int{x, y}
	}

	es := strings.Split(equation, "=")
	a, b := f(es[0]), f(es[1])
	x1, y1 := a[0], a[1]
	x2, y2 := b[0], b[1]
	// 左右 x 系数相等时，依常数是否相等区分无穷解与无解
	if x1 == x2 {
		if y1 == y2 {
			return "Infinite solutions"
		} else {
			return "No solution"
		}
	}
	// 求解唯一整数解 x = (y2 - y1) / (x1 - x2)
	return fmt.Sprintf("x=%d", (y2-y1)/(x1-x2))
}