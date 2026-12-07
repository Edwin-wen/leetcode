// ============================================================================
// 126. 单词接龙 II - 方法一：BFS 建前驱图 + DFS 回溯
//
// 【题目描述】
// 按字典 wordList 完成从单词 beginWord 到单词 endWord 转化，一个表示此过程的 转换序列 是形式上像 beginWord -> s_1 -> s_2 -> ... -> s_k 这样的单词序列，并满足：
//
// - 每对相邻的单词之间仅有单个字母不同。
//
// - 转换过程中的每个单词 s_i（1 <= i <= k）必须是字典 wordList 中的单词。注意，beginWord 不必是字典 wordList 中的单词。
//
// - s_k == endWord
//
// 给你两个单词 beginWord 和 endWord ，以及一个字典 wordList 。请你找出并返回所有从 beginWord 到 endWord 的 最短转换序列 ，如果不存在这样的转换序列，返回一个空列表。每个序列都应该以单词列表 [beginWord, s_1, s_2, ..., s_k] 的形式返回。
//
// 示例 1：
//
// 输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
// 输出：[["hit","hot","dot","dog","cog"],["hit","hot","lot","log","cog"]]
// 解释：存在 2 种最短的转换序列：
// "hit" -> "hot" -> "dot" -> "dog" -> "cog"
// "hit" -> "hot" -> "lot" -> "log" -> "cog"
//
// 示例 2：
//
// 输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
// 输出：[]
// 解释：endWord "cog" 不在字典 wordList 中，所以不存在符合要求的转换序列。
//
// 提示：
//
// - 1 <= beginWord.length <= 5
//
// - endWord.length == beginWord.length
//
// - 1 <= wordList.length <= 500
//
// - wordList[i].length == beginWord.length
//
// - beginWord、endWord 和 wordList[i] 由小写英文字母组成
//
// - beginWord != endWord
//
// - wordList 中的所有单词 互不相同
//
// 【算法思路】
// 题目要求输出所有从 beginWord 到 endWord 的最短转换序列，且同层可能存在多个父词通往同一个子词。
// 先使用单向按层 BFS：维护 dist 记录每个词首次到达的最短步数，prev 记录构成最短路径的所有前驱词集合。扩展词 t 时，若 t 尚未访问则从可用词集 words 中移除并入队；若 t 已在当前同一层 step 访问过（dist[t] == step），则仅将当前父词 p 补充进 prev[t]，既不漏掉多条最短路径也不重复入队。
// 当某层首次触达 endWord 后终止 BFS，再从 endWord 沿着 prev 逆向 DFS 回溯至 beginWord 还原出所有最短序列。
//
// 【图示推演】
// 示例：beginWord=「hit」, endWord=「cog」, wordList=[hot,dot,dog,lot,log,cog]
// BFS 按层建立前驱图 prev（步数 dist）：
// step=0: hit
// step=1: hot  <- prev={hit}
// step=2: dot  <- {hot},  lot <- {hot}
// step=3: dog  <- {dot},  log <- {lot}
// step=4: cog  <- {dog, log} (首次命中 endWord, found=true)
// 从 cog 沿 prev 逆向 DFS 回溯得出 [hit,hot,dot,dog,cog] 与 [hit,hot,lot,log,cog]
//
// 【复杂度分析】
// - 时间复杂度：O(N * L * 26 + K * N)，N 为字典大小，L 为单词长度，K 为最短路径条数；BFS 枚举每位替换 26 字母建图，DFS 输出全部 K 条路径。
// - 空间复杂度：O(N * L + N * P)，用于存储词集、距离表与前驱邻接表及回溯栈。
// ============================================================================

func findLadders(beginWord string, endWord string, wordList []string) [][]string {
	var ans [][]string
	words := make(map[string]bool)
	for _, word := range wordList {
		words[word] = true
	}
	if !words[endWord] {
		return ans
	}
	words[beginWord] = false
	// dist 保存到达各词的最短距离，prev 保存最短 DAG 的前驱邻接表
	dist := map[string]int{beginWord: 0}
	prev := map[string]map[string]bool{}
	q := []string{beginWord}
	found := false
	step := 0
	for len(q) > 0 && !found {
		step++
		for i := len(q); i > 0; i-- {
			p := q[0]
			q = q[1:]
			chars := []byte(p)
			for j := 0; j < len(chars); j++ {
				ch := chars[j]
				for k := 'a'; k <= 'z'; k++ {
					chars[j] = byte(k)
					t := string(chars)
					// 若 t 已在本层被发现（v == step），追加当前词 p 作为其另一前驱
					if v, ok := dist[t]; ok {
						if v == step {
							prev[t][p] = true
						}
					}
					if !words[t] {
						continue
					}
					if len(prev[t]) == 0 {
						prev[t] = make(map[string]bool)
					}
					// 首次到达字典词 t 时标记已用、入队并记录 step
					prev[t][p] = true
					words[t] = false
					q = append(q, t)
					dist[t] = step
					if endWord == t {
						found = true
					}
				}
				chars[j] = ch
			}
		}
	}
	var dfs func(path []string, begin, cur string)
	// 从 endWord 出发沿着 prev 逆向前插拼接，回到 beginWord 时拷贝收集结果
	dfs = func(path []string, begin, cur string) {
		if cur == beginWord {
			cp := make([]string, len(path))
			copy(cp, path)
			ans = append(ans, cp)
			return
		}
		for k := range prev[cur] {
			path = append([]string{k}, path...)
			dfs(path, beginWord, k)
			path = path[1:]
		}
	}
	if found {
		path := []string{endWord}
		dfs(path, beginWord, endWord)
	}
	return ans
}