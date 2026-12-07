// ============================================================================
// 2185. 统计包含给定前缀的字符串 - 方法二：前缀树
// 【题目描述】
// 给你一个字符串数组 words 和一个字符串 pref 。
//
// 返回 words 中以 pref 作为 前缀 的字符串的数目。
//
// 字符串 s 的 前缀 就是 s 的任一前导连续字符串。
//
// 示例 1：
//
// 输入：words = ["pay","attention","practice","attend"], pref = "at"
// 输出：2
// 解释：以 "at" 作为前缀的字符串有两个，分别是："attention" 和 "attend" 。
//
// 示例 2：
//
// 输入：words = ["leetcode","win","loops","success"], pref = "code"
// 输出：0
// 解释：不存在以 "code" 作为前缀的字符串。
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length, pref.length <= 100
//
// - words[i] 和 pref 由小写英文字母组成
//
// 【算法思路】
// 构建一棵 26 叉前缀树（Trie），每个节点维护子节点数组 children 和经过该节点的单词计数 cnt。
// 将 words 中所有单词依次插入前缀树，沿路径将每个节点的 cnt 加 1；最后在前缀树中沿 pref 向下查找，若中途节点缺失则返回 0，否则返回终点的 cnt。
// 【图示推演】
// 以 words = [「pay」, 「attention」, 「attend」], pref = 「at」 为例：
// 插入后路径计数：root -> a(cnt=2) -> t(cnt=2) -> t(cnt=2) -> ...
//                root -> p(cnt=1) -> a(cnt=1) -> y(cnt=1)
// 查询 pref = 「at」：root -> a -> t，到达节点 t，返回 cnt = 2
// 【复杂度分析】
// 时间复杂度：O(L + m)，其中 L 为 words 中所有字符串长度之和，m 为 pref 长度。
// 空间复杂度：O(L * |Σ|)，其中 |Σ| = 26。
// ============================================================================

type Trie struct {
	children [26]*Trie
	cnt      int
}

func newTrie() *Trie {
	return &Trie{}
}

func (this *Trie) insert(w string) {
	node := this
	for _, c := range w {
		c -= 'a'
		// 对应字符子节点为空时创建新节点
		if node.children[c] == nil {
			node.children[c] = newTrie()
		}
		node = node.children[c]
		// 更新当前前缀节点包含的单词计数
		node.cnt++
	}
}

func (this *Trie) search(pref string) int {
	node := this
	for _, c := range pref {
		c -= 'a'
		// 若前缀路径中途缺失，直接返回 0
		if node.children[c] == nil {
			return 0
		}
		node = node.children[c]
	}
	return node.cnt
}

func prefixCount(words []string, pref string) int {
	tree := newTrie()
	for _, w := range words {
		// 将所有单词插入前缀树后查询 pref 的计数
		tree.insert(w)
	}
	return tree.search(pref)
}