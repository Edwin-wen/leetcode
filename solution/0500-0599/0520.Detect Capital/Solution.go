// ============================================================================
// 520. 检测大写字母 - 方法一：统计大写字母个数
//
// 【算法思路】
// 统计字符串 word 中大写字母的个数 cnt。合法的大小写形式有且仅有三种情况：
// 1）cnt == 0（全小写）；2）cnt == len(word)（全大写）；3）cnt == 1 且 word[0] 为大写（仅首字母大写）。满足其一即返回 true。
//
// 【图示推演】
// 「USA」：cnt = 3 == len(3) -> true
// 「leetcode」：cnt = 0 -> true
// 「Google」：cnt = 1 且 word[0]=='G' 大写 -> true
// 「FlaG」：cnt = 2，既非 0 也非 4 且非 1 -> false
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)。
// ============================================================================

func detectCapitalUse(word string) bool {
	cnt := 0
	// 遍历字符统计大写字母数目
	for _, c := range word {
		if unicode.IsUpper(c) {
			cnt++
		}
	}
	// 判断是否属于三种合法的大小写模式之一
	return cnt == 0 || cnt == len(word) || (cnt == 1 && unicode.IsUpper(rune(word[0])))
}