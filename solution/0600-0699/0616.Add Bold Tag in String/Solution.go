// ============================================================================
// 616. 给字符串添加加粗标签 - 方法一：前缀树 + 区间合并
//
// 【题目描述】
// 给定字符串 s 和字符串数组 words。
//
// 对于 s 内部的子字符串，若其存在于 words 数组中， 则通过添加闭合的粗体标签 <b> 和 </b> 进行加粗标记。
//
// - 如果两个这样的子字符串重叠，你应该仅使用一对闭合的粗体标签将它们包围起来。
//
// - 如果被粗体标签包围的两个子字符串是连续的，你应该将它们合并。
//
// 返回添加加粗标签后的字符串 s 。
//
// 示例 1：
//
// 输入： s = "abcxyz123", words = ["abc","123"]
// 输出："<b>abc</b>xyz<b>123</b>"
// 解释：两个单词字符串是 s 的子字符串，如下所示: "abcxyz123"。
// 我们在每个子字符串之前添加<b>，在每个子字符串之后添加</b>。
//
// 示例 2：
//
// 输入：s = "aaabbb", words = ["aa","b"]
// 输出："<b>aaabbb</b>"
// 解释：
// "aa"作为子字符串出现了两次: "aaabbb" 和 "aaabbb"。
// "b"作为子字符串出现了三次: "aaabbb"、"aaabbb" 和 "aaabbb"。
// 我们在每个子字符串之前添加<b>，在每个子字符串之后添加</b>: "<b>a<b>a</b>a</b><b>b</b><b>b</b><b>b</b>"。
// 由于前两个<b>重叠，把它们合并得到: "<b>aaa</b><b>b</b><b>b</b><b>b</b>"。
// 由于现在这四个<b>是连续的，把它们合并得到: "<b>aaabbb</b>"。
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - 0 <= words.length <= 100
//
// - 1 <= words[i].length <= 1000
//
// - s 和 words[i] 由英文字母和数字组成
//
// - words 中的所有值 互不相同
//
// 注：此题与「758 - 字符串中的加粗单词」相同 - https://leetcode.cn/problems/bold-words-in-string
//
// 【算法思路】
// 将 words 中所有单词插入字典树（Trie），然后枚举 s 的每个起始下标 i，沿 Trie 向右匹配找出所有存在的单词结束位置 j，得到所有匹配闭区间 [i, j]。
// 按起始位置自然有序后合并重叠或紧邻（ed + 1 >= a）的区间，最后顺序扫描合并后的区间列表，将加粗部分用 <b>...</b> 包裹并与原未加粗片段拼接。
//
// 【图示推演】
// s = 「aaabbb」, words = [「aa」, 「b」]
//   Trie 匹配区间: [0,1], [1,2], [3,3], [4,4], [5,5]
//   区间合并（ed + 1 >= a 则合并）:
//     [0,1] + [1,2] -> [0,2]
//     [0,2] + [3,3] -> [0,3] -> ... -> [0,5]
//   拼接输出: 「<b>aaabbb</b>」
//
// 【复杂度分析】
// 时间复杂度 O(W + n * L_max + n)，空间复杂度 O(W * Sigma + n)，其中 W 为 words 总字符数，n 为 s 长度，L_max 为最长单词长度，Sigma=128。
// ============================================================================

type Trie struct {
	children [128]*Trie
	isEnd    bool
}

func newTrie() *Trie {
	return &Trie{}
}

// 向前缀树中插入单词并设置结束标志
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

func addBoldTag(s string, words []string) string {
	trie := newTrie()
	for _, w := range words {
		trie.insert(w)
	}
	n := len(s)
	var pairs [][]int
	// 从每个字符下标出发沿前缀树搜索所有匹配的闭区间
	for i := range s {
		node := trie
		for j := i; j < n; j++ {
			if node.children[s[j]] == nil {
				break
			}
			node = node.children[s[j]]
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
		// 若区间不相邻且不重叠（ed + 1 < a）则落盘上一区间，否则扩展右边界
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
		// 按合并后的加粗区间分段拼接未加粗与加粗文本
		if i < st {
			ans.WriteString(s[i:st])
		}
		ans.WriteString("<b>")
		ans.WriteString(s[st : ed+1])
		ans.WriteString("</b>")
		i = ed + 1
		j++
	}
	return ans.String()
}