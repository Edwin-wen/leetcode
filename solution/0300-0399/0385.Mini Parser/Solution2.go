// ============================================================================
// 385. 迷你语法分析器 - 方法二：显式栈（单遍线性扫描）
//
// 【算法思路】
// 若输入不以 '[' 开头，说明整体是一个整数，直接转化返回。
// 否则使用显式栈 stk 维护当前正在构建的各层 NestedInteger 列表，并用 x 和 neg 累积当前数字及正负号：
//   - 遇到 '-'：标记 neg = true；
//   - 遇到数字：累加 x = x * 10 + digit；
//   - 遇到 '['：新建一个空列表 NestedInteger 压入栈顶；
//   - 遇到 ',' 或 ']'：若前一个字符是数字，则将带符号的整数 x 加入当前栈顶列表；重置 x = 0, neg = false。
//     若当前字符是 ']' 且栈深度 > 1，说明当前子列表构建完毕，将其出栈并挂载到外层栈顶列表中。
// 扫描结束时栈中仅剩最外层列表，返回栈顶即可。
//
// 【图示推演】
// 示例 s = 「[123,[456]]」：
//   '['     -> stk: [ListA]
//   「123」 -> x=123
//   ','     -> 前一位为数字，ListA.add(123), x=0
//   '['     -> stk: [ListA, ListB]
//   「456」 -> x=456
//   ']'     -> ListB.add(456); 栈深>1，弹出 ListB 挂入 ListA -> stk: [ListA]
//   ']'     -> 栈深==1 不弹，最终返回 ListA。
//
// 【复杂度分析】
// 时间复杂度：O(n)，字符串仅扫描一遍；空间复杂度：O(n)，显式栈最大深度不超过嵌套层数。
// ============================================================================

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * type NestedInteger struct {
 * }
 *
 * // Return true if this NestedInteger holds a single integer, rather than a nested list.
 * func (n NestedInteger) IsInteger() bool {}
 *
 * // Return the single integer that this NestedInteger holds, if it holds a single integer
 * // The result is undefined if this NestedInteger holds a nested list
 * // So before calling this method, you should have a check
 * func (n NestedInteger) GetInteger() int {}
 *
 * // Set this NestedInteger to hold a single integer.
 * func (n *NestedInteger) SetInteger(value int) {}
 *
 * // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 * func (n *NestedInteger) Add(elem NestedInteger) {}
 *
 * // Return the nested list that this NestedInteger holds, if it holds a nested list
 * // The list length is zero if this NestedInteger holds a single integer
 * // You can access NestedInteger's List element directly if you want to modify it
 * func (n NestedInteger) GetList() []*NestedInteger {}
 */
func deserialize(s string) *NestedInteger {
	if s[0] != '[' {
		v, _ := strconv.Atoi(s)
		ans := NestedInteger{}
		ans.SetInteger(v)
		return &ans
	}
	stk := []*NestedInteger{}
	x := 0
	neg := false
	for i, c := range s {
		if c == '-' {
			neg = true
		} else if c >= '0' && c <= '9' {
			x = x*10 + int(c-'0')
		// 遇到 '[' 创建新的空列表节点压栈
		} else if c == '[' {
			stk = append(stk, &NestedInteger{})
		} else if c == ',' || c == ']' {
			// 前一位是数字时才将累计值 x 装入当前栈顶列表，避免空列表或 '],' 重复添加
			if s[i-1] >= '0' && s[i-1] <= '9' {
				if neg {
					x = -x
				}
				t := NestedInteger{}
				t.SetInteger(x)
				stk[len(stk)-1].Add(t)
			}
			x = 0
			neg = false
			// 遇到 ']' 且非最外层时弹出子列表并添加到外层栈顶
			if c == ']' && len(stk) > 1 {
				t := stk[len(stk)-1]
				stk = stk[:len(stk)-1]
				stk[len(stk)-1].Add(*t)
			}
		}
	}
	return stk[0]
}