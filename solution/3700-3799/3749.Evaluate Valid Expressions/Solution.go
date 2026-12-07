// ============================================================================
// 3749. 计算有效表达式 - 方法一：递归下降解析
//
// 【算法思路】
// 表达式满足递归文法：expr := integer | op(expr,expr)，采用递归下降函数 parse(i) 解析从下标 i 开始的子表达式，
// 返回 (计算结果, 下一个未处理的下标)。
// 若当前字符是数字或负号 '-'，向后扫描完整整数并返回；
// 否则读取到 '(' 之前的操作符 op，跳过 '(' 后递归解析左操作数 val1、跳过 ',' 后递归解析右操作数 val2、跳过 ')'，
// 最后按 add/sub/mul/div 计算结果并返回。
//
// 【图示推演】
// 以 expression = 「mul(4,sub(9,5))」 为例：
// parse(0): 读取 op = 「mul」，跳过 '(' ->
//   ├─ 左参数 parse(4): 解析整数 4，返回 (4, 5)，跳过 ','
//   └─ 右参数 parse(6): 读取 op = 「sub」，递归得 9 和 5 -> 返回 (4, 14)，跳过 ')'
// 计算 4 * 4 = 16 -> 返回 16。
//
// 【复杂度分析】
// 时间复杂度：O(n)，字符串中的每个字符仅被扫描一次。
// 空间复杂度：O(n)，递归调用栈深度最坏为 O(n)。
// ============================================================================

func evaluateExpression(expression string) int64 {
	var parse func(int) (int64, int)
	parse = func(i int) (int64, int) {
		// 遇到数字或负号时解析整数字面量
		if expression[i] >= '0' && expression[i] <= '9' || expression[i] == '-' {
			j := i
			if expression[j] == '-' {
				j++
			}
			for j < len(expression) && expression[j] >= '0' && expression[j] <= '9' {
				j++
			}
			num, _ := strconv.ParseInt(expression[i:j], 10, 64)
			return num, j
		}

		j := i
		// 提取操作符并跳过左括号
		for expression[j] != '(' {
			j++
		}
		op := expression[i:j]
		j++

		// 递归解析左右两个参数，并跳过分隔逗号与右括号
		val1, nextJ1 := parse(j)
		j = nextJ1 + 1

		val2, nextJ2 := parse(j)
		j = nextJ2 + 1

		var res int64
		// 按操作符计算二元表达式结果
		switch op {
		case "add":
			res = val1 + val2
		case "sub":
			res = val1 - val2
		case "mul":
			res = val1 * val2
		case "div":
			res = val1 / val2
		}

		return res, j
	}

	result, _ := parse(0)
	return result
}
