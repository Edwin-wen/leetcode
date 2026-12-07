// ============================================================================
// 493. 翻转对 - 方法二：离散化 + 树状数组
//
// 【题目描述】
// 给定一个数组 nums ，如果 i < j 且 nums[i] > 2*nums[j] 我们就将 (i, j) 称作一个重要翻转对。
//
// 你需要返回给定数组中的重要翻转对的数量。
//
// 示例 1:
//
// 输入: [1,3,2,3,1]
// 输出: 2
//
// 示例 2:
//
// 输入: [2,4,3,5,1]
// 输出: 3
//
// 注意:
//
// - 给定数组的长度不会超过50000。
//
// - 输入数组中的所有数字都在32位整数的表示范围内。
//
// 【算法思路】
// 将原数组所有元素 nums[i] 及其二倍值 2 * nums[i] 一起收集去重并排序，映射到 1..M 的离散化排名。
// 从右向左遍历数组：先查询树状数组中严格小于 nums[i] 的离散下标前缀和（即右侧已插入元素中满足 2 * nums[j] < nums[i] 的个数），再将当前元素的 2 * nums[i] 对应下标单点加一。
//
// 【图示推演】
// 以 nums = [1, 3, 2, 3, 1] 为例，离散化集合 {1, 2, 3, 4, 6} -> 排名 1..5：
// 从右往左：i=4(1) 查 <1 得 0，插入 2(rank=2)
// i=3(3) 查 <=rank(3)-1 得 1 对(即 2<3)，插入 6(rank=5)
// 依此类推累计右侧满足 2*nums[j] < nums[i] 的所有 j
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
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

func reversePairs(nums []int) int {
	s := make(map[int]bool)
	// 收集原值与二倍值去重排序，构造离散化排名表
	for _, num := range nums {
		s[num] = true
		s[num*2] = true
	}
	var alls []int
	for num := range s {
		alls = append(alls, num)
	}
	sort.Ints(alls)
	m := make(map[int]int)
	for i, num := range alls {
		m[num] = i + 1
	}
	tree := newBinaryIndexedTree(len(m))
	ans := 0
	// 倒序遍历时先查询严格小于 nums[i] 的前缀计数
	for i := len(nums) - 1; i >= 0; i-- {
		ans += tree.query(m[nums[i]] - 1)
		// 随后把 2 * nums[i] 的离散下标计数加一
		tree.update(m[nums[i]*2], 1)
	}
	return ans
}