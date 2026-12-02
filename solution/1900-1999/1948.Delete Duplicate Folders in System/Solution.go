// ============================================================================
// 1948. 删除系统中的重复文件夹 - 方法一：字典树 + 子树序列化 DFS
//
// 【算法思路】
// 将所有文件夹绝对路径插入一棵字典树（Trie），每个节点记录子文件夹映射 children 与删除标记 deleted。
// 第一次后序 DFS 对每个非叶子节点的子树结构进行规范化序列化：将每个子目录编码为 「name(子树编码)」，排序后拼接为唯一签名 s。
// 用哈希表 g 记录首次出现签名 s 的节点；若签名 s 再次出现，则将当前节点与 g[s] 均标记为 deleted。
// 第二次 DFS 从根出发，跳过所有 deleted 节点，收集剩余有效节点的路径作为答案。
//
// 【图示推演】
// 以 paths = [[a],[c],[d],[a,b],[c,b],[d,a]] 为例：
//   Trie 节点 a、c 的子树编码均为 「b()」 → 哈希表冲突，a 和 c 均标记 deleted=true
//   Trie 节点 d 的子树编码为 「a()」 → 唯一，保留
//   第二次 DFS 跳过已删的 a、c，收集剩余路径：[[d], [d, a]]。
//
// 【复杂度分析】
// 时间复杂度：O(L log L)（最坏情况受子树序列化字符串总长影响，其中 L 为路径总字符数）。
// 空间复杂度：O(L)，用于存储字典树节点与子树序列化哈希表。
// ============================================================================

type Trie struct {
	children map[string]*Trie
	deleted  bool
}

func NewTrie() *Trie {
	return &Trie{
		children: make(map[string]*Trie),
	}
}

func deleteDuplicateFolder(paths [][]string) (ans [][]string) {
	root := NewTrie()
	for _, path := range paths {
		cur := root
		for _, name := range path {
			// 将所有绝对路径插入字典树
			if _, exists := cur.children[name]; !exists {
				cur.children[name] = NewTrie()
			}
			cur = cur.children[name]
		}
	}

	g := make(map[string]*Trie)

	var dfs func(*Trie) string
	dfs = func(node *Trie) string {
		if len(node.children) == 0 {
			return ""
		}
		var subs []string
		for name, child := range node.children {
			subs = append(subs, name+"("+dfs(child)+")")
		// 后序构建规范化子树序列化签名，排序消除遍历顺序差异
		}
		sort.Strings(subs)
		s := strings.Join(subs, "")
		if existingNode, exists := g[s]; exists {
			// 哈希表检测到重复子树签名，将两个节点同时标记删除
			node.deleted = true
			existingNode.deleted = true
		} else {
			g[s] = node
		}
		return s
	}

	var dfs2 func(*Trie, []string)
	dfs2 = func(node *Trie, path []string) {
		// 第二次 DFS 跳过已删子树，收集保留的文件夹路径
		if node.deleted {
			return
		}
		if len(path) > 0 {
			ans = append(ans, append([]string{}, path...))
		}
		for name, child := range node.children {
			dfs2(child, append(path, name))
		}
	}

	dfs(root)
	dfs2(root, []string{})
	return ans
}
