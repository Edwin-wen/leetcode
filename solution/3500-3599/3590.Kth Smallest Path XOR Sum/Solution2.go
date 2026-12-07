// ============================================================================
// 3590. 第 K 小的路径异或和 - 方法二：显式栈上的启发式合并
//
// 【算法思路】
// 当树退化为长度为 50000 的链时，递归 DFS 可能导致调用栈溢出，因此将两次树遍历均改写为显式栈迭代。
// 第一次迭代用栈保存 (node, acc) 计算各节点的路径异或和 pathXor[node]。
// 第二次迭代用 (node, state) 模拟后序遍历：state=0 时初始化当前节点的二进制字典树、压入 (node, 1) 并逆序压入所有子节点；state=1 时所有子树均已处理完毕，执行小树并入大树的启发式合并并回答当前节点的所有查询。
//
// 【图示推演】
// 显式栈后序遍历状态流转：
// 弹出 (u, 0) -> 初始化 pool[u] -> 压入 (u, 1) 与所有 (child, 0)
// 待所有 child 处理完并弹出后，弹出 (u, 1)
// 执行启发式合并 pool[child] -> pool[u]，再回答 nodeQueries[u]
//
// 【复杂度分析】
// 时间复杂度 O((n log n + q) * B)，空间复杂度 O(n * B)，其中 n 为节点数，q 为查询数，B = 18 为二进制位数。
// ============================================================================

type binarySumTrie struct {
	count    int
	children [2]*binarySumTrie
}

func (t *binarySumTrie) add(num, delta, bit int) {
	t.count += delta
	if bit < 0 {
		return
	}
	b := (num >> bit) & 1
	if t.children[b] == nil {
		t.children[b] = &binarySumTrie{}
	}
	t.children[b].add(num, delta, bit-1)
}

func (t *binarySumTrie) collect(prefix, bit int, output *[]int) {
	if t.count == 0 {
		return
	}
	if bit < 0 {
		*output = append(*output, prefix)
		return
	}
	if t.children[0] != nil {
		t.children[0].collect(prefix, bit-1, output)
	}
	if t.children[1] != nil {
		t.children[1].collect(prefix|(1<<bit), bit-1, output)
	}
}

func (t *binarySumTrie) exists(num, bit int) bool {
	if t.count == 0 {
		return false
	}
	if bit < 0 {
		return true
	}
	b := (num >> bit) & 1
	return t.children[b] != nil && t.children[b].exists(num, bit-1)
}

func (t *binarySumTrie) findKth(k, bit int) int {
	if k > t.count {
		return -1
	}
	if bit < 0 {
		return 0
	}
	leftCount := 0
	if t.children[0] != nil {
		leftCount = t.children[0].count
	}
	if k <= leftCount {
		return t.children[0].findKth(k, bit-1)
	}
	if t.children[1] != nil {
		return (1 << bit) + t.children[1].findKth(k-leftCount, bit-1)
	}
	return -1
}

func kthSmallest(par []int, vals []int, queries [][]int) []int {
	n := len(par)
	tree := make([][]int, n)
	for i := 1; i < n; i++ {
		tree[par[i]] = append(tree[par[i]], i)
	}
	pathXor := append([]int(nil), vals...)
	stk := [][2]int{{0, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		node, acc := cur[0], cur[1]
		// 显式栈前序遍历计算每个节点到根的路径异或和
		pathXor[node] ^= acc
		for i := len(tree[node]) - 1; i >= 0; i-- {
			stk = append(stk, [2]int{tree[node][i], pathXor[node]})
		}
	}

	nodeQueries := make([][][2]int, n)
	for i, q := range queries {
		nodeQueries[q[0]] = append(nodeQueries[q[0]], [2]int{q[1], i})
	}

	pool := make([]*binarySumTrie, n)
	result := make([]int, len(queries))
	stk = [][2]int{{0, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		node, state := cur[0], cur[1]
		if state == 0 {
			pool[node] = &binarySumTrie{}
			pool[node].add(pathXor[node], 1, 17)
			// 压入完成态 (node, 1) 并逆序压入子节点，模拟后序遍历
			stk = append(stk, [2]int{node, 1})
			for i := len(tree[node]) - 1; i >= 0; i-- {
				stk = append(stk, [2]int{tree[node][i], 0})
			}
			continue
		}
		for _, child := range tree[node] {
			// 启发式合并：交换指针确保小树并入大树
			if pool[node].count < pool[child].count {
				pool[node], pool[child] = pool[child], pool[node]
			}
			got := []int{}
			pool[child].collect(0, 17, &got)
			for _, val := range got {
				if !pool[node].exists(val, 17) {
					pool[node].add(val, 1, 17)
				}
			}
		}
		for _, q := range nodeQueries[node] {
			if pool[node].count < q[0] {
				result[q[1]] = -1
			} else {
				// 在合并后的字典树中查询第 k 小的不同路径异或和
				result[q[1]] = pool[node].findKth(q[0], 17)
			}
		}
	}
	return result
}
