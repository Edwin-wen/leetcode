// ============================================================================
// 1209. 删除字符串中的所有相邻重复项 II - 方法一：栈（字符 + 连续计数）
// 【算法思路】
// 1. 维护一个栈，栈中每个元素记录 (字符, 当前连续出现次数)。遍历字符串 s，若当前字符与栈顶字符相同，则将栈顶计数加 1 并对 k 取模；若归零则弹出栈顶完成一次 k 倍消除。
// 2. 若栈为空或栈顶字符不同，则将 (c, 1) 入栈；遍历结束后按栈中顺序展开剩余字符与次数即得答案。
// 【图示推演】
// s = 「deeedbbcccbdaa」, k = 3
// 读入 d, eee -> e 满 3 弹出 -> stk=[(d,1)]
// 读入 d -> 合并为 (d,2); 读入 bb, ccc(弹出), b -> b 满 3 弹出 -> stk=[(d,2)]
// 读入 d -> d 满 3 弹出 -> 读入 aa -> stk=[(a,2)] -> 结果 「aa」
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多入栈出栈一次；空间复杂度：O(n)。
// ============================================================================

func removeDuplicates(s string, k int) string {
	stk := []pair{}
	for _, c := range s {
		if len(stk) > 0 && stk[len(stk)-1].c == c {
			// 栈顶字符相同时累加计数并对 k 取模
			stk[len(stk)-1].v = (stk[len(stk)-1].v + 1) % k
			if stk[len(stk)-1].v == 0 {
				// 计数归零说明凑满 k 个相邻重复项，弹出栈顶
				stk = stk[:len(stk)-1]
			}
		} else {
			stk = append(stk, pair{c, 1})
		}
	}
	ans := []rune{}
	for _, e := range stk {
		// 展开栈中剩余的 (字符, 次数) 构造结果
		for i := 0; i < e.v; i++ {
			ans = append(ans, e.c)
		}
	}
	return string(ans)
}

type pair struct {
	c rune
	v int
}