// ============================================================================
// 820. 单词的压缩编码 - 方法二：前缀树（按长度降序边插边算）
// 【算法思路】
// 先将所有单词按长度从大到小排序，确保更长的单词一定先于它的任何真后缀被插入倒序字典树中。
// 每次将单词倒序插入字典树时，判断是否新建了节点：若整条路径的所有节点均已存在，说明当前单词是某个已插入更长单词的后缀，贡献为 0；否则说明它未被覆盖，需新增长度 len(w) + 1。
// 该方法在插入阶段直接累加答案，无需二次 DFS 遍历。
// 【图示推演】
// 示例：words = [「me」, 「time」, 「bell」] -> 按长度降序: [「time」, 「bell」, 「me」]
//   1. 倒序插「emit」: 新建节点 -> 贡献 4 + 1 = 5
//   2. 倒序插「lleb」: 新建节点 -> 贡献 4 + 1 = 5
//   3. 倒序插「em」  : 路径已全存在(pref=true) -> 贡献 0
//   累计总长度 = 5 + 5 + 0 = 10
// 【复杂度分析】
// 时间复杂度：O(n log n + sum(len(w)))，排序耗时 O(n log n)，建树耗时 O(sum(len(w)))。
// 空间复杂度：O(sum(len(w)) * 26)，用于存储字典树节点。
// ============================================================================

type Trie struct {
	children [26]*Trie
}

func newTrie() *Trie {
	return &Trie{}
}

func (this *Trie) insert(w string) int {
	node := this
	pref := true
	for i := len(w) - 1; i >= 0; i-- {
		idx := w[i] - 'a'
		// 只要路径上新建过节点，pref 置为 false，表示需新增编码段
		if node.children[idx] == nil {
			pref = false
			node.children[idx] = newTrie()
		}
		node = node.children[idx]
	}
	if pref {
		return 0
	// 倒序插入未产生新节点说明已被更长单词覆盖，返回 0
	}
	return len(w) + 1
}

func minimumLengthEncoding(words []string) int {
	// 先按单词长度降序排序后再依次倒序插树
	sort.Slice(words, func(i, j int) bool { return len(words[i]) > len(words[j]) })
	trie := newTrie()
	ans := 0
	for _, w := range words {
		ans += trie.insert(w)
	}
	return ans
}