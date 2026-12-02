// ============================================================================
// 315. 计算右侧小于当前元素的个数 - 方法一：离散化 + 树状数组
//
// 【算法思路】
// 对于每个元素 nums[i]，需要统计其右侧严格小于它的元素数量。
// 由于元素值域可能包含负数或跨度较大，先将 nums 去重排序，映射为 1..n 的离散化排名 m[v]。
// 接着从右向左逆序遍历原数组 nums：对于当前值离散排名 x = m[nums[i]]，先执行 tree.update(x, 1) 将当前出现次数记入树状数组，再调用 tree.query(x - 1) 查询排名在 [1, x - 1]（即右侧所有已遍历元素中严格小于 nums[i]）的总个数，存入 ans[i]。
//
// 【图示推演】
// 示例：nums = [5, 2, 6, 1]
// 离散化排名：1->1, 2->2, 5->3, 6->4
// 逆序遍历：
//   i=3 (1, 排名1): update(1, 1) -> query(0) = 0 -> ans[3]=0
//   i=2 (6, 排名4): update(4, 1) -> query(3) = 1 -> ans[2]=1
//   i=1 (2, 排名2): update(2, 1) -> query(1) = 1 -> ans[1]=1
//   i=0 (5, 排名3): update(3, 1) -> query(2) = 2 -> ans[0]=2 -> 返回 [2, 1, 1, 0]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序离散化 O(n log n)，每个元素查询与单点更新树状数组各 O(log n)。
// - 空间复杂度：O(n)，离散化映射表与树状数组均占线性空间。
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
	// 树状数组单点增量更新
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

func countSmaller(nums []int) []int {
	s := make(map[int]bool)
	for _, v := range nums {
		s[v] = true
	}
	var alls []int
	for v := range s {
		alls = append(alls, v)
	}
	// 排序去重建立值域到 1-based 排名的映射
	sort.Ints(alls)
	m := make(map[int]int)
	for i, v := range alls {
		m[v] = i + 1
	}
	ans := make([]int, len(nums))
	tree := newBinaryIndexedTree(len(alls))
	for i := len(nums) - 1; i >= 0; i-- {
		x := m[nums[i]]
		// 逆序扫描将右侧元素逐步插入树状数组，并查询严格更小排名和
		tree.update(x, 1)
		ans[i] = tree.query(x - 1)
	}
	return ans
}