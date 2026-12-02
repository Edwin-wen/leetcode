// ============================================================================
// 1626. 无矛盾的最佳球队 - 方法二：排序 + 树状数组
// 【算法思路】
// 与方法一相同，先将球员按 (score, age) 升序排序，问题转化为求年龄不超过当前球员 age 的历史最大总分，再加上当前 score。
// 利用树状数组（BIT）按年龄下标维护前缀最大值：对每位球员，先查询 query(age) 得到年龄 <= age 的最大得分，再加上 score 后通过 update(age, val) 更新树状数组，最终返回 query(max_age)。
// 【图示推演】
// 以排序后 arr = [(4,2), (5,1), (5,1), (6,2)] 为例：
// (4,2): query(2)=0 -> update(2, 4)
// (5,1): query(1)=0 -> update(1, 5)；(5,1): query(1)=5 -> update(1, 10)
// (6,2): query(2)=10 -> update(2, 16) -> 最终 query(2) = 16
// 【复杂度分析】
// 时间复杂度：O(n (log n + log m))，其中 m 为最大年龄，每次查询与更新耗时 O(log m)。
// 空间复杂度：O(n + m)，存储排序数组与树状数组。
// ============================================================================

type BinaryIndexedTree struct {
	n int
	c []int
}

func newBinaryIndexedTree(n int) *BinaryIndexedTree {
	c := make([]int, n+1)
	return &BinaryIndexedTree{n, c}
}

func (this *BinaryIndexedTree) update(x, val int) {
	for x <= this.n {
		// 树状数组沿父节点链更新前缀最大值
		this.c[x] = max(this.c[x], val)
		x += x & -x
	}
}

func (this *BinaryIndexedTree) query(x int) int {
	s := 0
	for x > 0 {
		// 查询 [1, x] 区间内的最大得分
		s = max(s, this.c[x])
		x -= x & -x
	}
	return s
}

func bestTeamScore(scores []int, ages []int) int {
	n := len(ages)
	arr := make([][2]int, n)
	m := 0
	for i, age := range ages {
		m = max(m, age)
		arr[i] = [2]int{scores[i], age}
	}
	sort.Slice(arr, func(i, j int) bool {
		a, b := arr[i], arr[j]
		return a[0] < b[0] || a[0] == b[0] && a[1] < b[1]
	})
	tree := newBinaryIndexedTree(m)
	for _, x := range arr {
		// 用 query(age) + score 更新当前年龄对应的最优得分
		tree.update(x[1], x[0]+tree.query(x[1]))
	}
	return tree.query(m)
}