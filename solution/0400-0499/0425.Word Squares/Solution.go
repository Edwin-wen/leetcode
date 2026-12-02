// ============================================================================
// 425. 单词方块 - 方法一：前缀树 + DFS 回溯
//
// 【算法思路】
// 在长度为 L 的单词方块中，第 idx 行单词的前 idx 个字符，必须与已选前 idx 行单词各自的第 idx 列字符完全一致。
// 先将所有单词插入前缀树（Trie），并在每个前缀树节点记录经过该节点的所有单词下标列表 v，从而 O(idx) 查出全部候选单词。
// 枚举首行单词后进行 DFS：每次根据当前已选行 t 的第 idx = t.length 列拼接出目标前缀 pref，从 Trie 中取出所有匹配下标并回溯填充下一行，当 t.length == L 时收集解。
//
// 【图示推演】
// 以 words = [「ball」, 「area」, 「lead」, 「lady」] 为例（L = 4）：
//   已选第 0 行: t = [「ball」]
//   第 1 行前缀为第 0 行第 1 列 -> pref = 「a」 -> Trie 查出「area」
//   已选前 2 行: t = [「ball」, 「area」]
//   第 2 行前缀为各行第 2 列 -> pref = 「l」+「e」=「le」 -> Trie 查出「lead」
//   第 3 行前缀为各行第 3 列 -> pref = 「l」+「a」+「d」=「lad」 -> Trie 查出「lady」-> 收解
//
// 【复杂度分析】
// 时间复杂度：构建 Trie 为 O(N * L)，DFS 最坏情况受前缀剪枝约束，远小于 O(N^L * L)，其中 N <= 1000、L <= 4。
// 空间复杂度：O(N * L^2)，Trie 节点及每个节点保存的候选下标列表。
// ============================================================================

type Trie struct {
	children [26]*Trie
	v        []int
}

func newTrie() *Trie {
	return &Trie{}
}
func (this *Trie) insert(word string, i int) {
	node := this
	for _, c := range word {
		c -= 'a'
		if node.children[c] == nil {
			node.children[c] = newTrie()
		}
		node = node.children[c]
		// 沿途在每个前缀节点登记当前单词下标，方便按前缀批量检索候选集
		node.v = append(node.v, i)
	}
}
func (this *Trie) search(word string) []int {
	node := this
	for _, c := range word {
		c -= 'a'
		if node.children[c] == nil {
			return []int{}
		}
		node = node.children[c]
	}
	return node.v
}

func wordSquares(words []string) [][]string {
	trie := newTrie()
	for i, w := range words {
		trie.insert(w, i)
	}
	ans := [][]string{}
	var dfs func([]string)
	dfs = func(t []string) {
		if len(t) == len(words[0]) {
			cp := make([]string, len(t))
			copy(cp, t)
			ans = append(ans, cp)
			return
		// 已填行数等于单词长度时复制并记录一个合法单词方块
		}
		idx := len(t)
		pref := []byte{}
		// 提取已选各行在第 idx 列的字符组成下一行的必选前缀
		for _, v := range t {
			pref = append(pref, v[idx])
		}
		indexes := trie.search(string(pref))
		// 从前缀树获取满足前缀的全部单词下标并继续深搜回溯
		for _, i := range indexes {
			t = append(t, words[i])
			dfs(t)
			t = t[:len(t)-1]
		}
	}
	for _, w := range words {
		dfs([]string{w})
	}
	return ans
}