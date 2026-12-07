// ============================================================================
// 140. 单词拆分 II - 方法一：前缀树 + DFS
//
// 【题目描述】
// 给定一个字符串 s 和一个字符串字典 wordDict ，在字符串 s 中增加空格来构建一个句子，使得句子中所有的单词都在词典中。以任意顺序 返回所有这些可能的句子。
//
// 注意：词典中的同一个单词可能在分段中被重复使用多次。
//
// 示例 1：
//
// 输入:s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
// 输出:["cats and dog","cat sand dog"]
//
// 示例 2：
//
// 输入:s = "pineapplepenapple", wordDict = ["apple","pen","applepen","pine","pineapple"]
// 输出:["pine apple pen apple","pineapple pen apple","pine applepen apple"]
// 解释: 注意你可以重复使用字典中的单词。
//
// 示例 3：
//
// 输入:s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
// 输出:[]
//
// 提示：
//
// - 1 <= s.length <= 20
//
// - 1 <= wordDict.length <= 1000
//
// - 1 <= wordDict[i].length <= 10
//
// - s 和 wordDict[i] 仅有小写英文字母组成
//
// - wordDict 中所有字符串都 不同
//
// 【算法思路】
// 要求构造出所有合法的单词拆分句子。先将 wordDict 中的全部词插入前缀树（Trie），用于高效判断任意前缀 s[:i] 是否为字典单词。
// 定义 dfs(s) 返回剩余字符串 s 的所有合法拆词列表（每个元素为单词序列）：当 s 为空时返回 [[]]，表示找到一种完整拆分终点。
// 递归过程中枚举当前切分长度 i (1 <= i <= len(s))：若 s[:i] 在 Trie 中成词，则递归求解 dfs(s[i:])，将 s[:i] 拼在每个子结果的头部后收集，最终把所有单词序列用空格拼成句子返回。
//
// 【图示推演】
// 示例：s = 「catsanddog」, wordDict = [「cat」, 「cats」, 「and」, 「sand」, 「dog」]
// dfs(「catsanddog」):
//   ├─ 前缀「cat」成词 -> dfs(「sanddog」) -> 「sand」-> dfs(「dog」) -> 「dog」
//   │                                     得 [「cat」, 「sand」, 「dog」]
//   └─ 前缀「cats」成词 -> dfs(「anddog」) -> 「and」-> dfs(「dog」) -> 「dog」
//                                         得 [「cats」, 「and」, 「dog」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n + L)，最坏情况下每个位置均可切分共有 O(2^n) 个结果序列，构造和拼接每个序列耗时 O(n)，L 为字典总字符数。
// - 空间复杂度：O(n * 2^n + L)，Trie 树占用 O(L * 26)，递归返回及保存全部句子占用 O(n * 2^n)。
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
		c -= 'a'
		if node.children[c] == nil {
			node.children[c] = newTrie()
		}
		node = node.children[c]
	}
	node.isEnd = true
}
// 在 Trie 中检索完整单词 s[:i] 是否存在
func (this *Trie) search(word string) bool {
	node := this
	for _, c := range word {
		c -= 'a'
		if node.children[c] == nil {
			return false
		}
		node = node.children[c]
	}
	return node.isEnd
}

func wordBreak(s string, wordDict []string) []string {
	trie := newTrie()
	for _, w := range wordDict {
		trie.insert(w)
	}
	var dfs func(string) [][]string
	dfs = func(s string) [][]string {
		res := [][]string{}
		if len(s) == 0 {
			res = append(res, []string{})
			return res
		}
		for i := 1; i <= len(s); i++ {
			// 若前缀 s[:i] 成词，则递归拆分后缀 s[i:] 并把当前词前置拼接
			if trie.search(s[:i]) {
				for _, v := range dfs(s[i:]) {
					v = append([]string{s[:i]}, v...)
					res = append(res, v)
				}
			}
		}
		return res
	}
	res := dfs(s)
	ans := []string{}
	// 将每个拆分出的单词切片用空格连成句子
	for _, v := range res {
		ans = append(ans, strings.Join(v, " "))
	}
	return ans
}