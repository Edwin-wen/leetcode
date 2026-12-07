// ============================================================================
// 208. 实现 Trie (前缀树) - 方法一：26 叉前缀树
//
// 【题目描述】
// Trie（发音类似 "try"）或者说 前缀树 是一种树形数据结构，用于高效地存储和检索字符串数据集中的键。这一数据结构有相当多的应用情景，例如自动补全和拼写检查。
//
// 请你实现 Trie 类：
//
// - Trie() 初始化前缀树对象。
//
// - void insert(String word) 向前缀树中插入字符串 word 。
//
// - boolean search(String word) 如果字符串 word 在前缀树中，返回 true（即，在检索之前已经插入）；否则，返回 false 。
//
// - boolean startsWith(String prefix) 如果之前已经插入的字符串 word 的前缀之一为 prefix ，返回 true ；否则，返回 false 。
//
// 示例：
//
// 输入
// ["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
// [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
// 输出
// [null, null, true, false, true, null, true]
//
// 解释
// Trie trie = new Trie();
// trie.insert("apple");
// trie.search("apple"); // 返回 True
// trie.search("app"); // 返回 False
// trie.startsWith("app"); // 返回 True
// trie.insert("app");
// trie.search("app"); // 返回 True
//
// 提示：
//
// - 1 <= word.length, prefix.length <= 2000
//
// - word 和 prefix 仅由小写英文字母组成
//
// - insert、search 和 startsWith 调用次数 总计 不超过 3 * 10^4 次
//
// 【算法思路】
// 前缀树（字典树）按字符自顶向下逐层共享公共前缀，每个节点维护子节点映射（26 叉数组或哈希表）和单词结尾标记 isEnd。
// insert(word)：从根节点出发逐字符向下走，若对应子节点不存在则新建节点，最后将末尾节点的 isEnd 置为 true。
// searchPrefix(s)：沿字符路径向下查找，中途缺边则返回空；startsWith 只需路径存在即可，search 还要求终点节点 isEnd 为 true。
//
// 【图示推演】
// 依次执行 insert(「apple」)、search(「app」)、startsWith(「app」)：
//   root -a-> o -p-> o -p-> o(isEnd=F) -l-> o -e-> o(isEnd=T)
//   search(「app」)     -> 停在第 3 个 o，isEnd=F => 返回 false
//   startsWith(「app」) -> 停在第 3 个 o，节点存在 => 返回 true
//
// 【复杂度分析】
// 时间复杂度：初始化 O(1)；插入与查询操作均为 O(m)，其中 m 为单词或前缀长度。
// 空间复杂度：O(T · |Σ|)，T 为所有插入字符建出的树节点总数，|Σ| = 26 为字符集大小。
// ============================================================================

type Trie struct {
	children [26]*Trie
	isEnd    bool
}

func Constructor() Trie {
	return Trie{}
}

func (this *Trie) Insert(word string) {
	node := this
	for _, c := range word {
		idx := c - 'a'
		// 对应字符分支不存在时分配新节点
		if node.children[idx] == nil {
			node.children[idx] = &Trie{}
		}
		node = node.children[idx]
	}
	// 单词最后一个字符所在节点标记 isEnd = true
	node.isEnd = true
}

func (this *Trie) Search(word string) bool {
	node := this.SearchPrefix(word)
	// search 除路径存在外还要求末尾是完整单词结束位置
	return node != nil && node.isEnd
}

func (this *Trie) StartsWith(prefix string) bool {
	node := this.SearchPrefix(prefix)
	return node != nil
}

func (this *Trie) SearchPrefix(s string) *Trie {
	node := this
	for _, c := range s {
		idx := c - 'a'
		// 任意字符断链均表明树中没有该前缀
		if node.children[idx] == nil {
			return nil
		}
		node = node.children[idx]
	}
	return node
}

/**
 * Your Trie object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Insert(word);
 * param_2 := obj.Search(word);
 * param_3 := obj.StartsWith(prefix);
 */