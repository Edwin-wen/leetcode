// ============================================================================
// 4051. 统计遥远子数组的数目 - 方法一：前缀和 + 树状数组
// 【算法思路】
// 利用补集思想：总非空子数组数为 n*(n+1)/2，统计不满足遥远条件的子数组，即 |s[R] - s[L] - goal| < k，等价于 s[L] 落在闭区间 [s[R] - goal - k + 1, s[R] - goal + k - 1]。
// 将前缀和数组排序用于离散化，从左到右枚举前缀和 v = s[R]：先用二分定位区间边界 [l, r]，在树状数组中查询已插入前缀和落在该区间内的数量并从答案中减去，再将 v 插入树状数组。
// 【图示推演】
// 示例: nums = [1, 2, 1], goal = 4, k = 1, 总子数组数 = 3*4/2 = 6
// 前缀和 s = [0, 1, 3, 4], 排序离散化 st = [0, 1, 3, 4]
// v=0: 查 [-4,-4] 得0, 插入0 | v=1: 查 [-3,-3] 得0, 插入1
// v=3: 查 [-1,-1] 得0, 插入3 | v=4: 查 [0,0] 得1 (s[0]=0), ans=6-1=5, 插入4
// 不遥远子数组仅 [1,2,1] (和为4, |4-4|=0<1), 最终返回 5
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================

type BinaryIndexedTree struct {
	n int
	c []int
}

func NewBinaryIndexedTree(n int) *BinaryIndexedTree {
	return &BinaryIndexedTree{
		n: n,
		c: make([]int, n+1),
	}
}

// 树状数组单点增量更新，沿 lowbit 向上维护
func (t *BinaryIndexedTree) update(x, delta int) {
	for x <= t.n {
		t.c[x] += delta
		x += x & -x
	}
}

// 树状数组前缀和查询，沿 lowbit 向下汇总
func (t *BinaryIndexedTree) query(x int) int {
	s := 0
	for x > 0 {
		s += t.c[x]
		x -= x & -x
	}
	return s
}

func distantSubarrays(nums []int, goal int, k int) int64 {
	n := len(nums)
	s := make([]int, n+1)

	for i, x := range nums {
		s[i+1] = s[i] + x
	}

	st := append([]int(nil), s...)
	sort.Ints(st)

	// 初始化为非空子数组总数 n*(n+1)/2
	ans := n * (n + 1) / 2
	bit := NewBinaryIndexedTree(len(st) + 1)

	for _, v := range s {
		// 求不遥远条件对应的左端前缀和目标区间 [a, b]
		a := v - goal - k + 1
		b := v - goal + k - 1

		l := sort.SearchInts(st, a) + 1
		r := sort.SearchInts(st, b+1)

		if l <= r {
			// 从总数中减去落在 [l, r] 内的不合法左端点个数
			ans -= bit.query(r) - bit.query(l-1)
		}

		// 将当前前缀和 v 的离散化位置加入树状数组
		bit.update(sort.SearchInts(st, v)+1, 1)
	}

	return int64(ans)
}
