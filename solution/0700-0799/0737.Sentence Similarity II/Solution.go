// ============================================================================
// 737. 句子相似性 II - 方法一：并查集
//
// 【算法思路】
// 由于这里的词间相似关系具有传递性，所有直接或间接相似的单词会构成图上的若干连通分量。
// 先检查两句单词数是否相等，不等直接返回 false。
// 遍历 similarPairs，为出现过的每个单词分配连续编号并写入哈希表 words，同时在并查集中合并每对相似单词。
// 再逐位比对 sentence1[i] 与 sentence2[i]：若完全相同则跳过；否则两词都必须在 words 中出现过且在并查集中属于同一连通分量（find 根相同）。
//
// 【图示推演】
// similarPairs = [[「great」,「good」], [「fine」,「good」], [「drama」,「acting」], [「skills」,「talent」]]
// 并查集连通分量:
//   {「great」, 「good」, 「fine」}  (根相同)
//   {「drama」, 「acting」}         (根相同)
//   {「skills」, 「talent」}        (根相同)
// 逐词比对 sentence1=「great acting skills」 与 sentence2=「fine drama talent」 -> 均同源 -> true
//
// 【复杂度分析】
// 时间复杂度 O(n * alpha(n) + m)，空间复杂度 O(n)，其中 n 为相似单词对数量，m 为句子单词数。
//
// 【语言实现说明】
// Go 实现中单词编号 idx 从 1 开始递增，从而可以直接用 words[w] == 0 判断该单词是否未出现在 similarPairs 中。
// ============================================================================

var p []int

func areSentencesSimilarTwo(sentence1 []string, sentence2 []string, similarPairs [][]string) bool {
	if len(sentence1) != len(sentence2) {
		return false
	}
	n := len(similarPairs)
	p = make([]int, (n<<1)+10)
	for i := 0; i < len(p); i++ {
		p[i] = i
	}
	words := make(map[string]int)
	// 从 1 开始编号，使 map 零值 0 自然表示单词未出现
	idx := 1
	for _, e := range similarPairs {
		a, b := e[0], e[1]
		if words[a] == 0 {
			words[a] = idx
			idx++
		}
		if words[b] == 0 {
			words[b] = idx
			idx++
		}
		// 将一对相似单词所在的并查集集合合并
		p[find(words[a])] = find(words[b])
	}
	for i := 0; i < len(sentence1); i++ {
		if sentence1[i] == sentence2[i] {
			continue
		}
		// 非自相似的词对必须都出现在并查集中且连通分量根节点一致
		if words[sentence1[i]] == 0 || words[sentence2[i]] == 0 || find(words[sentence1[i]]) != find(words[sentence2[i]]) {
			return false
		}
	}
	return true
}

func find(x int) int {
	if p[x] != x {
		p[x] = find(p[x])
	}
	return p[x]
}