// ============================================================================
// 3312. 查询排序后的最大公约数 - 方法一：预处理 + 前缀和 + 二分查找
// 【算法思路】
// 令 mx = max(nums)，先统计每个数的频次 cnt[x]。倒序枚举公约数 i（从 mx 到 1）：累加所有 i 的倍数的总频次 v，则最大公约数为 i 的倍数的数对共有 v * (v - 1) / 2 对；再容斥减去 cntG[2i], cntG[3i], ...，即得最大公约数恰好为 i 的数对个数 cntG[i]。
// 对 cntG 求前缀和后，cntG[i] 表示所有 GCD <= i 的数对总数。对每个查询 q，二分查找第一个严格大于 q 的位置（upper_bound / bisect_right）即为排序后第 q 个数对的 GCD。
// 【图示推演】
// nums = [2, 3, 4], mx = 4, cnt = {2:1, 3:1, 4:1}
// 倒序容斥: i=4 -> v=1, cntG[4]=0; i=3 -> v=1, cntG[3]=0; i=2 -> v=2, cntG[2]=1; i=1 -> v=3, cntG[1]=3-1=2
// 前缀和 cntG = [0, 2, 3, 3, 3]
// queries = [0, 2, 2] -> upper_bound(0)=1, upper_bound(2)=2, upper_bound(2)=2 => [1, 2, 2]
// 【复杂度分析】
// 时间复杂度：O(n + (M + q) log M)，其中 n = len(nums)，M = max(nums)，q = len(queries)，调和级数枚举为 O(M log M)。
// 空间复杂度：O(M)，用于存储频次数组 cnt 和 GCD 计数数组 cntG。
// ============================================================================

func gcdValues(nums []int, queries []int64) (ans []int) {
	mx := slices.Max(nums)
	cnt := make([]int, mx+1)
	cntG := make([]int, mx+1)
	for _, x := range nums {
		cnt[x]++
	}
	// 从大到小枚举 i，统计 i 的倍数对数并减去更高倍数的贡献
	for i := mx; i > 0; i-- {
		var v int
		for j := i; j <= mx; j += i {
			v += cnt[j]
			cntG[i] -= cntG[j]
		}
		cntG[i] += v * (v - 1) / 2
	}
	// 计算 cntG 的前缀和数组
	for i := 2; i <= mx; i++ {
		cntG[i] += cntG[i-1]
	}
	for _, q := range queries {
		// 二分查找第一个大于 q 的位置，即为排序后第 q 个 GCD
		ans = append(ans, sort.SearchInts(cntG, int(q)+1))
	}
	return
}
