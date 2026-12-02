// ============================================================================
// 150. 逆波兰表达式求值 - 方法一：栈模拟
//
// 【算法思路】
// 逆波兰表达式（后缀表达式）严格按从左到右的顺序求值，无需括号和优先级判断。
// 遍历 tokens：遇到数字时解析为整数压栈；遇到四则运算符时从栈顶弹出两个操作数，
// 注意先弹出的是右操作数 y，后弹出的是左操作数 x（减法和除法不可交换），计算 x op y 后压回栈中。
// 遍历结束时，栈中唯一剩余的元素即为表达式结果。
//
// 【图示推演】
// 以 tokens = [「4」, 「13」, 「5」, 「/」, 「+」] 为例：
// 1) 「4」 -> stk = [4]
// 2) 「13」-> stk = [4, 13]
// 3) 「5」 -> stk = [4, 13, 5]
// 4) 「/」 -> 弹出 y=5, x=13 -> 13 / 5 = 2 -> stk = [4, 2]
// 5) 「+」 -> 弹出 y=2, x=4  -> 4 + 2 = 6  -> stk = [6] => 返回 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，n 为 tokens 长度，每个 token 仅入栈或触发一次 O(1) 运算。
// 空间复杂度：O(n)，栈中最多存储 O(n) 个操作数。
// ============================================================================

func evalRPN(tokens []string) int {
	// https://github.com/emirpasic/gods#arraystack
	stk := arraystack.New()
	for _, token := range tokens {
		// 多字符（负数或多位正数）或单个数字字符按整数解析入栈
		if len(token) > 1 || token[0] >= '0' && token[0] <= '9' {
			num, _ := strconv.Atoi(token)
			stk.Push(num)
		} else {
			// 先出栈的为右操作数 y，后出栈的为左操作数 x
			y := popInt(stk)
			x := popInt(stk)
			switch token {
			case "+":
				stk.Push(x + y)
			case "-":
				stk.Push(x - y)
			case "*":
				stk.Push(x * y)
			default:
				// Go 整数除法向零截断，直接计算 x / y
				stk.Push(x / y)
			}
		}
	}
	return popInt(stk)
}

func popInt(stack *arraystack.Stack) int {
	v, _ := stack.Pop()
	return v.(int)
}