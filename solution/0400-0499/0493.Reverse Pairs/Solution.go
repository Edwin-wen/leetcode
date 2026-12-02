// ============================================================================
// 493. 翻转对 - 方法一：归并排序
//
// 【算法思路】
// 利用归并排序的分治结构：先递归统计左半区间 [l, mid] 与右半区间 [mid+1, r] 各自内部的翻转对数，此时左右两半均已升序。
// 在按原值归并前，用双指针统计跨半区间的翻转对：当 nums[i] > 2 * nums[j] 时，左半 [i..mid] 所有元素均满足条件，累加 mid - i + 1 并右移 j；最后再完成常规升序归并。
//
// 【图示推演】
// 左半 [3, 5]（i 从 0 扫），右半 [1, 2]（j 从 0 扫）：
// j=0 (nums[j]=1, 2*1=2)：i=0 时 3 > 2 -> 累加 mid-i+1 = 2 对，j 移至 1
// j=1 (nums[j]=2, 2*2=4)：3 <= 4 则 i 右移；i=1 时 5 > 4 -> 累加 1 对
// 跨半共 3 对，随后再将 [3, 5] 与 [1, 2] 归并为 [1, 2, 3, 5]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
// ============================================================================

func reversePairs(nums []int) int {
	n := len(nums)
	t := make([]int, n)
	var mergeSort func(l, r int) int
	mergeSort = func(l, r int) int {
		if l >= r {
			return 0
		}
		mid := (l + r) >> 1
		ans := mergeSort(l, mid) + mergeSort(mid+1, r)
		i, j, k := l, mid+1, 0
		for i <= mid && j <= r {
			// 统计跨左右半区的翻转对，条件为 nums[i] > 2 * nums[j]
			if nums[i] <= nums[j]*2 {
				i++
			} else {
				// 左半从 i 到 mid 都可与 nums[j] 组成重要翻转对
				ans += mid - i + 1
				j++
			}
		}
		i, j = l, mid+1
		for i <= mid && j <= r {
			// 完成翻转对统计后再按原值大小归并两个有序半区
			if nums[i] <= nums[j] {
				t[k] = nums[i]
				k, i = k+1, i+1
			} else {
				t[k] = nums[j]
				k, j = k+1, j+1
			}
		}
		for ; i <= mid; i, k = i+1, k+1 {
			t[k] = nums[i]
		}
		for ; j <= r; j, k = j+1, k+1 {
			t[k] = nums[j]
		}
		for i = l; i <= r; i++ {
			nums[i] = t[i-l]
		}
		return ans
	}
	return mergeSort(0, n-1)
}