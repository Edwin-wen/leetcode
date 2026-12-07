// ============================================================================
// 3935. 插入后第 K 大更新的幂 I - 方法一：两个有序集合
//
// 【算法思路】
// 维护两个有序集合 l 和 r，使得 l 中所有元素都不大于 r 中所有元素，且 r 恰好保存当前最大的 k 个元素。
// 每次查询先将 val 插入 r，再将 r 中最小元素移入 l 以维持有序划分，随后根据 r 的大小与 k 的差值在 l、r 间搬运极值元素直至 |r| == k。此时 r 的最小值即为第 k 大元素 x，用快速幂计算 p = p^x mod (10^9 + 7)。
//
// 【图示推演】
// 示例：nums = [2], p = 4, queries = [[3,1], [1,2]]
// 初始：l = {}, r = {2}
// 查询 [3,1]：插入 3 到 r -> {2,3}；移最小 2 到 l -> l={2}, r={3}；|r|=1==k -> x=3, p=4^3=64
// 查询 [1,2]：插入 1 到 r -> {1,3}；移最小 1 到 l -> l={1,2}, r={3}；|r|<2 移 l 最大 2 到 r -> l={1}, r={2,3}；x=2, p=64^2=4096
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log(n + m))，其中 n、m 分别为 nums 和 queries 的长度，相邻 k 差小于 10 保证每次调整搬运次数为常数。
// 空间复杂度：O(n + m)，两个有序集合共存储所有元素。
// ============================================================================

func powerUpdate(nums []int, p int, queries [][]int) []int {
	l := redblacktree.New[int, int]()
	r := redblacktree.New[int, int]()

	merge := func(st *redblacktree.Tree[int, int], x, v int) {
		c, _ := st.Get(x)

		if c+v == 0 {
			st.Remove(x)
		} else {
			st.Put(x, c+v)
		}
	}

	sz1, sz2 := 0, len(nums)

	for _, x := range nums {
		merge(r, x, 1)
	}

	const mod int = 1e9 + 7

	// 快速幂求 a^b mod (10^9 + 7)
	qpow := func(a, b int) int {
		ans := 1

		for b > 0 {
			if b&1 == 1 {
				ans = ans * a % mod
			}

			a = a * a % mod
			b >>= 1
		}

		return ans
	}

	ans := make([]int, 0, len(queries))

	for _, q := range queries {
		val, k := q[0], q[1]

		merge(r, val, 1)
		sz2++

		node := r.Left()

		merge(r, node.Key, -1)
		sz2--

		// 先入 r 再将 r 最小值移入 l，保证 l 中元素均不大于 r 中元素
		merge(l, node.Key, 1)
		sz1++

		for sz2 < k {
			node = l.Right()

			merge(l, node.Key, -1)
			sz1--

			merge(r, node.Key, 1)
			sz2++
		// 在 l 和 r 间搬运极值元素，使 r 的元素个数恰好为 k
		}

		for sz2 > k {
			node = r.Left()

			merge(r, node.Key, -1)
			sz2--

			merge(l, node.Key, 1)
			sz1++
		}

		// r 最左节点即第 k 大元素，更新 p 并追加到结果
		x := r.Left().Key

		p = qpow(p, x)

		ans = append(ans, p)
	}

	return ans
}