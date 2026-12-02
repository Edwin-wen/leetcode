// ============================================================================
// 1109. 航班预订统计 - 方法二：树状数组 + 差分思想
// 【算法思路】
// 结合差分思想与树状数组（Binary Indexed Tree）：对每条预订 [first, last, seats]，在树状数组的 first 位置单点加 seats，在 last + 1 位置单点减 seats。
// 树状数组支持 O(log n) 的单点更新与前缀和查询，最终对每个位置 i = 1..n 查询前缀和，即得到第 i 个航班的座位总数。
// 【图示推演】
// 树状数组维护差分序列（1-based）：
// update(first, +seats)   ──> 沿 x += x & -x 向上更新节点 c[x]
// update(last+1, -seats)  ──> 沿 x += x & -x 抵消区间右端之后的增量
// query(i)                ──> 沿 x -= x & -x 累加前缀和，得第 i 个航班座位数
// 【复杂度分析】
// 时间复杂度：O((m + n) log n)，其中 n 为航班数，m 为预订记录数。
// 空间复杂度：O(n)，用于存储树状数组 c。
// ============================================================================

type BinaryIndexedTree struct {
	n int
	c []int
}

func newBinaryIndexedTree(n int) *BinaryIndexedTree {
	c := make([]int, n+1)
	return &BinaryIndexedTree{n, c}
}

func (this *BinaryIndexedTree) update(x, delta int) {
	for x <= this.n {
		this.c[x] += delta
		// 沿 lowbit 向上更新父节点
		x += x & -x
	}
}

func (this *BinaryIndexedTree) query(x int) int {
	s := 0
	for x > 0 {
		s += this.c[x]
		x -= x & -x
	// 沿 lowbit 向下累加前缀和
	}
	return s
}

func corpFlightBookings(bookings [][]int, n int) []int {
	tree := newBinaryIndexedTree(n)
	for _, e := range bookings {
		first, last, seats := e[0], e[1], e[2]
		// 树状数组差分更新：first 处 +seats
		tree.update(first, seats)
		// 树状数组差分更新：last+1 处 -seats
		tree.update(last+1, -seats)
	}
	ans := make([]int, n)
	for i := range ans {
		// 查询前缀和得到第 i+1 个航班总座位数
		ans[i] = tree.query(i + 1)
	}
	return ans
}