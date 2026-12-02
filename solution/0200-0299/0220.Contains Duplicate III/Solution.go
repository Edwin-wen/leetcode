// ============================================================================
// 220. 存在重复元素 III - 方法一：滑动窗口 + 有序集合
//
// 【算法思路】
// 需要同时满足下标差 |i - j| <= indexDiff 和值差 |nums[i] - nums[j]| <= valueDiff（其中 i != j）。
// 从左向右扫描数组，用有序集合（红黑树 / 平衡树）维护当前下标窗口 [max(0, i - indexDiff), i - 1] 内的所有元素值。
// 对于新元素 v = nums[i]，在有序集合中查找大于等于 v - valueDiff 的最小元素 x（或分别查前驱与后继）：若 x 存在且 x <= v + valueDiff，立即返回 true；随后插入 v，并在窗口满时删除滑出窗口的 nums[i - indexDiff]。
//
// 【图示推演】
// 例：nums = [1, 2, 3, 1], indexDiff = 3, valueDiff = 0
//   i=0 (v=1): 查 >=1 无 -> 集合 {1}
//   i=1 (v=2): 查 >=2 无 -> 集合 {1, 2}
//   i=2 (v=3): 查 >=3 无 -> 集合 {1, 2, 3}
//   i=3 (v=1): 查 >=1 得 x=1 <= 1+0 -> 命中 (0, 3)，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n log(min(n, indexDiff)))，每次窗口查询、插入、删除均为对数时间。
// 空间复杂度：O(min(n, indexDiff))，有序集合最多保留 indexDiff 个元素。
//
// 【语言实现说明】
// Go 版本借助红黑树 redblacktree 的 Floor（不大于 cur 的最大值）与 Ceiling（不小于 cur 的最小值）分别检查前驱和后继。
// ============================================================================

func containsNearbyAlmostDuplicate(nums []int, k int, t int) bool {
	n := len(nums)
	left, right := 0, 0
	rbt := redblacktree.NewWithIntComparator()
	for right < n {
		cur := nums[right]
		right++
		// 查找小于等于 cur 的最大前驱元素，检查间距是否在 t 以内
		if p, ok := rbt.Floor(cur); ok && cur-p.Key.(int) <= t {
			return true
		}
		// 查找大于等于 cur 的最小后继元素，检查间距是否在 t 以内
		if p, ok := rbt.Ceiling(cur); ok && p.Key.(int)-cur <= t {
			return true
		}
		rbt.Put(cur, struct{}{})
		// 保持窗口长度不超过 k，超长时从左端淘汰旧元素
		if right-left > k {
			rbt.Remove(nums[left])
			left++
		}
	}
	return false
}