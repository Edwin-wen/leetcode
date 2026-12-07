// ============================================================================
// 3321. 计算子数组的 x-sum II - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 本题与 3318 题题意相同，但数据规模扩大到 n <= 10^5 且元素值可达 10^9，需要用 64 位整数维护答案并在 O(log k) 时间内动态更新滑动窗口的 top-x 元素。
// 使用哈希表 cnt 统计窗口内各元素频次，两个按 (频次, 数值) 升序排列的有序集合 l（维护前 x 大）和 r（维护其余元素），以及 64 位整数 s 实时记录 l 中所有元素的加权和 (频次 * 数值)。
// 每次元素入窗或出窗时，先按旧频次从集合删除，更新 cnt 后再按新频次插入；窗口满 k 个元素时平衡 l 和 r 的大小至 |l| = min(x, 不同元素数)，即可直接记录 s。
//
// 【图示推演】
// 以 nums = [1,1,2,2,3,4], k = 6, x = 2 为例：
//   频次对按 (cnt, val) 排序：(1,3) < (1,4) < (2,1) < (2,2)
//   维护划分：r = {(1,3), (1,4)} | l = {(2,1), (2,2)}
//   s = 2*1 + 2*2 = 6 -> 记录 answer[0] = 6
//   窗口右移时通过 O(log k) 增删与边界迁移，在线性扫描中完成全部窗口求解。
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素入窗和出窗各触发常数次有序集合操作。
// 空间复杂度：O(n)，哈希表与两个有序集合共占用 O(k) <= O(n) 空间。
// ============================================================================

func findXSum(nums []int, k int, x int) []int64 {
	type pair struct{ cnt, v int }
	cmpFn := func(a, b pair) int { return cmp.Or(a.cnt-b.cnt, a.v-b.v) }
	l := redblacktree.NewWith[pair, struct{}](cmpFn)
	r := redblacktree.NewWith[pair, struct{}](cmpFn)
	cnt := map[int]int{}
	var s int64

	add := func(v int) {
		if cnt[v] == 0 {
			return
		}
		p := pair{cnt[v], v}
		// 若新元素对大于红黑树 l 的最小键，则加入 l 并累加 int64 贡献
		if !l.Empty() && cmpFn(l.Left().Key, p) < 0 {
			s += int64(p.cnt) * int64(p.v)
			l.Put(p, struct{}{})
		} else {
			r.Put(p, struct{}{})
		}
	}
	remove := func(v int) {
		if cnt[v] == 0 {
			return
		}
		p := pair{cnt[v], v}
		// 若旧元素对在 l 中，先扣除其贡献再从红黑树移除
		if _, ok := l.Get(p); ok {
			s -= int64(p.cnt) * int64(p.v)
			l.Remove(p)
		} else {
			r.Remove(p)
		}
	}

	n := len(nums)
	ans := make([]int64, 0, n-k+1)
	for i, v := range nums {
		remove(v)
		cnt[v]++
		add(v)
		j := i - k + 1
		if j < 0 {
			continue
		}
		// l 数量不足 x 时，将 r 的最大键迁移至 l
		for !r.Empty() && l.Size() < x {
			p := r.Right().Key
			s += int64(p.cnt) * int64(p.v)
			r.Remove(p)
			l.Put(p, struct{}{})
		}
		// l 数量超过 x 时，将 l 的最小键迁移至 r
		for l.Size() > x {
			p := l.Left().Key
			s -= int64(p.cnt) * int64(p.v)
			l.Remove(p)
			r.Put(p, struct{}{})
		}
		ans = append(ans, s)
		remove(nums[j])
		cnt[nums[j]]--
		add(nums[j])
	}
	return ans
}
