// ============================================================================
// 3072. 将元素分配到两个数组中 II - 方法一：离散化 + 树状数组
//
// 【算法思路】
// 1. 需要动态查询 arr1 和 arr2 中严格大于 x 的元素个数，等价于「数组当前长度 - 小于等于 x 的元素个数」。
// 2. 由于 nums[i] 数值范围大，先排序离散化，将每个元素映射到 1..n 的下标；再用两棵树状数组 tree1、tree2 分别维护 arr1、arr2 中各离散值的频次前缀和。
// 3. 遍历 nums[2..n-1]，二分求离散下标，查出两数组严格大于当前值的个数 a 和 b，按规则（比 a/b，平局比长度，再平局放 arr1）追加并更新对应树状数组，最后拼接返回。
//
// 【图示推演】
// 以 nums = [2, 1, 3, 3] 为例，排序后 st = [1, 2, 3, 3]：
// 初始：arr1 = [2] (tree1 含 2), arr2 = [1] (tree2 含 1)
// x = 3：a = 1 - query1(3) = 0, b = 1 - query2(3) = 0，长度相等 -> 入 arr1 = [2, 3]
// x = 3：a = 2 - query1(3) = 0, b = 1 - query2(3) = 0，len(arr1) > len(arr2) -> 入 arr2 = [1, 3]
// 拼接 arr1 + arr2 = [2, 3, 1, 3]。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组 nums 的长度，排序、二分及树状数组单次操作均为 O(log n)。
// 空间复杂度：O(n)，用于存储离散化数组、两棵树状数组及结果数组。
// ============================================================================

type BinaryIndexedTree struct {
	n int
	c []int
}

func NewBinaryIndexedTree(n int) *BinaryIndexedTree {
	return &BinaryIndexedTree{n: n, c: make([]int, n+1)}
}

func (bit *BinaryIndexedTree) update(x, delta int) {
	// 树状数组单点更新，沿 lowbit 向上维护
	for ; x <= bit.n; x += x & -x {
		bit.c[x] += delta
	}
}

func (bit *BinaryIndexedTree) query(x int) int {
	s := 0
	// 树状数组前缀和查询，统计小于等于 x 的元素个数
	for ; x > 0; x -= x & -x {
		s += bit.c[x]
	}
	return s
}

func resultArray(nums []int) []int {
	st := make([]int, len(nums))
	copy(st, nums)
	sort.Ints(st)
	n := len(st)
	tree1 := NewBinaryIndexedTree(n + 1)
	tree2 := NewBinaryIndexedTree(n + 1)
	tree1.update(sort.SearchInts(st, nums[0])+1, 1)
	tree2.update(sort.SearchInts(st, nums[1])+1, 1)
	arr1 := []int{nums[0]}
	arr2 := []int{nums[1]}
	for _, x := range nums[2:] {
		// 二分获取当前元素的 1-based 离散化下标
		i := sort.SearchInts(st, x) + 1
		// 计算 arr1 与 arr2 中严格大于 x 的元素数量
		a := len(arr1) - tree1.query(i)
		b := len(arr2) - tree2.query(i)
		if a > b {
			arr1 = append(arr1, x)
			tree1.update(i, 1)
		} else if a < b {
			arr2 = append(arr2, x)
			tree2.update(i, 1)
		} else if len(arr1) <= len(arr2) {
			arr1 = append(arr1, x)
			tree1.update(i, 1)
		} else {
			arr2 = append(arr2, x)
			tree2.update(i, 1)
		}
	}
	arr1 = append(arr1, arr2...)
	return arr1
}