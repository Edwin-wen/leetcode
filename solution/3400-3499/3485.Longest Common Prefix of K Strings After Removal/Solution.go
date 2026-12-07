// ============================================================================
// 3485. 删除元素后 K 个字符串的最长公共前缀 - 方法一：字典树（Trie） + 线段树
// 【算法思路】
// 将所有单词插入字典树 Trie，每个节点记录经过该前缀的单词数 count 与深度 depth。任意 k 个字符串的最长公共前缀长度，等价于所有满足 count >= k 的 Trie 节点的最大深度。
// 统计每个深度 d 上满足 count >= k 的节点个数 globalCount[d]。删去单词 words[i] 时，只有在其路径上满足 count == k 的节点（称为脆弱节点，记录在 fragileList[i]）会在删除后跌落到 k - 1，导致对应深度的合法节点数减 1。
// 用线段树维护各深度是否仍有合法节点（叶子值：数量 > 0 时存深度 d，否则存 -1；父节点取左右最大值）。对每个 i，临时将 fragileList[i] 中各深度的计数减 1，O(1) 查询根节点最大合法深度作为 ans[i]，随后恢复线段树。
// 【图示推演】
// 以 words = [「jump」,「run」,「run」,「jump」,「run」], k = 2 为例：
//   Trie 统计：「jump」 路径深度 1..4 均 count=2；「run」 路径深度 1..3 均 count=3
//   globalCount[1..4] = [2, 2, 2, 1]（深度 4 仅 「jump」 达标）
//   脆弱深度：words[0](「jump」) 路径 count==2 -> fragileList[0] = [1, 2, 3, 4]
//             words[1](「run」)  路径 count==3 -> fragileList[1] = []
//   删除 words[0]：深度 1..4 计数减 1 -> [1, 1, 1, 0] -> 线段树最大合法深度 = 3
//   删除 words[1]：无脆弱深度 -> 线段树最大合法深度 = 4。
// 【复杂度分析】
// 时间复杂度：O(L log D)，其中 L 为所有字符串总长度，D 为最大合法深度，每个字符至多触发一次脆弱深度的更新与恢复。
// 空间复杂度：O(L * 26)，用于存储字典树节点、脆弱深度列表及线段树。
// ============================================================================

type trieNode struct {
	count    int
	depth    int
	children [26]int
}

func longestCommonPrefix(words []string, k int) []int {
	n := len(words)
	ans := make([]int, n)
	if n-1 < k {
		return ans
	}

	trie := []trieNode{{}}
	for i := range trie[0].children {
		trie[0].children[i] = -1
	}
	// 将全部单词插入 Trie，维护每个节点的深度与出现次数
	for _, word := range words {
		cur := 0
		for _, c := range word {
			idx := int(c - 'a')
			if trie[cur].children[idx] == -1 {
				trie[cur].children[idx] = len(trie)
				node := trieNode{depth: trie[cur].depth + 1}
				for j := range node.children {
					node.children[j] = -1
				}
				trie = append(trie, node)
			}
			cur = trie[cur].children[idx]
			trie[cur].count++
		}
	}

	maxDepth := 0
	for i := 1; i < len(trie); i++ {
		if trie[i].count >= k {
			maxDepth = max(maxDepth, trie[i].depth)
		}
	}

	globalCount := make([]int, maxDepth+1)
	// 按深度汇总满足 count >= k 的 Trie 节点个数 globalCount
	for i := 1; i < len(trie); i++ {
		if trie[i].count >= k && trie[i].depth <= maxDepth {
			globalCount[trie[i].depth]++
		}
	}

	fragileList := make([][]int, n)
	for i, word := range words {
		cur := 0
		for _, c := range word {
			idx := int(c - 'a')
			cur = trie[cur].children[idx]
			// 收集每个单词路径上 count 恰好等于 k 的脆弱深度
			if trie[cur].count == k {
				fragileList[i] = append(fragileList[i], trie[cur].depth)
			}
		}
	}

	segSize := maxDepth
	if segSize < 1 {
		return ans
	}

	tree := make([]int, 4*(segSize+1))
	for i := range tree {
		tree[i] = -1
	}

	var build func(idx, l, r int)
	build = func(idx, l, r int) {
		if l == r {
			if globalCount[l] > 0 {
				tree[idx] = l
			} else {
				tree[idx] = -1
			}
			return
		}
		mid := (l + r) / 2
		build(idx*2, l, mid)
		build(idx*2+1, mid+1, r)
		tree[idx] = max(tree[idx*2], tree[idx*2+1])
	}

	var update func(idx, l, r, pos, newVal int)
	update = func(idx, l, r, pos, newVal int) {
		if l == r {
			if newVal > 0 {
				tree[idx] = l
			} else {
				tree[idx] = -1
			}
			return
		}
		mid := (l + r) / 2
		if pos <= mid {
			update(idx*2, l, mid, pos, newVal)
		} else {
			update(idx*2+1, mid+1, r, pos, newVal)
		}
		tree[idx] = max(tree[idx*2], tree[idx*2+1])
	}

	build(1, 1, segSize)
	for i := 0; i < n; i++ {
		// 删词时临时减少脆弱深度计数，读取线段树根节点最大值后恢复
		for _, d := range fragileList[i] {
			update(1, 1, segSize, d, globalCount[d]-1)
		}
		res := tree[1]
		if res == -1 {
			ans[i] = 0
		} else {
			ans[i] = res
		}
		for _, d := range fragileList[i] {
			update(1, 1, segSize, d, globalCount[d])
		}
	}
	return ans
}
