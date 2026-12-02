// ============================================================================
// 2321. 拼接数组的最大分数 - 方法一：差分 + 最大子数组和（Kadane）
// 【算法思路】
// 若交换区间 [left, right]，则 nums2 的元素和变化量为 sum(nums1[i] - nums2[i])（i ∈ [left, right]）。
// 因此要使交换后 nums2 的和最大，等价于求差分数组 nums1[i] - nums2[i] 的最大子数组和（Kadane 算法），记为 f(nums1, nums2)。
// 对称地，nums1 交换后的最大和为 s1 + f(nums2, nums1)，取两者最大值即可。
// 【图示推演】
// nums1 = [60, 60, 60] (s1=180), nums2 = [10, 90, 10] (s2=110)
// 差分 nums2 - nums1 = [-50, +30, -50] -> 最大子段和 f(nums2, nums1) = 30
// 差分 nums1 - nums2 = [+50, -30, +50] -> 最大子段和 f(nums1, nums2) = 70
// 答案 = max(s2 + 70, s1 + 30) = max(180, 210) = 210
// 【复杂度分析】
// 时间复杂度：O(n)，分别求和及两次 Kadane 线性扫描。
// 空间复杂度：O(1)（C++/Go/Java）或 O(n)（Python 构造了差分列表）。
// ============================================================================

func maximumsSplicedArray(nums1 []int, nums2 []int) int {
	s1, s2 := 0, 0
	n := len(nums1)
	for i, v := range nums1 {
		s1 += v
		s2 += nums2[i]
	}
	f := func(nums1, nums2 []int) int {
		t := nums1[0] - nums2[0]
		mx := t
		for i := 1; i < n; i++ {
			v := nums1[i] - nums2[i]
			// Kadane 递推求差分数组 nums1[i]-nums2[i] 的最大子段和
			if t > 0 {
				t += v
			} else {
				t = v
			}
			// 更新最大增益 mx
			mx = max(mx, t)
		}
		return mx
	}
	// 比较交换后 nums2 与 nums1 可达到的最大总和
	return max(s2+f(nums1, nums2), s1+f(nums2, nums1))
}