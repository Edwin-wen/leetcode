// ============================================================================
// 212. 单词搜索 II - 方法一：前缀树 + 网格 DFS 回溯
//
// 【算法思路】
// 将待查找列表 words 中的所有单词先插入同一棵前缀树，在词尾节点记录该单词在 words 中的下标 ref（非词尾置为 -1）。
// 从棋盘 board 的每个格子出发进行四方向 DFS 回溯，并同步在前缀树上向下走一步：若前缀树上不存在当前格子字符的子节点，立即剪枝返回，避免无效搜索。
// 到达节点时若 ref >= 0，将对应单词加入结果集并将 ref 重置为 -1 以去重；搜索期间用「#」原地标记已访问格子，回溯时恢复原字符。
//
// 【图示推演】
// board 首行 [o, a, a, n]，words = [「oath」, 「eat」]：
//   前缀树根孩子含 {o, e}
//   从 (0,0)='o' 出发 -> 命中树边 'o' -> 向右 (0,1)='a' -> 向下 (1,1)='t' -> 向左 ... -> 到达「oath」词尾(ref=0)
//   收集「oath」并置 ref=-1，防止另一条路径重复收集同一单词
//
// 【复杂度分析】
// 时间复杂度：O(m · n · 3^(L - 1))，m、n 为网格尺寸，L 为最长单词长度（除首步 4 向外每步至多 3 个新方向）。
// 空间复杂度：O(k · L)，k 为 words 单词总数，主要为前缀树节点占用。
// ============================================================================

type Trie struct {
	children [26]*Trie
	ref      int
}

func newTrie() *Trie {
	return &Trie{ref: -1}
}
func (this *Trie) insert(w string, ref int) {
	node := this
	for _, c := range w {
		c -= 'a'
		if node.children[c] == nil {
			node.children[c] = newTrie()
		}
		node = node.children[c]
	}
	node.ref = ref
}

func findWords(board [][]byte, words []string) (ans []string) {
	trie := newTrie()
	// 把所有单词插入前缀树，并记录各自在 words 中的索引
	for i, w := range words {
		trie.insert(w, i)
	}
	m, n := len(board), len(board[0])
	var dfs func(*Trie, int, int)
	dfs = func(node *Trie, i, j int) {
		idx := board[i][j] - 'a'
		// 前缀树无对应字符分支，说明不存在以此为前缀的单词，立即剪枝
		if node.children[idx] == nil {
			return
		}
		node = node.children[idx]
		// 发现词尾标记即收录单词并清零 ref 去重
		if node.ref != -1 {
			ans = append(ans, words[node.ref])
			node.ref = -1
		}
		c := board[i][j]
		// 临时修改棋盘字符防止走回头路，四向递归结束后还原
		board[i][j] = '#'
		dirs := [5]int{-1, 0, 1, 0, -1}
		for k := 0; k < 4; k++ {
			x, y := i+dirs[k], j+dirs[k+1]
			if x >= 0 && x < m && y >= 0 && y < n && board[x][y] != '#' {
				dfs(node, x, y)
			}
		}
		board[i][j] = c
	}
	for i := 0; i < m; i++ {
		for j := 0; j < n; j++ {
			dfs(trie, i, j)
		}
	}
	return
}