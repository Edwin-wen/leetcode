// ============================================================================
// 4013. 按奇偶比统计子数组 II - 方法一：前缀和 + 树状数组
// 【算法思路】
// 条件 y > 0 且 x/y <= a/b 等价于 a*y - b*x >= 0（全偶数子数组 y=0 时该式为 -b*x < 0 自动排除）。将奇数映射为 +a、偶数映射为 -b，问题转化为统计前缀和满足 s[L] <= s[R] (L < R) 的下标对数。
// 对前缀和数组 s 离散化后，从左到右遍历 s，用树状数组查询已出现且不超过当前离散排名 x 的个数并累加，再将 x 插入树状数组。
// 【图示推演】
// nums = [1, 2, 1, 2], a = 3, b = 2 -> 映射 arr = [+3, -2, +3, -2]
// 前缀和 s = [0, 3, 1, 4, 2] -> 离散化排名: 0->1, 1->2, 2->3, 3->4, 4->5
// 遍历 s: 0(查<=1得0), 3(查<=4得1), 1(查<=2得1), 4(查<=5得3), 2(查<=3得2)
// 累计答案 = 0 + 1 + 1 + 3 + 2 = 7
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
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

func (bit *BinaryIndexedTree) update(x int, delta int) {
	for x <= bit.n {
		bit.c[x] += delta
		x += x & -x
	}
}

func (bit *BinaryIndexedTree) query(x int) int {
	sum := 0
	for x > 0 {
		sum += bit.c[x]
		x -= x & -x
	}
	return sum
}

func countRatioSubarrays(nums []int, a int, b int) int64 {
	n := len(nums)

	s := make([]int64, n+1)

	for i, x := range nums {
		// 奇数记为 +a、偶数记为 -b，构建前缀和数组
		if x%2 == 1 {
			s[i+1] = s[i] + int64(a)
		} else {
			s[i+1] = s[i] - int64(b)
		}
	}

	st := append([]int64{}, s...)
	sort.Slice(st, func(i, j int) bool {
		return st[i] < st[j]
	})

	uniq := make([]int64, 0, len(st))
	for _, x := range st {
		if len(uniq) == 0 || uniq[len(uniq)-1] != x {
			uniq = append(uniq, x)
		}
	}

	bit := NewBinaryIndexedTree(len(uniq) + 1)

	var ans int64

	for _, v := range s {
		// 二分定位前缀和 v 的离散化排名（1-based）
		x := sort.Search(len(uniq), func(i int) bool {
			return uniq[i] >= v
		}) + 1

		// 查询左侧满足 s[L] <= s[R] 的前缀数量并插入当前值
		ans += int64(bit.query(x))
		bit.update(x, 1)
	}

	return ans
}
