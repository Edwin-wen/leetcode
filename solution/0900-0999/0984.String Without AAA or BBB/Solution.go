// ============================================================================
// 984. 不含 AAA 或 BBB 的字符串 - 方法一：贪心 + 构造
// 【算法思路】
// 为了避免出现连续三个相同字母，应优先消耗剩余数量更多的字母，并用另一个字母将其隔开。
// 当 a 和 b 均大于 0 时循环构造：若 a > b 则拼接 「aab」；若 a < b 则拼接 「bba」；若 a == b 则拼接 「ab」。循环结束后将剩余的单种字母直接追加到末尾。
// 【图示推演】
// 示例：a = 4, b = 1
//   初始：a=4, b=1 -> a > b，拼接 「aab」，剩余 a=2, b=0
//   循环结束（b == 0），追加剩余 2 个 「a」 -> 「aabaa」
//   验证：不含 「aaa」 或 「bbb」，且恰好 4 个 a、1 个 b
// 【复杂度分析】
// 时间复杂度：O(a + b)，每次循环至少消耗两个字符。空间复杂度：O(1)（不计返回字符串空间）。
// ============================================================================

func strWithout3a3b(a int, b int) string {
	var ans strings.Builder
	for a > 0 && b > 0 {
		// a 更多时拼接 aab 以加速消耗 a
		if a > b {
			ans.WriteString("aab")
			a -= 2
			b -= 1
		// b 更多时拼接 bba 以加速消耗 b
		} else if a < b {
			ans.WriteString("bba")
			a -= 1
			b -= 2
		// a 与 b 相等时拼接 ab 保持平衡
		} else {
			ans.WriteString("ab")
			a--
			b--
		}
	}
	// 将剩余未用完的字母追加到结果末尾
	if a > 0 {
		ans.WriteString(strings.Repeat("a", a))
	}
	if b > 0 {
		ans.WriteString(strings.Repeat("b", b))
	}
	return ans.String()
}