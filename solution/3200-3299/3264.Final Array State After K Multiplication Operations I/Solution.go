// ============================================================================
// 3264. K 次乘运算后的最终数组 I - 方法一：优先队列（小根堆）+ 模拟
// 【题目描述】
// 给你一个整数数组 nums ，一个整数 k 和一个整数 multiplier 。
//
// 你需要对 nums 执行 k 次操作，每次操作中：
//
// - 找到 nums 中的 最小 值 x ，如果存在多个最小值，选择最 前面 的一个。
//
// - 将 x 替换为 x * multiplier 。
//
// 请你返回执行完 k 次乘运算之后，最终的 nums 数组。
//
// 示例 1：
//
// 输入：nums = [2,1,3,5,6], k = 5, multiplier = 2
//
// 输出：[8,4,6,5,6]
//
// 解释：
//
// | 操作 |
// | 结果 |
//
// | 1 次操作后 |
// | [2, 2, 3, 5, 6] |
//
// | 2 次操作后 |
// | [4, 2, 3, 5, 6] |
//
// | 3 次操作后 |
// | [4, 4, 3, 5, 6] |
//
// | 4 次操作后 |
// | [4, 4, 6, 5, 6] |
//
// | 5 次操作后 |
// | [8, 4, 6, 5, 6] |
//
// 示例 2：
//
// 输入：nums = [1,2], k = 3, multiplier = 4
//
// 输出：[16,8]
//
// 解释：
//
// | 操作 |
// | 结果 |
//
// | 1 次操作后 |
// | [4, 2] |
//
// | 2 次操作后 |
// | [4, 8] |
//
// | 3 次操作后 |
// | [16, 8] |
//
// 提示：
//
// - 1 <= nums.length <= 100
//
// - 1 <= nums[i] <= 100
//
// - 1 <= k <= 10
//
// - 1 <= multiplier <= 5
//
// 【算法思路】
// 每次操作需要找到当前数组中的最小值（若存在多个最小值则取下标最小者），将其乘以 multiplier。
// 使用小根堆维护所有元素下标，比较器以 nums[i] 为第一关键字、下标 i 为第二关键字。循环 k 次：弹出堆顶下标 i，将 nums[i] 乘以 multiplier 后重新入堆即可。
// 【图示推演】
// 以 nums = [2, 1, 3, 5, 6], k = 5, multiplier = 2 为例：
// 1) 最小 nums[1]=1 -> 变为 2: [2, 2, 3, 5, 6]
// 2) 最小 nums[0]=2 (下标更小) -> 变为 4: [4, 2, 3, 5, 6]
// 3) 最小 nums[1]=2 -> 4；4) nums[2]=3 -> 6；5) nums[0]=4 -> 8，最终 [8, 4, 6, 5, 6]。
// 【复杂度分析】
// 时间复杂度 O((n + k) log n)，空间复杂度 O(n)，其中 n 为数组 nums 的长度。
// ============================================================================

func getFinalState(nums []int, k int, multiplier int) []int {
	h := &hp{nums: nums}
	for i := range nums {
		heap.Push(h, i)
	}

	for k > 0 {
		// 从小根堆中取出当前最小值下标
		i := heap.Pop(h).(int)
		// 将该元素乘以 multiplier 并重新入堆
		nums[i] *= multiplier
		heap.Push(h, i)
		k--
	}

	return nums
}

type hp struct {
	sort.IntSlice
	nums []int
}

func (h *hp) Less(i, j int) bool {
	// 堆比较规则：优先比较元素值，相等时比较下标
	if h.nums[h.IntSlice[i]] == h.nums[h.IntSlice[j]] {
		return h.IntSlice[i] < h.IntSlice[j]
	}
	return h.nums[h.IntSlice[i]] < h.nums[h.IntSlice[j]]
}

func (h *hp) Pop() any {
	old := h.IntSlice
	n := len(old)
	x := old[n-1]
	h.IntSlice = old[:n-1]
	return x
}

func (h *hp) Push(x any) {
	h.IntSlice = append(h.IntSlice, x.(int))
}
