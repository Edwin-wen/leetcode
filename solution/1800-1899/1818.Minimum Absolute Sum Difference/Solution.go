// ============================================================================
// 1818. 绝对差值和 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 先计算不替换时的绝对差值和 s（对 10^9 + 7 取模），并复制一份 nums1 排序得到有序数组 nums。
// 枚举每个位置 i，原差值为 d1 = |nums1[i] - nums2[i]|；在有序数组 nums 中二分查找大于等于 nums2[i] 的首个位置 j，
// 则 nums[j] 与 nums[j - 1] 中必有最接近 nums2[i] 的元素，记最小新差值为 d2，替换收益为 d1 - d2。
// 记录所有位置中的最大收益 mx，最终答案为 (s - mx + mod) % mod。
//
// 【图示推演】
// 示例: nums1 = [1, 7, 5], nums2 = [2, 3, 5]
//   排序 nums = [1, 5, 7], 原差值和 s = |1-2| + |7-3| + |5-5| = 5
//   i=1 (nums2[1]=3): 二分得相邻候选 1 和 5, d2 = 2, 收益 d1-d2 = 4-2 = 2
//   最大收益 mx = 2 -> 返回 5 - 2 = 3。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，存储排序后的副本数组 nums。
// ============================================================================

func minAbsoluteSumDiff(nums1 []int, nums2 []int) int {
	n := len(nums1)
	nums := make([]int, n)
	copy(nums, nums1)
	sort.Ints(nums)
	s, mx := 0, 0
	const mod int = 1e9 + 7
	for i, a := range nums1 {
		b := nums2[i]
		// 计算不替换时的原始绝对差值和
		s = (s + abs(a-b)) % mod
	}
	for i, a := range nums1 {
		b := nums2[i]
		d1, d2 := abs(a-b), 1<<30
		// 在有序副本中二分查找最接近 nums2[i] 的候选元素位置
		j := sort.SearchInts(nums, b)
		if j < n {
			d2 = min(d2, abs(nums[j]-b))
		}
		if j > 0 {
			d2 = min(d2, abs(nums[j-1]-b))
		}
		// 更新单次替换能减少的最大差值收益 mx
		mx = max(mx, d1-d2)
	}
	return (s - mx + mod) % mod
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}