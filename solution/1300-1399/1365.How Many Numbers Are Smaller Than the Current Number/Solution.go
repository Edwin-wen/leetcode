// ============================================================================
// 1365. 有多少小于当前数字的数字 - 方法一：排序 + 二分查找
// 【算法思路】
// 将原数组 nums 复制一份为 arr 并升序排序。
// 遍历原数组中的每个元素 x，在有序数组 arr 中二分查找第一个大于等于 x 的下标，该下标即为严格小于 x 的元素个数。
// 【图示推演】
// nums = [8, 1, 2, 2, 3] -> 排序 arr = [1, 2, 2, 3, 8]
// lower_bound(8)=4, lower_bound(1)=0, lower_bound(2)=1, lower_bound(3)=3
// 结果 = [4, 0, 1, 1, 3]
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================

func smallerNumbersThanCurrent(nums []int) (ans []int) {
	arr := make([]int, len(nums))
	copy(arr, nums)
	// 对副本数组升序排序
	sort.Ints(arr)
	for i, x := range nums {
		// 二分查找第一个 >= x 的下标作为更小元素个数
		nums[i] = sort.SearchInts(arr, x)
	}
	return nums
}