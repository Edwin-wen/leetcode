// ============================================================================
// 1065. 字符串的索引对 - 方法二：前缀树（Trie）匹配
//
// 【题目描述】
// 给出 字符串 text 和 字符串列表 words, 返回所有的索引对 [i, j] 使得子字符串 text[i]...text[j]（包括 i 和 j）属于字符串列表 words。
//
// 按顺序返回索引对 [i, j]（即，按它们的第一个坐标进行排序，如果相同，则按它们的第二个坐标对它们进行排序）。
//
// 示例 1:
//
// 输入: text = "thestoryofleetcodeandme", words = ["story","fleet","leetcode"]
// 输出: [[3,7],[9,13],[10,17]]
//
// 示例 2:
//
// 输入: text = "ababa", words = ["aba","ab"]
// 输出: [[0,1],[0,2],[2,3],[2,4]]
// 解释:
// 注意，返回的配对可以有交叉，比如，"aba" 既在 [0,2] 中也在 [2,4] 中
//
// 提示:
//
// - 1 <= text.length <= 100
//
// - 1 <= words.length <= 20
//
// - 1 <= words[i].length <= 50
//
// - text 和 words[i] 都只包含小写字母。
//
// - 保证 words 中的字符串无重复。
//
// 【算法思路】
// 将所有目标单词插入同一棵前缀树 Trie，并在单词结尾节点标记 isEnd = true。
// 外层按序枚举子串左端点 i，内层从 Trie 根节点出发随 j 向右逐字符转移：一旦当前字符在树中没有对应子节点，即可提前 break 终止该左端点的后续匹配；若途经 isEnd 为真的节点，则将 [i, j] 加入答案。
//
// 【图示推演】
// words = [「aba」, 「ab」] -> Trie 路径: root -a-> n1 -b-> n2(end) -a-> n3(end)
// text = 「ababa」:
//   i=0: j=0('a')->n1, j=1('b')->n2(end)->记[0,1], j=2('a')->n3(end)->记[0,2], j=3('b')失配break
//   i=1: j=1('b') 根节点无 'b' 立即 break
//   i=2: 类似 i=0，依次命中 [2,3] 与 [2,4]
//
// 【复杂度分析】
// 时间复杂度：O(W * L + n * min(n, maxL))，建树后每个起点至多走最大单词长度步；空间复杂度：O(W * L * 26)。
// ============================================================================

type Trie struct {
	children [26]*Trie
	isEnd    bool
}

func newTrie() *Trie {
	return &Trie{}
}

func (this *Trie) insert(word string) {
	node := this
	for _, c := range word {
		idx := int(c - 'a')
		// 若当前字符分支为空则创建新节点
		if node.children[idx] == nil {
			node.children[idx] = newTrie()
		}
		node = node.children[idx]
	}
	node.isEnd = true
}

func indexPairs(text string, words []string) [][]int {
	trie := newTrie()
	// 构建包含全部目标单词的前缀树
	for _, w := range words {
		trie.insert(w)
	}
	n := len(text)
	var ans [][]int
	for i := range text {
		node := trie
		for j := i; j < n; j++ {
			idx := int(text[j] - 'a')
			// 前缀树路径中断时立即跳出内层循环实现剪枝
			if node.children[idx] == nil {
				break
			}
			node = node.children[idx]
			// 当前节点是某单词结尾，记录索引对 [i, j]
			if node.isEnd {
				ans = append(ans, []int{i, j})
			}
		}
	}
	return ans
}
