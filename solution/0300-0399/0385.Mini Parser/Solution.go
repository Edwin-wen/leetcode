// ============================================================================
// 385. 迷你语法分析器 - 方法一：递归下降解析
//
// 【题目描述】
// 给定一个字符串 s 表示一个整数嵌套列表，实现一个解析它的语法分析器并返回解析的结果 NestedInteger 。
//
// 列表中的每个元素只可能是整数或整数嵌套列表
//
// 示例 1：
//
// 输入：s = "324",
// 输出：324
// 解释：你应该返回一个 NestedInteger 对象，其中只包含整数值 324。
//
// 示例 2：
//
// 输入：s = "[123,[456,[789]]]",
// 输出：[123,[456,[789]]]
// 解释：返回一个 NestedInteger 对象包含一个有两个元素的嵌套列表：
// 1. 一个 integer 包含值 123
// 2. 一个包含两个元素的嵌套列表：
// i. 一个 integer 包含值 456
// ii. 一个包含一个元素的嵌套列表
// a. 一个 integer 包含值 789
//
// 提示：
//
// - 1 <= s.length <= 5 * 10^4
//
// - s 由数字、方括号 "[]"、负号 '-' 、逗号 ','组成
//
// - 用例保证 s 是可解析的 NestedInteger
//
// - 输入中的所有值的范围是 [-10^6, 10^6]
//
// 【算法思路】
// 根据输入字符串 s 的语法结构进行递归下降解析：
// 1）若 s 为空串或 「[]」，直接返回空的 NestedInteger 列表对象；
// 2）若 s 不以 '[' 开头，说明当前片段是一个纯整数，直接解析并返回单整数 NestedInteger；
// 3）否则 s 形如 [elem_1, elem_2, ...]：去掉外层左右括号（从 i = 1 开始扫描），用 depth 维护当前嵌套括号深度，用 j 记录当前顶层元素的起始下标。
//    遇到 '[' 时 depth 加 1，遇到 ']' 时 depth 减 1（注意最外层的结尾 ']' 使 depth 回到 0 之前或在 depth == 0 且 i == len - 1 时触发切分）；
//    当 depth == 0 且遇到逗号 ',' 或字符串末尾右括号时，截取 s[j:i] 递归解析并 add 到结果列表，随后更新 j = i + 1。
//
// 【图示推演】
// 示例 s = 「[123,[456,[789]]]」：
//   外层从 j=1 开始：
//     i=4 (','), depth==0 -> 递归解析 「123」 得整数 123 并 add
//     j=5, i=6..15 经过内层 '[' 与 ']'，depth 升至 2 后逐级降回 0
//     i=16 (最外层 ']'), depth==0 -> 递归解析 「[456,[789]]」 并 add。
//
// 【复杂度分析】
// 时间复杂度：最坏 O(n^2)（嵌套极深时每层扫描与切片累计）；空间复杂度：O(n)，递归栈与子串空间。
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
	ans := &NestedInteger{}
	if s == "" || s == "[]" {
		return ans
	}
	// 非 '[' 开头表明是独立整数，解析后设置整数值返回
	if s[0] != '[' {
		v, _ := strconv.Atoi(s)
		ans.SetInteger(v)
		return ans
	}
	depth := 0
	for i, j := 1, 1; i < len(s); i++ {
		// 仅在顶层（depth == 0）遇到分隔逗号或最外层闭合位置时切分子串递归
		if depth == 0 && (s[i] == ',' || i == len(s)-1) {
			(*ans).Add(*deserialize(s[j:i]))
			j = i + 1
		// 根据遇到的方括号动态增减当前嵌套深度
		} else if s[i] == '[' {
			depth++
		} else if s[i] == ']' {
			depth--
		}
	}
	return ans
}