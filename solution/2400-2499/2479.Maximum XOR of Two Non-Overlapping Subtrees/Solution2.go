// ============================================================================
// 2479. 两个不重叠子树的最大异或值 - 方法二：显式栈 + 0-1 前缀树
// 【算法思路】
// 当树退化为长度为 5 * 10^4 的链时，递归 DFS 可能导致栈溢出，因此将两趟遍历均改写为显式栈。
// 第一趟用显式栈做后序遍历（state=0 进入压入离开标记与子节点，state=1 离开时汇总子节点子树和 s[j]）求出所有 s[i]。
// 第二趟用显式栈实现「先查后插」：state=0 进入节点 i 时用 48 位 0-1 前缀树查询 s[i] 的最大异或值并展开子节点；state=1 离开节点 i 时再将 s[i] 插入前缀树，严格保证两棵子树不相交。
// 【图示推演】
// 第一趟显式栈 (后序算子树和):
//   (i, fa, 0) -> 压入 (i, fa, 1) 与子节点 (j, i, 0)
//   (i, fa, 1) -> s[i] = values[i] + sum(s[j])
// 第二趟显式栈 (先查后插):
//   (i, fa, 0) -> ans = max(ans, trie.search(s[i])), 压入 (i, fa, 1) 与子节点
//   (i, fa, 1) -> trie.insert(s[i]) (此时子树 i 已全部访问完毕)
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为节点数，M 为最大子树和（log M <= 48）。
// 空间复杂度：O(n log M)，显式栈占 O(n)，0-1 前缀树占 O(n log M)。
// ============================================================================

type Trie struct {
	children [2]*Trie
}

func newTrie() *Trie {
	return &Trie{}
}

func (this *Trie) insert(x int) {
	node := this
	for i := 47; i >= 0; i-- {
		v := (x >> i) & 1
		if node.children[v] == nil {
			node.children[v] = newTrie()
		}
		node = node.children[v]
	}
}

func (this *Trie) search(x int) int {
	node := this
	res := 0
	for i := 47; i >= 0; i-- {
		v := (x >> i) & 1
		if node == nil {
			return res
		}
		if node.children[v^1] != nil {
			res = res<<1 | 1
			node = node.children[v^1]
		} else {
			res <<= 1
			node = node.children[v]
		}
	}
	return res
}

func maxXor(n int, edges [][]int, values []int) int64 {
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	s := make([]int, n)
	stk := [][3]int{{0, -1, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		i, fa, state := cur[0], cur[1], cur[2]
		if state == 0 {
			stk = append(stk, [3]int{i, fa, 1})
			for k := len(g[i]) - 1; k >= 0; k-- {
				j := g[i][k]
				if j != fa {
					stk = append(stk, [3]int{j, i, 0})
				}
			}
		} else {
			t := values[i]
			for _, j := range g[i] {
				if j != fa {
					// 第一趟显式栈离开节点，汇总子树权值和 s[i]
					t += s[j]
				}
			}
			s[i] = t
		}
	}
	ans := 0
	tree := newTrie()
	stk = [][3]int{{0, -1, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		i, fa, state := cur[0], cur[1], cur[2]
		if state == 0 {
			// 第二趟进入节点，先查询不相交子树的最大异或
			ans = max(ans, tree.search(s[i]))
			stk = append(stk, [3]int{i, fa, 1})
			for k := len(g[i]) - 1; k >= 0; k-- {
				j := g[i][k]
				if j != fa {
					stk = append(stk, [3]int{j, i, 0})
				}
			}
		} else {
			// 第二趟离开节点，将当前子树和插入 0-1 前缀树
			tree.insert(s[i])
		}
	}
	return int64(ans)
}
