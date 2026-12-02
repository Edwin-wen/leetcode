// ============================================================================
// 1165. 单行键盘 - 方法一：哈希表或数组
// 【算法思路】
// 预处理 keyboard，用长度为 26 的数组（或哈希表）pos 记录每个小写字母在单行键盘上的下标位置。
// 初始化手指位置 i = 0，依次遍历 word 中每个字符 c，查表得目标下标 j = pos[c]，累加移动距离 |i - j| 并更新 i = j。
// 【图示推演】
// 以 keyboard = 「abcdefghijklmnopqrstuvwxyz」, word = 「cba」为例：
//   初始 i = 0, ans = 0
//   输入 'c'(j=2): ans += |0-2| = 2, i = 2
//   输入 'b'(j=1): ans += |2-1| = 3, i = 1
//   输入 'a'(j=0): ans += |1-0| = 4, i = 0 -> 返回 4。
// 【复杂度分析】
// 时间复杂度：O(n + C)，n 为 word 长度，C = 26；空间复杂度：O(C)。
// ============================================================================

func calculateTime(keyboard string, word string) (ans int) {
	pos := [26]int{}
	for i, c := range keyboard {
		// 建立字母到键盘下标的映射数组
		pos[c-'a'] = i
	}
	i := 0
	for _, c := range word {
		j := pos[c-'a']
		// 累加本次按键的移动距离 |i - j|
		ans += abs(i - j)
		// 更新手指当前位置
		i = j
	}
	return
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}