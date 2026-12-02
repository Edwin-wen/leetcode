// ============================================================================
// 1191. K 次串联后最大子数组之和 - 方法一：前缀和 + 分类讨论
// 【算法思路】
// 1. 遍历单份数组 arr，同步维护总和 s、最大前缀和 mxPre、最小前缀和 miPre 以及单份内的最大子数组和 mxSub = max(s - miPre)。
// 2. 若 k == 1，直接返回 mxSub；若 k >= 2，横跨两份的最大子数组和为 mxSuf + mxPre（其中最大后缀和 mxSuf = s - miPre）；若总和 s > 0，还可在中间夹入 (k - 2) 个整段，取最大值后对 10^9 + 7 取模。
// 【图示推演】
// arr = [1, -2, 1], k = 5
// 单份扫描: s = 0, mxPre = 1, miPre = -1, mxSub = 1
// 最大后缀: mxSuf = s - miPre = 0 - (-1) = 1
// k >= 2 跨两段: mxSuf + mxPre = 1 + 1 = 2; s = 0 不加中间段 -> 答案 2
// 【复杂度分析】
// 时间复杂度：O(n)，仅遍历一次 arr；空间复杂度：O(1)。
// ============================================================================

func kConcatenationMaxSum(arr []int, k int) int {
	var s, mxPre, miPre, mxSub int
	for _, x := range arr {
		s += x
		mxPre = max(mxPre, s)
		miPre = min(miPre, s)
		// 利用前缀和差值更新单份内的最大子数组和
		mxSub = max(mxSub, s-miPre)
	}
	const mod = 1e9 + 7
	ans := mxSub
	if k == 1 {
		return ans % mod
	}
	// 由总和减去最小前缀和得到最大后缀和
	mxSuf := s - miPre
	ans = max(ans, mxSuf+mxPre)
	if s > 0 {
		// 当单份总和为正时，拼接中间 k - 2 份整段
		ans = max(ans, mxSuf+(k-2)*s+mxPre)
	}
	return ans % mod
}