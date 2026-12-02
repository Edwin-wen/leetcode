// ============================================================================
// 527. 单词缩写 - 方法一：按长度与尾字母分组 + 字典树计数
//
// 【算法思路】
// 两个单词的初始缩写要想发生冲突，它们的总长度 m 和最后一个字母必须完全相同（因为相同前缀之后紧接「省略长度 + 尾字母」）。
// 因此按 (m, 尾字母) 将所有单词分组，为每组单独建立一棵字典树 Trie；插入单词时沿路径累加每个节点的经过计数 cnt。
// 查询单词 w 的最短唯一前缀时，从根向下走到首个 cnt == 1 的节点即说明该前缀在同组内唯一；若缩写长度 cnt + 2 < m（中间至少省去 2 个字符，数字至少占 1 位），生成缩写，否则保留原单词。
//
// 【图示推演】
// 示例同组单词（m=8, 尾字母=「l」）：「internal」, 「interval」
// 插入后 Trie 路径：i(2)->n(2)->t(2)->e(2)->r(2)─┬─n(1)->a(1)->l(1)
//                                                └─v(1)->a(1)->l(1)
// 「internal」在第 6 步 n 处 cnt==1，cnt=6，判断 6+2 >= 8（不更短）-> 保留 「internal」
// 同理若同组为 「internet」(m=8,t) 独享首字母 i(cnt==1)，cnt=1 且 1+2<8 -> 缩写 「i6t」
//
// 【复杂度分析】
// - 时间复杂度：O(L)，其中 L 为所有单词长度之和，每个单词在所属字典树中插入和查询各走一遍。
// - 空间复杂度：O(L)，所有分组字典树的节点总数与总字符数成正比。
// ============================================================================

type Trie struct {
	children [26]*Trie
	cnt      int
}

func (t *Trie) insert(w string) {
	node := t
	// 将单词插入字典树，并记录经过各前缀节点的单词数 cnt
	for _, c := range w {
		idx := c - 'a'
		if node.children[idx] == nil {
			node.children[idx] = &Trie{}
		}
		node = node.children[idx]
		node.cnt++
	}
}

func (t *Trie) search(w string) int {
	node := t
	ans := 0
	// 查找首个 cnt == 1 的前缀深度作为最短可区分前缀长度
	for _, c := range w {
		ans++
		idx := c - 'a'
		node = node.children[idx]
		if node.cnt == 1 {
			return ans
		}
	}
	return len(w)
}

func wordsAbbreviation(words []string) (ans []string) {
	tries := make(map[[2]int]*Trie)
	for _, w := range words {
		// 按长度与尾字母分组构建独立字典树
		key := [2]int{len(w), int(w[len(w)-1] - 'a')}
		_, exists := tries[key]
		if !exists {
			tries[key] = &Trie{}
		}
		tries[key].insert(w)
	}

	for _, w := range words {
		m := len(w)
		key := [2]int{m, int(w[m-1] - 'a')}
		cnt := tries[key].search(w)
		// 若 cnt + 2 >= m 说明缩写无法严格变短，保留原词，否则拼接缩写
		if cnt+2 >= m {
			ans = append(ans, w)
		} else {
			abbr := w[:cnt] + fmt.Sprintf("%d", m-cnt-1) + w[m-1:]
			ans = append(ans, abbr)
		}
	}
	return
}