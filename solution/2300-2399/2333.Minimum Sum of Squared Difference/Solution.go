// ============================================================================
// 2333. 最小差值平方和 - 方法一：贪心 + 桶计数
// 【算法思路】
// 对 nums1 或 nums2 的任意一次 ±1 操作均可使对应位置的绝对差值 d[i] = |nums1[i] - nums2[i]| 减 1，故可将总操作预算合并为 k = k1 + k2。
// 若所有绝对差值之和 s <= k，可直接全部归零返回 0。否则用计数数组 cnt 统计每个差值出现的次数（值域 <= 10^5）。
// 因平方函数严格凸，优先削减最大差值收益最高：从最大差值 mx 向下扫描，每次最多将 take = min(cnt[v], k) 个 v 降为 v - 1，预算耗尽即停，最后累加 v^2 * cnt[v]。
// 【图示推演】
// nums1 = [1,4,10,12], nums2 = [5,8,6,9], k = 1+1 = 2
// 差值 = [4, 4, 4, 3] -> cnt[4]=3, cnt[3]=1, mx=4
// v=4: take = min(3, 2) = 2 -> cnt[4]=1, cnt[3]=3, k=0 停止
// 平方和 = 1 * 4^2 + 3 * 3^2 = 16 + 27 = 43
// 【复杂度分析】
// 时间复杂度：O(n + M)，n 为数组长度，M = max|nums1[i] - nums2[i]| <= 10^5。
// 空间复杂度：O(M)，桶计数数组占用 O(M) 空间。
// ============================================================================

func minSumSquareDiff(nums1 []int, nums2 []int, k1 int, k2 int) int64 {
	k := k1 + k2
	var s int64
	mx := 0
	cnt := make([]int, 100001)
	for i, a := range nums1 {
		v := abs(a - nums2[i])
		cnt[v]++
		s += int64(v)
		mx = max(mx, v)
	}
	// 差值总和不超过 k 时可直接全部归零
	if s <= int64(k) {
		return 0
	}
	for v := mx; v > 0 && k > 0; v-- {
		if cnt[v] == 0 {
			continue
		}
		// 贪心将当前最大差值层的 take 个元素下移一层
		take := min(cnt[v], k)
		k -= take
		cnt[v] -= take
		cnt[v-1] += take
	}
	var ans int64
	for v := 0; v <= mx; v++ {
		// 汇总剩余所有差值的平方和
		ans += int64(v) * int64(v) * int64(cnt[v])
	}
	return ans
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}
