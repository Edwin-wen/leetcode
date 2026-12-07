// ============================================================================
// 1258. 近义词句子 - 方法一：并查集 + DFS
//
// 【题目描述】
// 给你一个近义词表 synonyms 和一个句子 text ， synonyms 表中是一些近义词对 ，你可以将句子 text 中每个单词用它的近义词来替换。
//
// 请你找出所有用近义词替换后的句子，按 字典序排序 后返回。
//
// 示例 1：
//
// 输入：
// synonyms = [["happy","joy"],["sad","sorrow"],["joy","cheerful"]],
// text = "I am happy today but was sad yesterday"
// 输出：
// ["I am cheerful today but was sad yesterday",
// "I am cheerful today but was sorrow yesterday",
// "I am happy today but was sad yesterday",
// "I am happy today but was sorrow yesterday",
// "I am joy today but was sad yesterday",
// "I am joy today but was sorrow yesterday"]
//
// 提示：
//
// - 0 <= synonyms.length <= 10
//
// - synonyms[i].length == 2
//
// - synonyms[0] != synonyms[1]
//
// - 所有单词仅包含英文字母，且长度最多为 10 。
//
// - text 最多包含 10 个单词，且单词间用单个空格分隔开。
//
// 【算法思路】
// 近义关系具有传递性，因此所有近义词构成若干个等价类（连通分量）。先收集 synonyms 中出现的所有不重复单词并编号，用并查集将每一对近义词合并。
// 按并查集根节点将同义词分组到 g[root] 中，并将每个连通分量内的单词按字典序升序排序，这样后续 DFS 生成的句子天然有序。
// 将 text 按空格拆分为单词数组 sentence，使用 DFS 逐词位回溯：若当前词不在近义词表中则原样保留，否则依次枚举其所在同义词组的所有单词递归下一位置。
//
// 【图示推演】
// synonyms = [[happy,joy],[sad,sorrow],[joy,cheerful]]
// 并查集分组并排序: {cheerful, happy, joy}, {sad, sorrow}
// text = 「I am happy ... sad」 -> DFS 逐位展开 3 x 2 = 6 个按字典序排列的句子
//
// 【复杂度分析】
// 时间复杂度：O(M log M + K * L)，其中 M 为近义词总数，K 为生成句子总数，L 为句子长度。
// 空间复杂度：O(M + L)，用于并查集、分组表与回溯路径（不含返回值）。
// ============================================================================

type unionFind struct {
	p, size []int
}

func newUnionFind(n int) *unionFind {
	p := make([]int, n)
	size := make([]int, n)
	for i := range p {
		p[i] = i
		size[i] = 1
	}
	return &unionFind{p, size}
}

func (uf *unionFind) find(x int) int {
	if uf.p[x] != x {
		uf.p[x] = uf.find(uf.p[x])
	}
	return uf.p[x]
}

func (uf *unionFind) union(a, b int) {
	pa, pb := uf.find(a), uf.find(b)
	if pa != pb {
		if uf.size[pa] > uf.size[pb] {
			uf.p[pb] = pa
			uf.size[pa] += uf.size[pb]
		} else {
			uf.p[pa] = pb
			uf.size[pb] += uf.size[pa]
		}
	}
}

func generateSentences(synonyms [][]string, text string) (ans []string) {
	ss := map[string]bool{}
	for _, pairs := range synonyms {
		ss[pairs[0]] = true
		ss[pairs[1]] = true
	}
	words := []string{}
	for w := range ss {
		words = append(words, w)
	}
	d := map[string]int{}
	for i, w := range words {
		d[w] = i
	}
	uf := newUnionFind(len(words))
	for _, pairs := range synonyms {
		// 通过并查集合并所有近义词对
		uf.union(d[pairs[0]], d[pairs[1]])
	}
	g := make([][]int, len(words))
	for i := range g {
		g[uf.find(i)] = append(g[uf.find(i)], i)
	}
	for i := range g {
		// 按字典序对每个同义词组排序
		sort.Slice(g[i], func(a, b int) bool { return words[g[i][a]] < words[g[i][b]] })
	}
	t := []string{}
	sentences := strings.Split(text, " ")
	var dfs func(int)
	dfs = func(i int) {
		if i >= len(sentences) {
			ans = append(ans, strings.Join(t, " "))
			return
		}
		if _, ok := ss[sentences[i]]; !ok {
			t = append(t, sentences[i])
			dfs(i + 1)
			t = t[:len(t)-1]
			return
		} else {
			// DFS 回溯枚举当前词所在同义词组的全部替换方案
			for _, j := range g[uf.find(d[sentences[i]])] {
				t = append(t, words[j])
				dfs(i + 1)
				t = t[:len(t)-1]
			}
		}
	}
	dfs(0)
	return
}