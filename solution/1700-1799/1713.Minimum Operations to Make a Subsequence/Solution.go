// ============================================================================
// 1713. 得到子序列的最少操作次数 - 方法一：最长递增子序列 + 树状数组
// 【算法思路】
// 最少插入次数等于 target 的长度 m 减去 target 与 arr 的最长公共子序列（LCS）长度。由于 target 中元素互不相同，可将 target 中每个值映射为 1-based 下标。
// 过滤 arr 中不在 target 里的元素并替换为对应下标得到序列 nums，原 LCS 问题等价于求 nums 的最长严格递增子序列（LIS）；用维护前缀最大值的树状数组在 O(n log m) 内求出 LIS 长度。
// 【图示推演】
// 以 target = [5, 1, 3], arr = [9, 4, 2, 3, 4] 为例：
// 1. 映射表 d = {5: 1, 1: 2, 3: 3}
// 2. 过滤转换 arr -> nums = [3]
// 3. 树状数组求 LIS：query(2) + 1 = 1 -> ans = 1
// 4. 最少操作次数 = m - ans = 3 - 1 = 2
// 【复杂度分析】
// 时间复杂度：O(m + n log m)；空间复杂度：O(m + n)，m、n 分别为 target 和 arr 的长度。
// ============================================================================

type BinaryIndexedTree struct {
	n int
	c []int
}

func NewBinaryIndexedTree(n int) BinaryIndexedTree {
	return BinaryIndexedTree{n: n, c: make([]int, n+1)}
}

func (bit *BinaryIndexedTree) Update(x, v int) {
	// 树状数组单点更新前缀最大值
	for ; x <= bit.n; x += x & -x {
		if v > bit.c[x] {
			bit.c[x] = v
		}
	}
}

func (bit *BinaryIndexedTree) Query(x int) int {
	ans := 0
	for ; x > 0; x -= x & -x {
		if bit.c[x] > ans {
			ans = bit.c[x]
		}
	}
	return ans
}

func minOperations(target []int, arr []int) int {
	m := len(target)
	d := make(map[int]int)
	for i, x := range target {
		// 建立 target 元素值到 1-based 下标的映射
		d[x] = i + 1
	}
	var nums []int
	for _, x := range arr {
		if pos, exists := d[x]; exists {
			nums = append(nums, pos)
		}
	}
	tree := NewBinaryIndexedTree(m)
	ans := 0
	for _, x := range nums {
		// 查询 [1, x-1] 的最大 LIS 长度并转移
		v := tree.Query(x-1) + 1
		if v > ans {
			ans = v
		}
		tree.Update(x, v)
	}
	return m - ans
}