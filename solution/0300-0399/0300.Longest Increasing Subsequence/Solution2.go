// ============================================================================
// 300. 最长递增子序列 - 方法二：离散化 + 树状数组维护前缀最大值
//
// 【题目描述】
// 给你一个整数数组 nums ，找到其中最长严格递增子序列的长度。
//
// 子序列 是由数组派生而来的序列，删除（或不删除）数组中的元素而不改变其余元素的顺序。例如，[3,6,2,7] 是数组 [0,3,1,6,2,2,7] 的子序列。
//
// 示例 1：
//
// 输入：nums = [10,9,2,5,3,7,101,18]
// 输出：4
// 解释：最长递增子序列是 [2,3,7,101]，因此长度为 4 。
//
// 示例 2：
//
// 输入：nums = [0,1,0,3,2,3]
// 输出：4
//
// 示例 3：
//
// 输入：nums = [7,7,7,7,7,7,7]
// 输出：1
//
// 提示：
//
// - 1 <= nums.length <= 2500
//
// - -10^4 <= nums[i] <= 10^4
//
// 进阶：
//
// - 你能将算法的时间复杂度降低到 O(n log(n)) 吗?
//
// 【算法思路】
// 方法一的瓶颈在于每次需要 O(n) 扫描左侧所有小于 nums[i] 的元素。如果把数组元素排序去重后离散化为 1..m 的整数秩，则「查询左侧所有比 x 小的元素的最大 DP 值」等价于查询树状数组上的前缀最大值 query(rank(x) - 1)。
// 树状数组（Binary Indexed Tree）每个节点维护区间最大值：update(x, v) 沿 x += lowbit(x) 向上更新最大值；query(x) 沿 x -= lowbit(x) 向前合并最大值。
// 按原数组顺序遍历每个 x：先查询 t = tree.query(rank - 1) + 1，再执行 tree.update(rank, t) 写入当前值，最终 tree.query(m) 即为全局最长递增子序列长度。
//
// 【图示推演】
// 示例：nums = [10, 9, 2, 5, 3, 7]
// 排序去重 s = [2, 3, 5, 7, 9, 10] -> 离散化秩依次为 1..6
// 遍历 nums：
//   10(秩6) -> query(5)+1=1 -> update(6, 1)
//    9(秩5) -> query(4)+1=1 -> update(5, 1)
//    2(秩1) -> query(0)+1=1 -> update(1, 1)
//    5(秩3) -> query(2)+1=2 -> update(3, 2)
//    3(秩2) -> query(1)+1=2 -> update(2, 2)
//    7(秩4) -> query(3)+1=3 -> update(4, 3) -> query(6)=3
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，离散化排序 O(n log n)，每个元素执行一次二分与树状数组查询更新各 O(log n)。
// - 空间复杂度：O(n)，离散化数组 s 与树状数组 c 均为线性空间。
// ============================================================================

type BinaryIndexedTree struct {
	n int
	c []int
}

func newBinaryIndexedTree(n int) *BinaryIndexedTree {
	return &BinaryIndexedTree{n, make([]int, n+1)}
}

func (bit *BinaryIndexedTree) update(x, v int) {
	// 树状数组单点取 max 更新，向上覆盖相关管辖区间
	for x <= bit.n {
		bit.c[x] = max(bit.c[x], v)
		x += x & -x
	}
}

func (bit *BinaryIndexedTree) query(x int) int {
	mx := 0
	// 前缀最大值查询：累加合并管辖区间最大值
	for x > 0 {
		mx = max(mx, bit.c[x])
		x -= x & -x
	}
	return mx
}

func lengthOfLIS(nums []int) int {
	n := len(nums)
	s := make([]int, n)
	copy(s, nums)
	// 对原数组拷贝排序并原地去重，得到离散化字典 s[:m]
	sort.Ints(s)
	m := 0
	for i, x := range s {
		if i == 0 || x != s[i-1] {
			s[m] = x
			m++
		}
	}
	tree := newBinaryIndexedTree(m)
	for _, x := range nums {
		// 二分求离散排名，查询小于 x 的最大长度后更新当前位置
		x = sort.SearchInts(s[:m], x) + 1
		t := tree.query(x-1) + 1
		tree.update(x, t)
	}
	return tree.query(m)
}