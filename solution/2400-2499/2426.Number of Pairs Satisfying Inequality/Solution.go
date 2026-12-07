// ============================================================================
// 2426. 满足不等式的数对数目 - 方法一：树状数组
//
// 【题目描述】
// 给你两个下标从 0 开始的整数数组 nums1 和 nums2 ，两个数组的大小都为 n ，同时给你一个整数 diff ，统计满足以下条件的 数对 (i, j) ：
//
// - 0 <= i < j <= n - 1 且
//
// - nums1[i] - nums1[j] <= nums2[i] - nums2[j] + diff.
//
// 请你返回满足条件的 数对数目 。
//
// 示例 1：
//
// 输入：nums1 = [3,2,5], nums2 = [2,2,1], diff = 1
// 输出：3
// 解释：
// 总共有 3 个满足条件的数对：
// 1. i = 0, j = 1：3 - 2 <= 2 - 2 + 1 。因为 i < j 且 1 <= 1 ，这个数对满足条件。
// 2. i = 0, j = 2：3 - 5 <= 2 - 1 + 1 。因为 i < j 且 -2 <= 2 ，这个数对满足条件。
// 3. i = 1, j = 2：2 - 5 <= 2 - 1 + 1 。因为 i < j 且 -3 <= 2 ，这个数对满足条件。
// 所以，我们返回 3 。
//
// 示例 2：
//
// 输入：nums1 = [3,-1], nums2 = [-2,2], diff = -1
// 输出：0
// 解释：
// 没有满足条件的任何数对，所以我们返回 0 。
//
// 提示：
//
// - n == nums1.length == nums2.length
//
// - 2 <= n <= 10^5
//
// - -10^4 <= nums1[i], nums2[i] <= 10^4
//
// - -10^4 <= diff <= 10^4
//
// 【算法思路】
// 将原不等式 nums1[i] - nums1[j] <= nums2[i] - nums2[j] + diff 移项变形为 (nums1[i] - nums2[i]) <= (nums1[j] - nums2[j]) + diff。
// 令 v[k] = nums1[k] - nums2[k]，问题转化为统计满足 i < j 且 v[i] <= v[j] + diff 的数对 (i, j) 个数。
// 由于元素值域在 [-10^4, 10^4]，v[k] + diff 在 [-30000, 30000]，加上偏移量 40000 映射到正整数下标后，用树状数组动态维护已遍历的 v[i] 频次，边查询前缀和边单点更新。
//
// 【图示推演】
// 示例: nums1 = [3, 2, 5], nums2 = [2, 2, 1], diff = 1
// 计算差值 v[k] = nums1[k] - nums2[k] -> v = [1, 0, 4]
// j=0, v=1: 查询 <= 1+1=2 的个数 -> 0; 插入 1 -> 树状数组: {1}
// j=1, v=0: 查询 <= 0+1=1 的个数 -> 1; 插入 0 -> 树状数组: {0, 1}
// j=2, v=4: 查询 <= 4+1=5 的个数 -> 2; 插入 4 -> 累计答案 = 0+1+2 = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，其中 n 为数组长度，M = 10^5 为值域平移后的树状数组大小。
// - 空间复杂度：O(M)，树状数组占用固定大小空间。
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
	// 单点更新树状数组，沿 lowbit 向上维护区间和
	for x <= this.n {
		this.c[x] += delta
		x += this.lowbit(x)
	}
}

func (this *BinaryIndexedTree) query(x int) int {
	s := 0
	// 查询不超过 x 的前缀频次之和
	for x > 0 {
		s += this.c[x]
		x -= this.lowbit(x)
	}
	return s
}

func numberOfPairs(nums1 []int, nums2 []int, diff int) int64 {
	tree := newBinaryIndexedTree(100000)
	ans := 0
	for i := range nums1 {
		v := nums1[i] - nums2[i]
		// 加上偏移量 40000 后查询满足 v[i] <= v + diff 的左侧元素数
		ans += tree.query(v + diff + 40000)
		// 将当前 v 平移后插入树状数组
		tree.update(v+40000, 1)
	}
	return int64(ans)
}