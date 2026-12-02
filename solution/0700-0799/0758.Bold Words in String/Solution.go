// ============================================================================
// 758. 字符串中的加粗单词 - 方法一：前缀树 + 区间合并
// 【算法思路】
// 首先将关键词列表 words 中的所有单词插入前缀树（Trie）。随后枚举字符串 s 的每个起始下标 i，沿前缀树向后匹配，每当到达单词结尾节点 isEnd 时，记录一个待加粗的闭区间 [i, j]。
// 由于生成的区间天然按左端点 i 升序排列，一次线性扫描即可合并所有重叠或相邻（ed + 1 >= a）的区间。最后按合并后的不相交区间列表重建字符串，在每个区间前后包裹 「<b>」 和 「</b>」 标签。
// 【图示推演】
// 以 words = [「ab」, 「bc」], s = 「aabcd」 为例：
//   1. 前缀树匹配得到区间：[1, 2] (「ab」), [2, 3] (「bc」)
//   2. 区间合并：2 + 1 >= 2，合并为 [1, 3]
//   3. 重建字符串：「a」 + 「<b>」 + 「abc」 + 「</b>」 + 「d」 = 「a<b>abc</b>d」。
// 【复杂度分析】
// 时间复杂度：O(L + n * maxLen)，其中 L 为 words 总字符数，n 为 s 长度，maxLen 为最长关键词长度。
// 空间复杂度：O(L + n * maxLen)，用于存储前缀树节点与匹配出的区间列表。
// ============================================================================

type Trie struct {
	children [128]*Trie
	isEnd    bool
}

func newTrie() *Trie {
	return &Trie{}
}

func (this *Trie) insert(word string) {
	node := this
	for _, c := range word {
		if node.children[c] == nil {
			node.children[c] = newTrie()
		}
		node = node.children[c]
	}
	node.isEnd = true
}

func boldWords(words []string, s string) string {
	trie := newTrie()
	// 构建关键词前缀树
	for _, w := range words {
		trie.insert(w)
	}
	n := len(s)
	var pairs [][]int
	for i := range s {
		node := trie
		for j := i; j < n; j++ {
			if node.children[s[j]] == nil {
				break
			}
			node = node.children[s[j]]
			// 沿前缀树匹配到词尾，收集待加粗区间 [i, j]
			if node.isEnd {
				pairs = append(pairs, []int{i, j})
			}
		}
	}
	if len(pairs) == 0 {
		return s
	}
	var t [][]int
	st, ed := pairs[0][0], pairs[0][1]
	for i := 1; i < len(pairs); i++ {
		a, b := pairs[i][0], pairs[i][1]
		// 若当前区间与上一段不相邻则封段，否则扩展右端点
		if ed+1 < a {
			t = append(t, []int{st, ed})
			st, ed = a, b
		} else {
			ed = max(ed, b)
		}
	}
	t = append(t, []int{st, ed})
	var ans strings.Builder
	i, j := 0, 0
	for i < n {
		if j == len(t) {
			ans.WriteString(s[i:])
			break
		}
		st, ed = t[j][0], t[j][1]
		if i < st {
			ans.WriteString(s[i:st])
		}
		// 对合并后的每个区间包裹 <b> 和 </b> 标签
		ans.WriteString("<b>")
		ans.WriteString(s[st : ed+1])
		ans.WriteString("</b>")
		i = ed + 1
		j++
	}
	return ans.String()
}