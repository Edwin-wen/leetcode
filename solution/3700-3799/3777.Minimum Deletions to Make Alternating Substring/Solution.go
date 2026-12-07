// ============================================================================
// 3777. 使子字符串变交替的最少删除次数 - 方法一：树状数组
// 【算法思路】
// 子串 s[l..r] 变为交替串所需的最少删除次数，等于区间内相邻字符相等的对数。
// 构造辅助数组 nums，其中 nums[i] = 1 表示 s[i] == s[i-1]（i >= 1），否则为 0；用树状数组维护 nums 的前缀和。
// 单点翻转 s[j] 时，仅会改变 j 与 j-1、j+1 与 j 的相等关系，因此翻转 nums[j] 和 nums[j+1] 并在树状数组中做单点增量更新；区间查询直接返回 [l+1, r] 的区间和。
// 【图示推演】
// 以 s = 「ABA」, queries = [[2,1,2], [1,1], [2,0,2]] 为例：
// 初始 nums = [0, 0, 0]（无相邻相等）
// 查询 [2, 1, 2]: sum(nums[2..2]) = 0
// 修改 [1, 1]: s 变为 「AAA」，翻转 nums[1] 和 nums[2] -> nums = [0, 1, 1]
// 查询 [2, 0, 2]: sum(nums[1..2]) = 1 + 1 = 2
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，建树和每次修改/查询均为 O(log n)，其中 n 为字符串长度，q 为查询次数。
// 空间复杂度：O(n)，用于存储辅助数组 nums 和树状数组。
// ============================================================================

type binaryIndexedTree struct {
	n int
	c []int
}

func newBinaryIndexedTree(n int) *binaryIndexedTree {
	return &binaryIndexedTree{
		n: n,
		c: make([]int, n+1),
	}
}

// 树状数组单点增量更新
func (bit *binaryIndexedTree) update(x, delta int) {
	for x <= bit.n {
		bit.c[x] += delta
		x += x & -x
	}
}

func (bit *binaryIndexedTree) query(x int) int {
	s := 0
	for x > 0 {
		s += bit.c[x]
		x -= x & -x
	}
	return s
}

func minDeletions(s string, queries [][]int) []int {
	n := len(s)
	nums := make([]int, n)
	bit := newBinaryIndexedTree(n)

	for i := 1; i < n; i++ {
		// 初始化相邻相等标记数组 nums 及树状数组
		if s[i] == s[i-1] {
			nums[i] = 1
			bit.update(i+1, 1)
		}
	}

	ans := make([]int, 0)

	for _, q := range queries {
		if q[0] == 1 {
			j := q[1]

			// 翻转 s[j] 导致 nums[j] 取反，同步更新树状数组
			delta := (nums[j] ^ 1 - nums[j])
			nums[j] ^= 1
			bit.update(j+1, delta)

			if j+1 < n {
				delta = (nums[j+1] ^ 1 - nums[j+1])
				nums[j+1] ^= 1
				bit.update(j+2, delta)
			}
		} else {
			l, r := q[1], q[2]
			// 利用前缀和差分求出区间 [l+1, r] 内的相邻相等对数
			ans = append(ans, bit.query(r+1)-bit.query(l+1))
		}
	}

	return ans
}
