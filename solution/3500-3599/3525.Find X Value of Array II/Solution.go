// ============================================================================
// 3525. 求出数组的 X 值 II - 方法一：线段树
// 【算法思路】
// 每次查询先持久化修改 nums[index] = value，再强制移除前缀 nums[0..start-1]，之后可移除任意后缀，因此等价于统计区间 [start, n-1] 中有多少非空前缀的乘积模 k 等于 x。
// 由于 k <= 5 且支持单点修改与区间查询，使用线段树维护每个区间的信息：prod 表示整个区间的元素乘积模 k，cnt[r] 表示该区间内乘积模 k 为 r 的非空前缀个数。
// 合并左右子区间 a 和 b 时：c.prod = (a.prod * b.prod) % k；左区间前缀直接继承 a.cnt，跨过左区间到达右区间的前缀则将 b.cnt[r] 累加到 c.cnt[(a.prod * r) % k]。
// 【图示推演】
// 设 k = 3，左区间 a = [1, 2] (prod=2, cnt=[0,1,1])，右区间 b = [2, 4] (prod=2, cnt=[0,0,2])：
// 1. 合并整段乘积：c.prod = (2 * 2) % 3 = 1
// 2. 继承左段前缀：c.cnt = [0, 1, 1]
// 3. 合并右段前缀：r=2 时 (2 * 2) % 3 = 1，c.cnt[1] += b.cnt[2](2) -> c.cnt = [0, 3, 1]
// 4. 查询 [start+1, n] 后直接读取返回结点的 cnt[x] 即可
// 【复杂度分析】
// 时间复杂度：O((n + q) * k * log n)，建树 O(n * k)，每次修改与查询耗时 O(k * log n)。
// 空间复杂度：O(n * k)，线段树节点数组占用 4n 个节点。
// ============================================================================

type node struct {
	l, r, prod int
	cnt        []int
}

type segmentTree struct {
	k  int
	tr []*node
}

func newSegmentTree(nums []int, k int) *segmentTree {
	n := len(nums)
	tr := make([]*node, n<<2)
	t := &segmentTree{k, tr}
	t.build(1, 1, n, nums)
	return t
}

// 合并左右子区间信息：整段乘积相乘，右段前缀乘左段总积后累加
func (t *segmentTree) merge(a, b *node) *node {
	c := &node{prod: a.prod * b.prod % t.k, cnt: make([]int, t.k)}
	copy(c.cnt, a.cnt)
	for r, v := range b.cnt {
		// 将右区间前缀余数 r 映射为 (a.prod * r) % k 并累加
		c.cnt[a.prod*r%t.k] += v
	}
	return c
}

func (t *segmentTree) pushup(u int) {
	p := t.merge(t.tr[u<<1], t.tr[u<<1|1])
	t.tr[u].prod = p.prod
	copy(t.tr[u].cnt, p.cnt)
}

func (t *segmentTree) build(u, l, r int, nums []int) {
	t.tr[u] = &node{l: l, r: r, prod: 1, cnt: make([]int, t.k)}
	if l == r {
		v := nums[l-1] % t.k
		t.tr[u].prod = v
		t.tr[u].cnt[v] = 1
		return
	}
	mid := (l + r) >> 1
	t.build(u<<1, l, mid, nums)
	t.build(u<<1|1, mid+1, r, nums)
	t.pushup(u)
}

func (t *segmentTree) modify(u, x, v int) {
	if t.tr[u].l == t.tr[u].r {
		// 叶子节点单点更新，重置乘积与余数计数切片
		v %= t.k
		t.tr[u].prod = v
		for i := range t.tr[u].cnt {
			t.tr[u].cnt[i] = 0
		}
		t.tr[u].cnt[v] = 1
		return
	}
	mid := (t.tr[u].l + t.tr[u].r) >> 1
	if x <= mid {
		t.modify(u<<1, x, v)
	} else {
		t.modify(u<<1|1, x, v)
	}
	t.pushup(u)
}

func (t *segmentTree) query(u, l, r int) *node {
	if t.tr[u].l >= l && t.tr[u].r <= r {
		return t.tr[u]
	}
	mid := (t.tr[u].l + t.tr[u].r) >> 1
	if r <= mid {
		return t.query(u<<1, l, r)
	}
	if l > mid {
		return t.query(u<<1|1, l, r)
	}
	return t.merge(t.query(u<<1, l, r), t.query(u<<1|1, l, r))
}

func resultArray(nums []int, k int, queries [][]int) []int {
	n := len(nums)
	tree := newSegmentTree(nums, k)
	ans := make([]int, len(queries))
	for i, q := range queries {
		tree.modify(1, q[0]+1, q[1])
		// 查询区间 [start+1, n] 合并结果的 cnt[q[3]]
		ans[i] = tree.query(1, q[2]+1, n).cnt[q[3]]
	}
	return ans
}
