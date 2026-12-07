// ============================================================================
// 3841. 查询树上回文路径 - 方法一：欧拉序 + 树状数组 + 倍增
//
// 【算法思路】
// 路径字符可重排成回文串，当且仅当路径上各字母出现次数的奇偶位掩码 mask 至多有 1 位为 1，即 (mask & (mask - 1)) == 0。
// 通过 DFS 求出每个节点的进入/离开时间戳 (tin[u], tout[u]) 与倍增祖先表 up：在异或树状数组的 tin[u] 和 tout[u] 两处同时异或 bit[u]，则前缀异或 query(tin[u] + 1) 恰好等于根到 u 的路径掩码 pref(u)（不在该路径上的已离开子树均被异或两次抵消）。
// 更新节点 u 时只需在 tin[u] 和 tout[u] 异或新旧掩码差值 delta；查询路径 (u, v) 时求出 LCA w = lca(u, v)，路径掩码为 pref(u) ^ pref(v) ^ bit[w]，检查是否至多 1 位为 1 即可。
//
// 【图示推演】
// 以树 0('a') - 1('a') - 2('c') 为例：
//   查询 (0, 2): w = lca(0, 2) = 0
//   pref(0) = bit('a'), pref(2) = bit('a')^bit('a')^bit('c') = bit('c')
//   mask = pref(0) ^ pref(2) ^ bit[0] = bit('c') -> mask & (mask-1) == 0 -> true。
//   更新节点 1 为 'b' 后，mask 变为 bit('a')^bit('b')^bit('c') -> 3 位为 1 -> false。
//
// 【复杂度分析】
// - 时间复杂度：O((n + q) log n)，倍增预处理 O(n log n)，每次更新或查询树状数组与 LCA 均为 O(log n)。
// - 空间复杂度：O(n log n)，主要来自倍增祖先表 up。
// ============================================================================

type BinaryIndexedTree struct {
	n    int
	tree []int
}

func NewBinaryIndexedTree(n int) *BinaryIndexedTree {
	return &BinaryIndexedTree{n: n, tree: make([]int, n+1)}
}

func (b *BinaryIndexedTree) update(i, delta int) {
	for i++; i <= b.n; i += i & -i {
		b.tree[i] ^= delta
	}
}

func (b *BinaryIndexedTree) query(i int) int {
	res := 0
	for ; i > 0; i -= i & -i {
		res ^= b.tree[i]
	}
	return res
}

func palindromePath(n int, edges [][]int, s string, queries []string) []bool {
	g := make([][]int, n)
	for _, e := range edges {
		u, v := e[0], e[1]
		g[u] = append(g[u], v)
		g[v] = append(g[v], u)
	}

	parent := make([]int, n)
	depth := make([]int, n)
	tin := make([]int, n)
	tout := make([]int, n)
	timer := 0

	var dfs func(int, int)
	dfs = func(u, p int) {
		if p == -1 {
			parent[u] = 0
		} else {
			parent[u] = p
		}
		tin[u] = timer
		timer++
		for _, v := range g[u] {
			if v != p {
				depth[v] = depth[u] + 1
				dfs(v, u)
			}
		}
		tout[u] = timer
	}
	dfs(0, -1)

	m := 1
	for (1 << m) <= n {
		m++
	}
	up := make([][]int, m)
	up[0] = append([]int(nil), parent...)
	for j := 1; j < m; j++ {
		up[j] = make([]int, n)
		for i := 0; i < n; i++ {
			up[j][i] = up[j-1][up[j-1][i]]
		}
	}

	bit := make([]int, n)
	for i := 0; i < n; i++ {
		bit[i] = 1 << (s[i] - 'a')
	}

	tree := NewBinaryIndexedTree(n)
	for i := 0; i < n; i++ {
		// 在进入与离开时刻同时异或 bit[i]，维护根到节点的路径异或掩码
		tree.update(tin[i], bit[i])
		tree.update(tout[i], bit[i])
	}

	lca := func(u, v int) int {
		if depth[u] < depth[v] {
			u, v = v, u
		}
		d := depth[u] - depth[v]
		for j := 0; d > 0; j++ {
			if d&1 != 0 {
				u = up[j][u]
			}
			d >>= 1
		}
		if u == v {
			return u
		}
		for j := m - 1; j >= 0; j-- {
			if up[j][u] != up[j][v] {
				u = up[j][u]
				v = up[j][v]
			}
		}
		return parent[u]
	}

	ans := make([]bool, 0)
	for _, q := range queries {
		var op string
		var u int
		fmt.Sscanf(q, "%s %d", &op, &u)
		if op == "update" {
			var c string
			fmt.Sscanf(q, "%s %d %s", &op, &u, &c)
			y := 1 << (c[0] - 'a')
			if bit[u] != y {
				delta := bit[u] ^ y
				// 单点修改字符时，在 tin[u] 与 tout[u] 异或新旧掩码差值 delta
				tree.update(tin[u], delta)
				tree.update(tout[u], delta)
				bit[u] = y
			}
		} else {
			var v int
			fmt.Sscanf(q, "%s %d %d", &op, &u, &v)
			w := lca(u, v)
			// 路径掩码 = pref(u) ^ pref(v) ^ bit[lca]，校验是否至多 1 位为 1
			mask := tree.query(tin[u]+1) ^ tree.query(tin[v]+1) ^ bit[w]
			ans = append(ans, mask&(mask-1) == 0)
		}
	}
	return ans
}
