// ============================================================================
// 3013. 将数组分成最小总代价的子数组 II - 方法一：滑动窗口 + 双有序集合
// 【算法思路】
// 第一个子数组的首元素固定为 nums[0]，其余 k - 1 个子数组的首元素必须全部落在长度为 dist + 1 的连续滑动窗口内，问题转化为求所有长度为 dist + 1 的窗口中最小的 k - 1 个元素之和的最小值。
// 维护两个有序集合 l 与 r：l 保存当前窗口中最小的 k - 1 个元素及其总和 s（含 nums[0]），r 保存窗口内其余元素；窗口右移时删除滑出元素、插入新元素，再通过 l2r / r2l 平衡 l 的大小恰为 k - 1。
// 【图示推演】
// 以 nums = [1, 3, 2, 6, 4, 2], k = 3 (需再选 2 个), dist = 3 (窗口大小 4) 为例：
//   初始窗口 [3, 2, 6, 4]：l = {2, 3}, r = {4, 6}, s = 1 + 2 + 3 = 6
//   右移加入 2、移除 3 -> 窗口 [2, 6, 4, 2]：l = {2, 2}, r = {4, 6}, s = 1 + 2 + 2 = 5
// 所有窗口最小代价 ans = 5。
// 【复杂度分析】
// 时间复杂度 O(n log(dist))，每个元素进出有序集合常数次；空间复杂度 O(dist)。
// ============================================================================

func minimumCost(nums []int, k int, dist int) int64 {
	k--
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

	s := nums[0]
	for _, x := range nums[1 : dist+2] {
		s += x
		merge(l, x, 1)
	}
	size := dist + 1

	// l2r / r2l 用于在左右红黑树之间迁移边界元素以维持 l 大小为 k
	l2r := func() {
		x := l.Right().Key
		merge(l, x, -1)
		s -= x
		size--
		merge(r, x, 1)
	}
	r2l := func() {
		x := r.Left().Key
		merge(r, x, -1)
		merge(l, x, 1)
		s += x
		size++
	}

	for size > k {
		l2r()
	}

	ans := s
	for i := dist + 2; i < len(nums); i++ {
		x := nums[i-dist-1]
		// 移除滑出窗口的左端元素并同步更新总和 s
		if _, ok := l.Get(x); ok {
			merge(l, x, -1)
			s -= x
			size--
		} else {
			merge(r, x, -1)
		}
		y := nums[i]
		// 将新入窗元素放入对应集合，再调整两树大小平衡
		if y < l.Right().Key {
			merge(l, y, 1)
			s += y
			size++
		} else {
			merge(r, y, 1)
		}
		for size < k {
			r2l()
		}
		for size > k {
			l2r()
		}
		ans = min(ans, s)

	}
	return int64(ans)
}
