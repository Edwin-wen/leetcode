// ============================================================================
// 648. 单词替换 - 方法一：前缀树（Trie）
//
// 【算法思路】
// 为了快速为每个衍生词匹配词典中最短的词根前缀，将 dictionary 中的全部词根插入一棵 26 叉前缀树 Trie 中，并在每个词根的结尾节点标记 isEnd = true。
// 随后将句子 sentence 按空格拆分为若干单词，对每个单词 w 从前缀树根节点出发逐字符向下匹配：
// 1) 若中途某字符对应的子节点为空，说明不存在任何词根前缀，直接返回原词 w；
// 2) 若走到某节点时发现 isEnd == true，由于是按前缀长度由短到长推进，当前遇到的必然是最短词根，立即截断并返回该前缀。
// 3) 若整个单词遍历完均未遇到 isEnd，返回原词 w。
//
// 【图示推演】
// 示例：dictionary = [「cat」, 「bat」, 「rat」], sentence = 「the cattle was rattled by the battery」
// Trie 树分支：root -c-> a -> t(end), root -b-> a -> t(end), root -r-> a -> t(end)
// 检索 「cattle」: c -> a -> t(end=true) 立即命中，替换为 「cat」
// 检索 「the」   : t 子节点不存在，直接保留原词 「the」
// 最终拼接得到：「the cat was rat by the bat」
//
// 【复杂度分析】
// - 时间复杂度：O(D + S)，其中 D 为词典中所有词根的总长度，S 为句子长度；建树与检索均只需线性扫描字符。
// - 空间复杂度：O(D + S)，前缀树最多包含 O(D) 个节点，拆分与拼接句子消耗 O(S) 空间。
// ============================================================================

type Trie struct {
	children [26]*Trie
	isEnd    bool
}

// 向 Trie 树插入词根并在结尾处标记 isEnd
func (t *Trie) insert(w string) {
	node := t
	for _, c := range w {
		idx := c - 'a'
		if node.children[idx] == nil {
			node.children[idx] = &Trie{}
		}
		node = node.children[idx]
	}
	node.isEnd = true
}

// 在 Trie 中搜索单词的最短词根前缀
func (t *Trie) search(w string) string {
	node := t
	for i, c := range w {
		idx := c - 'a'
		if node.children[idx] == nil {
			return w
		}
		node = node.children[idx]
		// 自顶向下首次命中 isEnd 时即为最短词根
		if node.isEnd {
			return w[:i+1]
		}
	}
	return w
}

func replaceWords(dictionary []string, sentence string) string {
	trie := &Trie{}
	for _, w := range dictionary {
		trie.insert(w)
	}

	words := strings.Split(sentence, " ")
	// 按空格切分句子后逐个单词替换为最短词根
	for i, w := range words {
		words[i] = trie.search(w)
	}
	return strings.Join(words, " ")
}
