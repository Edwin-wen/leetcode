// ============================================================================
// 4093. 至多 K 次数字重排后的最大和 - 方法一：贪心
// 【算法思路】
// 对每个元素 nums[i]，将其十进制各位数字从大到小重新排列即可得到单次操作能达到的最大值 t[i]，增量 t[i] - nums[i] 非负且各元素之间互不影响。
// 将所有下标按增量 t[i] - nums[i] 降序排序，贪心选择前 k 个下标替换为 t[i]，其余下标保留原值并求和。
// 【图示推演】
// 以 nums = [102, 90, 14], k = 2 为例：
// 重排最大值 t = [210, 90, 41]，增量 diff = [108, 0, 27]
// 按增量降序排序下标：[0 (diff=108), 2 (diff=27), 1 (diff=0)]
// 前 k=2 个取重排值：210 + 41 + 90 = 341
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，每个数位重排为常数时间。
// 空间复杂度：O(n)，用于存储重排后的数组 t 和下标数组 ids。
// ============================================================================

func maximizeSum(nums []int, k int) int64 {
	f := func(x int) int {
		cnt := [10]int{}
		for x > 0 {
			v := x % 10
			x /= 10
			cnt[v]++
		}
		y := 0
		// 从 9 到 0 拼接数字构造重排后的最大值
		for i := 9; i >= 0; i-- {
			for j := 0; j < cnt[i]; j++ {
				y = y*10 + i
			}
		}
		return y
	}
	n := len(nums)
	t := make([]int, n)
	ids := make([]int, n)
	for i, x := range nums {
		t[i] = f(x)
		ids[i] = i
	}
	// 按重排增量从大到小对下标排序
	sort.Slice(ids, func(i, j int) bool {
		return t[ids[i]]-nums[ids[i]] > t[ids[j]]-nums[ids[j]]
	})
	var ans int64
	for i := 0; i < n; i++ {
		x := nums[ids[i]]
		// 贪心对前 k 个增量最大的元素使用重排后的值
		if i < k {
			ans += int64(t[ids[i]])
		} else {
			ans += int64(x)
		}
	}
	return ans
}
