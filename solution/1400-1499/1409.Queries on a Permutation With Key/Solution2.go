// ============================================================================
// 1409. 查询带键的排列 - 方法二：树状数组
// 【算法思路】
// 开辟长度为 m + n 的虚拟位置空间，初始将 1..m 依次放置在后半段下标 [n+1, n+m]，并用 pos[v] 记录元素 v 当前所在位置，树状数组维护每个位置是否被占用（1 表示有元素，0 表示空）。
// 处理第 i 次查询 v 时：先在旧位置 j = pos[v] 置 0（update(j, -1)），此时前缀和 query(j) 恰好等于 v 左侧的元素个数（即 0-based 下标）；再将 v 搬移到前半段预留空位 n - i（pos[v] = n - i 并 update(n - i, 1)）。
// 【图示推演】
// 以 queries = [3, 1], m = 3, n = 2 为例，空间大小 5：
// 初始：[_, _, 1, 2, 3]，pos={1:3, 2:4, 3:5}
// i=0 查 3 (j=5)：删位置 5，query(5)=2；搬到 n-0=2 -> [_, 3, 1, 2, _]
// i=1 查 1 (j=3)：删位置 3，query(3)=1；搬到 n-1=1 -> [1, 3, _, 2, _]
// 返回 [2, 1]
// 【复杂度分析】
// 时间复杂度：O((m + n) log(m + n))；空间复杂度：O(m + n)。
// ============================================================================

type BinaryIndexedTree struct {
	n int
	c []int
}

func newBinaryIndexedTree(n int) *BinaryIndexedTree {
	c := make([]int, n+1)
	return &BinaryIndexedTree{n, c}
}

func (this *BinaryIndexedTree) lowbit(x int) int {
	return x & -x
}

func (this *BinaryIndexedTree) update(x, delta int) {
	for x <= this.n {
		this.c[x] += delta
		x += this.lowbit(x)
	}
}

func (this *BinaryIndexedTree) query(x int) int {
	s := 0
	for x > 0 {
		s += this.c[x]
		x -= this.lowbit(x)
	}
	return s
}

func processQueries(queries []int, m int) []int {
	n := len(queries)
	pos := make([]int, m+1)
	tree := newBinaryIndexedTree(m + n)
	for i := 1; i <= m; i++ {
		// 将初始排列放在虚拟空间后半段 [n+1, n+m]
		pos[i] = n + i
		tree.update(n+i, 1)
	}
	ans := []int{}
	for i, v := range queries {
		j := pos[v]
		// 移除旧位置占用，前缀和 query(j) 即为左侧元素个数
		tree.update(j, -1)
		ans = append(ans, tree.query(j))
		// 将当前元素搬移到前半段新空位 n - i
		pos[v] = n - i
		tree.update(n-i, 1)
	}
	return ans
}