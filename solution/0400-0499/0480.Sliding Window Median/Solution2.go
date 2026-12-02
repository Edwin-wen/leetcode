// ============================================================================
// 480. 滑动窗口中位数 - 方法二：双有序集合（平衡树）
//
// 【算法思路】
// 利用支持 O(log k) 插入与按值删除的有序多重集合（如 C++ multiset、Python SortedList、Java TreeMap、Go 红黑树、TS Treap）分别维护较小的一半 l 与较大的一半 r。
// 每读入新元素 x：先将其插入右侧集合 r，再把 r 的最小值移入左侧集合 l；若 l.size - r.size > 1，则把 l 的最大值移回 r，保持 l.size == r.size 或 l.size == r.size + 1。
// 当窗口达到长度 k 后，按 k 的奇偶性取 l 最大值或 (l 最大值 + r 最小值) / 2 计入答案，随后直接从 l 或 r 中删除滑出窗口的元素 nums[i - k + 1]。
//
// 【图示推演】
// 以 nums = [1, 3, -1, -3], k = 3 为例：
// i=0(1): r={1} -> 移入 l={1}, r={}
// i=1(3): r={3} -> l={1,3} (差2) -> 移最大到 r: l={1}, r={3}
// i=2(-1): r={-1,3} -> 移最小到 l: l={-1,1}, r={3} -> 窗满得中位数 1 -> 删 nums[0]=1 -> l={-1}, r={3}
// i=3(-3): r={-3,3} -> l={-3,-1}, r={3} -> 窗满得中位数 -1。
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每次插入、迁移、删最值及按值删除均为 O(log k)。
// 空间复杂度：O(k)，两个有序集合中共只保留当前窗口的 k 个元素。
// ============================================================================

func medianSlidingWindow(nums []int, k int) (ans []float64) {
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
	lSize, rSize := 0, 0
	for i, x := range nums {
		// 先放入右红黑树 r 再将其最小值迁入左红黑树 l，维持有序分界
		merge(r, x, 1)
		x = r.Left().Key
		merge(r, x, -1)
		merge(l, x, 1)
		lSize++
		// 保持左树有效元素数比右树多 0 或 1 个
		for lSize-rSize > 1 {
			x = l.Right().Key
			merge(l, x, -1)
			merge(r, x, 1)
			lSize--
			rSize++
		}
		if j := i - k + 1; j >= 0 {
			if k%2 == 1 {
				ans = append(ans, float64(l.Right().Key))
			} else {
				ans = append(ans, float64(l.Right().Key+r.Left().Key)/2)
			}
			// 移除滑出窗口的旧元素 nums[j]，通过比较左树最大值定位所属集合
			if x = nums[j]; x <= l.Right().Key {
				merge(l, x, -1)
				lSize--
			} else {
				merge(r, x, -1)
				rSize--
			}
		}
	}
	return
}
