// ============================================================================
// 3703. 移除K-平衡子字符串 - 方法一：栈
//
// 【算法思路】
// 1. 使用栈 stk 维护压缩后的字符序列，栈中每个元素为 (ch, count)，表示连续 count 个相同字符 ch。
// 2. 遍历字符串 s，若当前字符与栈顶字符相同则累加栈顶计数，否则新压入 (c, 1)。
// 3. 每当当前字符为 ')' 且栈中至少有两个分段时，检查栈顶是否恰好有 k 个 ')' 且其下方分段至少有 k 个 '('；若满足，则弹出栈顶 k 个 ')' 并将下方 '(' 的计数减去 k（若减为 0 则一并弹出）。最后将栈内剩余分段展开拼接即可。
//
// 【图示推演】
// 示例: s = 「(())」, k = 1
//   读 '(' -> stk=[['(', 1]]
//   读 '(' -> stk=[['(', 2]]
//   读 ')' -> stk=[['(', 2], [')', 1]] -> 触发消除 -> stk=[['(', 1]]
//   读 ')' -> stk=[['(', 1], [')', 1]] -> 触发消除 -> stk=[]
//   返回 「」
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多入栈和出栈一次。
// 空间复杂度：O(n)，栈最多存储 O(n) 个分段。
// ============================================================================

func removeSubstring(s string, k int) string {
	type pair struct {
		ch    byte
		count int
	}
	// 栈中保存 (字符, 连续出现次数) 的游程编码
	stk := make([]pair, 0)
	for i := 0; i < len(s); i++ {
		c := s[i]
		if len(stk) > 0 && stk[len(stk)-1].ch == c {
			stk[len(stk)-1].count++
		} else {
			stk = append(stk, pair{c, 1})
		}
		if c == ')' && len(stk) > 1 {
			top := &stk[len(stk)-1]
			prev := &stk[len(stk)-2]
			// 栈顶恰好有 k 个 ')' 且前一段至少有 k 个 '(' 时执行消除
			if top.count == k && prev.count >= k {
				stk = stk[:len(stk)-1]
				prev.count -= k
				if prev.count == 0 {
					stk = stk[:len(stk)-1]
				}
			}
		}
	}
	res := make([]byte, 0)
	// 将栈中剩余分段展开还原为结果字符串
	for _, p := range stk {
		for i := 0; i < p.count; i++ {
			res = append(res, p.ch)
		}
	}
	return string(res)
}
