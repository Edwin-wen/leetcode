// ============================================================================
// 241. 为运算表达式设计优先级 - 方法一：分治 + 记忆化搜索
//
// 【算法思路】
// 表达式中的每一个二元运算符都可以作为最后一步计算的根节点，从而将原表达式划分为左右两个子表达式。
// 递归求出左右子表达式各自所有可能的计算结果列表，再按当前运算符进行笛卡尔积组合，并利用哈希表缓存已计算过的子串结果，避免重复递归。
// 当子表达式不再包含运算符（仅由数字组成）时，直接将其解析为单元素整数列表返回。
//
// 【图示推演】
// 以 expression = 「2*3-4*5」 为例（枚举最后执行的运算符）：
//   split at 「*」(index 1):  left=「2」->[2]   right=「3-4*5」->[-17, -5]  => [-34, -10]
//   split at 「-」(index 3):  left=「2*3」->[6] right=「4*5」->[20]        => [-14]
//   split at 「*」(index 5):  left=「2*3-4」->[2, -2]  right=「5」->[5]     => [10, -10]
// 汇总全部结果：[-34, -10, -14, 10, -10]
//
// 【复杂度分析】
// 时间复杂度：O(2^n) 级别（与卡特兰数及组合结果数相关，记忆化可避免相同子串重复求解），其中 n 为表达式长度。
// 空间复杂度：O(n * C_k) 级别，用于递归栈与记忆化表存储各子串的结果集。
// ============================================================================

var memo = map[string][]int{}

func diffWaysToCompute(expression string) []int {
	return dfs(expression)
}

func dfs(exp string) []int {
	// 若子串已计算过则直接从全局记忆化 map 返回
	if v, ok := memo[exp]; ok {
		return v
	}
	// 操作数不超过两位数，长度小于 3 即为纯数字基准情形
	if len(exp) < 3 {
		v, _ := strconv.Atoi(exp)
		return []int{v}
	}
	ans := []int{}
	for i, c := range exp {
		// 遇到运算符时拆分左右子串并递归求值
		if c == '-' || c == '+' || c == '*' {
			left, right := dfs(exp[:i]), dfs(exp[i+1:])
			for _, a := range left {
				// 组合左右子串结果集并按运算符计算写入 ans
				for _, b := range right {
					if c == '-' {
						ans = append(ans, a-b)
					} else if c == '+' {
						ans = append(ans, a+b)
					} else {
						ans = append(ans, a*b)
					}
				}
			}
		}
	}
	// 缓存当前子表达式的结果切片
	memo[exp] = ans
	return ans
}