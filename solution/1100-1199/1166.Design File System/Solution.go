// ============================================================================
// 1166. 设计文件系统 - 方法一：前缀树
// 【算法思路】
// 将文件路径按 「/」 切分为若干段，使用前缀树（Trie）存储层级目录结构，每个节点用哈希表 children 映射子目录名到子节点，并保存当前路径对应的值 v。
// createPath 时沿父路径逐段下行，若任一父段不存在或末段已存在则返回 false，否则新建节点并存值；get 时沿路径逐段查找，任一段缺失即返回 -1。
// 【图示推演】
// 依次执行 createPath(「/leet」, 1), createPath(「/leet/code」, 2), get(「/leet/code」)：
//   root(-1) --「leet」--> node(1) --「code」--> node(2)
//   createPath(「/c/d」, 1): 父段 「c」 不存在 -> 返回 false
//   get(「/leet/code」): 沿 「leet」->「code」 到达节点 -> 返回 2。
// 【复杂度分析】
// 时间复杂度：单次 createPath/get 为 O(|path|)；空间复杂度：O(Σ|path|)，为所有已创建路径的总长度。
// ============================================================================

type trie struct {
	children map[string]*trie
	v        int
}

func newTrie(v int) *trie {
	return &trie{map[string]*trie{}, v}
}

func (t *trie) insert(w string, v int) bool {
	node := t
	ps := strings.Split(w, "/")
	for _, p := range ps[1 : len(ps)-1] {
		// 检查所有父路径段是否均已存在
		if _, ok := node.children[p]; !ok {
			return false
		}
		node = node.children[p]
	}
	// 若末段路径已存在则创建失败
	if _, ok := node.children[ps[len(ps)-1]]; ok {
		return false
	}
	node.children[ps[len(ps)-1]] = newTrie(v)
	return true
}

func (t *trie) search(w string) int {
	node := t
	ps := strings.Split(w, "/")
	for _, p := range ps[1:] {
		// 沿路径段向下查找，缺失即返回 -1
		if _, ok := node.children[p]; !ok {
			return -1
		}
		node = node.children[p]
	}
	return node.v
}

type FileSystem struct {
	trie *trie
}

func Constructor() FileSystem {
	return FileSystem{trie: newTrie(-1)}
}

func (this *FileSystem) CreatePath(path string, value int) bool {
	return this.trie.insert(path, value)
}

func (this *FileSystem) Get(path string) int {
	return this.trie.search(path)
}

/**
 * Your FileSystem object will be instantiated and called as such:
 * obj := Constructor();
 * param_1 := obj.CreatePath(path,value);
 * param_2 := obj.Get(path);
 */