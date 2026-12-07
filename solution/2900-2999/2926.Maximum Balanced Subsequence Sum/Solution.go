// ============================================================================
// 2926. 平衡子序列的最大和 - 方法一：动态规划 + 离散化树状数组
//
// 【算法思路】
// 平衡条件 nums[i] - nums[j] >= i - j 可移项转化为 nums[i] - i >= nums[j] - j。令 arr[i] = nums[i] - i，问题等价于在 arr 上选出非递减子序列，使其对应的 nums 元素和最大。
// 设 f[i] 为以 i 结尾的平衡子序列最大和，则 f[i] = max(max_{j < i, arr[j] <= arr[i]} f[j], 0) + nums[i]。对 arr 排序去重离散化后，用维护前缀最大值的树状数组在 O(log n) 内完成查询与更新，最终查询整个值域最大值即可。
//
// 【图示推演】
// 以 nums = [3, 3, 5, 6] 为例，arr[i] = nums[i] - i = [3, 2, 3, 3]：
//   离散化 s = [2, 3]（名次 2->1, 3->2）：
//   i=0 (x=3, rank=2): query(2)=-inf -> v=0+3=3,  update(2, 3)
//   i=1 (x=3, rank=1): query(1)=-inf -> v=0+3=3,  update(1, 3)
//   i=2 (x=5, rank=2): query(2)=3    -> v=3+5=8,  update(2, 8)
//   i=3 (x=6, rank=2): query(2)=8    -> v=8+6=14, update(2, 14)
//   最终 query(2) = 14
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，排序离散化与 n 次树状数组操作均耗时 O(n log n)。
// 空间复杂度：O(n)，用于存储离散化数组和树状数组。
// ============================================================================

const inf int = 1e18

type BinaryIndexedTree struct {
	n int
	c []int
}

func NewBinaryIndexedTree(n int) BinaryIndexedTree {
	c := make([]int, n+1)
	for i := range c {
		c[i] = -inf
	}
	return BinaryIndexedTree{n: n, c: c}
}

func (bit *BinaryIndexedTree) update(x, v int) {
	for x <= bit.n {
		bit.c[x] = max(bit.c[x], v)
		x += x & -x
	}
}

func (bit *BinaryIndexedTree) query(x int) int {
	mx := -inf
	for x > 0 {
		mx = max(mx, bit.c[x])
		x -= x & -x
	}
	return mx
}

func maxBalancedSubsequenceSum(nums []int) int64 {
	n := len(nums)
	arr := make([]int, n)
	for i, x := range nums {
		// 移项构造 arr[i] = nums[i] - i，将平衡条件转化为非递减
		arr[i] = x - i
	}
	sort.Ints(arr)
	m := 0
	for i, x := range arr {
		if i == 0 || x != arr[i-1] {
			arr[m] = x
			m++
		}
	}
	arr = arr[:m]
	tree := NewBinaryIndexedTree(m)
	for i, x := range nums {
		// 二分查找当前 arr[i] 对应的离散化名次（1-based）
		j := sort.SearchInts(arr, x-i) + 1
		// 查询 arr <= arr[i] 的最大前缀和（负值则舍弃另起炉灶），加上 nums[i]
		v := max(tree.query(j), 0) + x
		tree.update(j, v)
	}
	// 全局最大平衡子序列和即为整个值域的前缀最大值
	return int64(tree.query(m))
}