// ============================================================================
// 990. 等式方程的可满足性 - 方法一：并查集
// 【算法思路】
// 等式关系具有自反性、对称性与传递性，构成等价类，适合使用大小为 26 的并查集维护所有小写字母的连通关系。
// 先遍历所有 「==」 方程，将两端字母所在的集合合并；再遍历所有 「!=」 方程，若两端字母已在同一集合中，则存在逻辑矛盾，返回 false，否则返回 true。
// 【图示推演】
// 示例：equations = [「a==b」, 「b!=c」, 「c==a」]
//   第一轮处理 「==」：合并 (a, b) -> {a, b}；合并 (c, a) -> {a, b, c}
//   第二轮处理 「!=」：检查 b!=c -> find(b) == find(c)，发生矛盾
//   返回 false
// 【复杂度分析】
// 时间复杂度：O(n + C * alpha(C))，其中 n 为方程数，C = 26。空间复杂度：O(C)。
// ============================================================================

func equationsPossible(equations []string) bool {
	p := make([]int, 26)
	for i := 1; i < 26; i++ {
		p[i] = i
	}
	var find func(x int) int
	find = func(x int) int {
		// 带路径压缩的并查集查找函数
		if p[x] != x {
			p[x] = find(p[x])
		}
		return p[x]
	}
	for _, e := range equations {
		a, b := int(e[0]-'a'), int(e[3]-'a')
		// 合并所有等式两端的变量
		if e[1] == '=' {
			p[find(a)] = find(b)
		}
	}
	for _, e := range equations {
		a, b := int(e[0]-'a'), int(e[3]-'a')
		// 检查不等式两端是否连通，若连通则不可满足
		if e[1] == '!' && find(a) == find(b) {
			return false
		}
	}
	return true
}