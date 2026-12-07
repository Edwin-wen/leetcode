// ============================================================================
// 3291. 形成目标字符串需要的最少字符串数 I - 方法二：字典树 + 动态规划
// 【题目描述】
// 给你一个字符串数组 words 和一个字符串 target。
//
// 如果字符串 x 是 words 中 任意 字符串的 前缀，则认为 x 是一个 有效 字符串。
//
// 现计划通过 连接 有效字符串形成 target ，请你计算并返回需要连接的 最少 字符串数量。如果无法通过这种方式形成 target，则返回 -1。
//
// 示例 1：
//
// 输入： words = ["abc","aaaaa","bcdef"], target = "aabcdabc"
//
// 输出： 3
//
// 解释：
//
// target 字符串可以通过连接以下有效字符串形成：
//
// - words[1] 的长度为 2 的前缀，即 "aa"。
//
// - words[2] 的长度为 3 的前缀，即 "bcd"。
//
// - words[0] 的长度为 3 的前缀，即 "abc"。
//
// 示例 2：
//
// 输入： words = ["abababab","ab"], target = "ababaababa"
//
// 输出： 2
//
// 解释：
//
// target 字符串可以通过连接以下有效字符串形成：
//
// - words[0] 的长度为 5 的前缀，即 "ababa"。
//
// - words[0] 的长度为 5 的前缀，即 "ababa"。
//
// 示例 3：
//
// 输入： words = ["abcdef"], target = "xyz"
//
// 输出： -1
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length <= 5 * 10^3
//
// - 输入确保 sum(words[i].length) <= 10^5。
//
// - words[i] 只包含小写英文字母。
//
// - 1 <= target.length <= 5 * 10^3
//
// - target 只包含小写英文字母。
//
// 【算法思路】
// 将 words 插入字典树以快速判断 target[i..j] 是否为某个单词的前缀。
// 定义 f[i] 表示拼出后缀 target[i..] 所需的最少有效字符串数，边界 f[n] = 0；倒序枚举起点 i，从字典树根沿 target[i..] 向下匹配，每经过一个存在节点即用 1 + f[j+1] 更新 f[i]。
// 【图示推演】
// target = 「aabcdabc」, n = 8, f[8] = 0
// i=5 (「abc」): Trie 匹配到 j=7 -> f[5] = 1 + f[8] = 1
// i=2 (「bcd」): Trie 匹配到 j=4 -> f[2] = 1 + f[5] = 2
// i=0 (「aa」):  Trie 匹配到 j=1 -> f[0] = 1 + f[2] = 3
// 【复杂度分析】
// 时间复杂度：O(n^2 + L)，其中 n = len(target)，L 为 words 所有字符串总长度。
// 空间复杂度：O(n + L)，用于存储字典树与一维 DP 数组 f。
// ============================================================================

type Trie struct {
	children [26]*Trie
}

// 将单词插入字典树以存储所有有效前缀
func (t *Trie) insert(word string) {
	node := t
	for _, c := range word {
		idx := c - 'a'
		if node.children[idx] == nil {
			node.children[idx] = &Trie{}
		}
		node = node.children[idx]
	}
}

func minValidStrings(words []string, target string) int {
	n := len(target)
	trie := &Trie{}
	for _, w := range words {
		trie.insert(w)
	}
	const inf int = 1 << 30
	// f[i] 表示拼出 target[i..] 的最少字符串数，f[n] 默认为 0
	f := make([]int, n+1)
	for i := 0; i < n; i++ {
		f[i] = inf
	}
	for i := n - 1; i >= 0; i-- {
		node := trie
		for j := i; j < n; j++ {
			k := int(target[j] - 'a')
			// 无对应子节点时跳出，不再尝试更长前缀
			if node.children[k] == nil {
				break
			}
			node = node.children[k]
			// 用当前有效前缀转移更新 f[i]
			f[i] = min(f[i], 1+f[j+1])
		}
	}
	if f[0] < inf {
		return f[0]
	}
	return -1
}
