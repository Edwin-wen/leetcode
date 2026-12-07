// ============================================================================
// 327. 区间和的个数 - 方法一：前缀和 + 离散化 + 树状数组
//
// 【题目描述】
// 给你一个整数数组 nums 以及两个整数 lower 和 upper 。求数组中，值位于范围 [lower, upper] （包含 lower 和 upper）之内的 区间和的个数 。
//
// 区间和 S(i, j) 表示在 nums 中，位置从 i 到 j 的元素之和，包含 i 和 j (i ≤ j)。
//
// 示例 1：
//
// 输入：nums = [-2,5,-1], lower = -2, upper = 2
// 输出：3
// 解释：存在三个区间：[0,0]、[2,2] 和 [0,2] ，对应的区间和分别是：-2 、-1 、2 。
//
// 示例 2：
//
// 输入：nums = [0], lower = 0, upper = 0
// 输出：1
//
// 提示：
//
// - 1
//
// - -2^31
//
// - -10^5
//
// - 题目数据保证答案是一个 32 位 的整数
//
// 【算法思路】
// 设 s[i] 为前 i 个元素的前缀和（s[0] = 0），则区间 [i, j] 的和为 s[j+1] - s[i]。
// 要求 lower <= s[j+1] - s[i] <= upper，等价于对当前前缀和 x = s[j+1]，统计此前已出现的前缀和 s[i] 中有多少个落在区间 [x - upper, x - lower] 内。
// 由于前缀和数值范围较大，将所有 s[i]、s[i] - lower 和 s[i] - upper 一并排序去重离散化；随后按顺序扫描每个前缀和 x：先在树状数组中查询区间 [x - upper, x - lower] 的频次累加到答案，再将 x 对应的离散位置频次加 1。
//
// 【图示推演】
// 以 nums = [-2, 5, -1], lower = -2, upper = 2 为例：
//   前缀和数组 s = [0, -2, 3, 2]
//   扫描 x = 0 : 查询 [-2, 2] 频次 0; 插入 0
//   扫描 x = -2: 查询 [-4, 0] 频次 1 (含 0); 插入 -2
//   扫描 x = 3 : 查询 [1, 5]  频次 0; 插入 3
//   扫描 x = 2 : 查询 [0, 4]  频次 2 (含 0, 3); 插入 2 -> 累计 1 + 2 = 3
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，离散化排序与 n 次树状数组更新/查询均耗时 O(n log n)。
// 空间复杂度：O(n)，用于前缀和、离散化数组与树状数组。
// ============================================================================

type BinaryIndexedTree struct {
	n int
	c []int
}

func newBinaryIndexedTree(n int) *BinaryIndexedTree {
	c := make([]int, n+1)
	return &BinaryIndexedTree{n, c}
}

// 树状数组单点增加 delta
func (this *BinaryIndexedTree) update(x, delta int) {
	for x <= this.n {
		this.c[x] += delta
		x += x & -x
	}
}

// 树状数组求 [1, x] 前缀计数和
func (this *BinaryIndexedTree) query(x int) int {
	s := 0
	for x > 0 {
		s += this.c[x]
		x -= x & -x
	}
	return s
}

func countRangeSum(nums []int, lower int, upper int) (ans int) {
	n := len(nums)
	s := make([]int, n+1)
	// 构建前缀和切片 s
	for i, x := range nums {
		s[i+1] = s[i] + x
	}
	arr := make([]int, (n+1)*3)
	// 汇总所有前缀和及上下界偏移量以便排序去重离散化
	for i, j := 0, 0; i <= n; i, j = i+1, j+3 {
		arr[j] = s[i]
		arr[j+1] = s[i] - lower
		arr[j+2] = s[i] - upper
	}
	sort.Ints(arr)
	m := 0
	for i := range arr {
		if i == 0 || arr[i] != arr[i-1] {
			arr[m] = arr[i]
			m++
		}
	}
	arr = arr[:m]
	tree := newBinaryIndexedTree(m)
	// 先查询合法历史前缀和数量，再将当前前缀和写入树状数组
	for _, x := range s {
		l := sort.SearchInts(arr, x-upper) + 1
		r := sort.SearchInts(arr, x-lower) + 1
		ans += tree.query(r) - tree.query(l-1)
		tree.update(sort.SearchInts(arr, x)+1, 1)
	}
	return
}