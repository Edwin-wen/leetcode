// ============================================================================
// 745. 前缀和后缀搜索 - 方法一：预处理全前╱后缀对哈希表
//
// 【算法思路】
// 每个单词长度不超过 7，其所有「前缀 + 后缀」组合至多有 8 * 8 = 64 种。
// 初始化时按 words 下标 k 从小到大枚举每个单词 w 的所有前缀 a = w[0..i) 与后缀 b = w[j..n)，以 (a, b) 或拼接串 「a.b」 为键存入哈希表。
// 后出现的较大下标 k 会自然覆盖较小下标，因此调用 f(pref, suff) 时只需 O(1) 查表，缺失返回 -1。
//
// 【图示推演】
// words = [「apple」] (k = 0)
// 枚举前缀 「」, 「a」, 「ap」, ..., 「apple」 与后缀 「」, 「e」, 「le」, ..., 「apple」
// 写入 d[「a.e」] = 0, d[「ap.le」] = 0, ..., 若后续下标 k=2 也有 「a.e」 则覆盖为 2
// 查询 f(「a」, 「e」) -> 直接查 d[「a.e」] -> 返回最大下标
//
// 【复杂度分析】
// 时间复杂度：初始化 O(N * L^2)，单次查询 O(L)；空间复杂度 O(N * L^2)，其中 N 为单词数，L <= 7 为最大词长。
// ============================================================================

type WordFilter struct {
	d map[string]int
}

func Constructor(words []string) WordFilter {
	d := map[string]int{}
	for k, w := range words {
		n := len(w)
		// 穷举当前单词的所有前缀切片 w[:i]
		for i := 0; i <= n; i++ {
			a := w[:i]
			// 穷举所有后缀切片 w[j:]，组合成 「a.b」 存入哈希表
			for j := 0; j <= n; j++ {
				b := w[j:]
				// 按索引升序覆盖赋值，保证表内始终保留最大下标
				d[a+"."+b] = k
			}
		}
	}
	return WordFilter{d}
}

func (this *WordFilter) F(pref string, suff string) int {
	// O(1) 拼接查询 「pref.suff」，命中返回下标
	if v, ok := this.d[pref+"."+suff]; ok {
		return v
	}
	return -1
}

/**
 * Your WordFilter object will be instantiated and called as such:
 * obj := Constructor(words);
 * param_1 := obj.F(pref,suff);
 */