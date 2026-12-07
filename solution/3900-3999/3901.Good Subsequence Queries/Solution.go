// ============================================================================
// 3901. 好子序列查询 - 方法一：线段树 + GCD
// 【算法思路】
// 只有 p 的倍数才能进入 GCD 恰为 p 的子序列。用线段树维护每个位置的值：若 nums[i] 是 p 的倍数则存 nums[i]，否则存 0（gcd(x, 0) = x），同时维护 p 的倍数个数 cnt。
// 每次单点更新后，若根节点全局 GCD 不等于 p 则无解；若等于 p 且 cnt < n（直接取全部 p 的倍数）或 n > 6（因值域内最多 6 个不同质因子，必可删去 1 个元素仍保持 GCD 为 p）则必有解；仅当 cnt == n 且 n <= 6 时枚举删除一个位置并用线段树查询左右区间 GCD 合并判断。
// 【图示推演】
// 以 nums = [4, 8, 12, 16], p = 2, queries = [[0, 3], [2, 6]] 为例：
//   查询 [0, 3]：nums 变为 [3, 8, 12, 16]，线段树存 [0, 8, 12, 16]，根 GCD = 4 != 2 -> 否
//   查询 [2, 6]：nums 变为 [3, 8, 6, 16]，线段树存 [0, 8, 6, 16]，根 GCD = 2 且 cnt = 3 < 4 -> 是
//   累计满足条件的查询次数为 1
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，空间复杂度：O(n)。
// ============================================================================

func gcd(a, b int) int {
	for b != 0 {
		a, b = b, a%b
	}
	return a
}

type Node struct {
	l, r int
	g    int
}

func NewNode(l, r int) *Node {
	return &Node{l: l, r: r, g: 0}
}

type SegmentTree struct {
	tr []*Node
}

func NewSegmentTree(n int) *SegmentTree {
	tree := &SegmentTree{tr: make([]*Node, n<<2)}
	tree.build(1, 1, n)
	return tree
}

func (st *SegmentTree) build(u, l, r int) {
	st.tr[u] = NewNode(l, r)
	if l == r {
		return
	}
	mid := (l + r) >> 1
	st.build(u<<1, l, mid)
	st.build(u<<1|1, mid+1, r)
}

func (st *SegmentTree) pushup(u int) {
	// 向上合并左右子区间的 GCD
	st.tr[u].g = gcd(st.tr[u<<1].g, st.tr[u<<1|1].g)
}

func (st *SegmentTree) modify(u, x, v int) {
	if st.tr[u].l == st.tr[u].r {
		st.tr[u].g = v
		return
	}
	mid := (st.tr[u].l + st.tr[u].r) >> 1
	if x <= mid {
		st.modify(u<<1, x, v)
	} else {
		st.modify(u<<1|1, x, v)
	}
	st.pushup(u)
}

func (st *SegmentTree) query(u, l, r int) int {
	if l > r {
		return 0
	}
	if st.tr[u].l >= l && st.tr[u].r <= r {
		return st.tr[u].g
	}
	mid := (st.tr[u].l + st.tr[u].r) >> 1
	if r <= mid {
		return st.query(u<<1, l, r)
	}
	if l > mid {
		return st.query(u<<1|1, l, r)
	}
	return gcd(st.query(u<<1, l, mid), st.query(u<<1|1, mid+1, r))
}

func countGoodSubseq(nums []int, p int, queries [][]int) int {
	n := len(nums)
	tree := NewSegmentTree(n)
	cnt := 0
	// 仅将 p 的倍数写入线段树，非倍数位置保持为 0
	for i, x := range nums {
		if x%p == 0 {
			tree.modify(1, i+1, x)
			cnt++
		}
	}

	ans := 0
	for _, q := range queries {
		idx, val := q[0], q[1]
		if nums[idx]%p == 0 {
			tree.modify(1, idx+1, 0)
			cnt--
		}
		if val%p == 0 {
			tree.modify(1, idx+1, val)
			cnt++
		}
		nums[idx] = val

		if tree.tr[1].g != p {
			continue
		}
		// 全局 GCD 为 p 时，若非全为倍数或 n > 6 则必存在长度 < n 的好子序列
		if cnt < n || n > 6 {
			ans++
			continue
		}
		for i := 1; i <= n; i++ {
			leftG := tree.query(1, 1, i-1)
			rightG := tree.query(1, i+1, n)
			// 当 n <= 6 且全为 p 的倍数时，枚举删除位置 i 并合并左右区间 GCD 校验
			if gcd(leftG, rightG) == p {
				ans++
				break
			}
		}
	}
	return ans
}