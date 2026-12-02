// ============================================================================
// 1233. 删除子文件夹 - 方法二：字典树
//
// 【算法思路】
// 按 '/' 将每条路径切分为目录分量并依次插入字典树，在路径终点节点记录该文件夹的下标 fid（非终点为 -1）。
// 构建完成后从根节点进行 DFS：一旦遇到 fid != -1 的节点，说明该路径是一个顶层保留文件夹，直接将其下标加入答案并剪枝返回，不再访问其子树（子树均为其子文件夹）。
// 最后根据收集到的下标列表还原对应的文件夹路径返回。
//
// 【图示推演】
// 输入: [「/a」, 「/a/b」, 「/c/d」, 「/c/d/e」]
// Trie: root -> a(fid=0) -> b(fid=1)
//       root -> c(-1) -> d(fid=2) -> e(fid=3)
// DFS 遇 a(fid=0) 收集并剪枝(跳过 b); 经 c 遇 d(fid=2) 收集并剪枝(跳过 e)
//
// 【复杂度分析】
// 时间复杂度：O(nm)，其中 n 为文件夹数量，m 为路径最大长度，每个路径分量仅插入与访问一次。
// 空间复杂度：O(nm)，用于存储字典树节点与路径分量。
// ============================================================================

type Trie struct {
	children map[string]*Trie
	fid      int
}

func newTrie() *Trie {
	return &Trie{map[string]*Trie{}, -1}
}

func (this *Trie) insert(fid int, f string) {
	node := this
	// 按斜杠拆分路径分量并跳过首部空串，逐级建树
	ps := strings.Split(f, "/")
	for _, p := range ps[1:] {
		if _, ok := node.children[p]; !ok {
			node.children[p] = newTrie()
		}
		node = node.children[p]
	}
	// 在终点节点标记文件夹下标 fid
	node.fid = fid
}

func (this *Trie) search() (ans []int) {
	var dfs func(*Trie)
	dfs = func(root *Trie) {
		// DFS 命中终点即收集下标并直接返回，剪去所有子文件夹分支
		if root.fid != -1 {
			ans = append(ans, root.fid)
			return
		}
		for _, child := range root.children {
			dfs(child)
		}
	}
	dfs(this)
	return
}

func removeSubfolders(folder []string) (ans []string) {
	trie := newTrie()
	for i, f := range folder {
		trie.insert(i, f)
	}
	for _, i := range trie.search() {
		ans = append(ans, folder[i])
	}
	return
}