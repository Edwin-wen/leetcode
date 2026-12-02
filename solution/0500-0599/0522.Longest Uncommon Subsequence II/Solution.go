// ============================================================================
// 522. 最长特殊序列 II - 方法一：枚举 + 双指针判断子序列
//
// 【算法思路】
// 若某个字符串 s 的一个子序列是「独有」的，那么 s 本身也必然是独有的（因为若 s 是另一串 t 的子序列，则 s 的所有子序列也都是 t 的子序列）。
// 因此最长特殊序列的候选只可能是 strs 中的某个完整字符串；枚举每个串 strs[i]，用双指针检验它是否为任意其他串 strs[j] (j != i) 的子序列。
// 若 strs[i] 不是任何其他串的子序列，则其长度为合法特殊序列长度，取最大值；若全部串都不是独有的，返回 -1。
//
// 【图示推演】
// 示例：strs = [「aba」, 「cdc」, 「eae」]
// i=0 (「aba」): check(「aba」,「cdc」)=false, check(「aba」,「eae」)=false -> 独有，ans = max(-1, 3) = 3
// i=1 (「cdc」): check(「cdc」,「aba」)=false, check(「cdc」,「eae」)=false -> 独有，ans = max(3, 3) = 3
// i=2 (「eae」): check(「eae」,「aba」)=false, check(「eae」,「cdc」)=false -> 独有，ans = 3，最终返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * m)，其中 n 为字符串数组长度，m 为字符串平均长度，两重循环枚举串对并双指针线性判定。
// - 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================

func findLUSlength(strs []string) int {
	// ans 初始化为 -1，记录最长特殊序列长度
	ans := -1
	// 双指针检查 s 是否为 t 的子序列
	check := func(s, t string) bool {
		m, n := len(s), len(t)
		i := 0
		for j := 0; i < m && j < n; j++ {
			if s[i] == t[j] {
				i++
			}
		}
		return i == m
	}
	// 枚举每个字符串 s，初始候选长度为 len(s)
	for i, s := range strs {
		x := len(s)
		for j, t := range strs {
			// 若 s 是另一字符串 t 的子序列，则淘汰该候选并提前结束内层检查
			if i != j && check(s, t) {
				x = -1
				break
			}
		}
		// 更新最大特殊序列长度
		ans = max(ans, x)
	}
	return ans
}