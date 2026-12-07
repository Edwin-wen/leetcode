// ============================================================================
// 2605. 从两个数字数组里生成最小数字 - 方法三：位运算
// 【算法思路】
// 数字范围仅为 1~9，可用两个整型位掩码 mask1、mask2 的第 x 位分别表示数字 x 是否在对应数组中出现。
// 若按位与 mask = mask1 & mask2 非 0，说明存在公共数字，其最低位 1 对应的位置（尾随零个数）即为最小公共一位数。
// 否则分别取 mask1 和 mask2 的最低位 1 位置 a、b（即两数组最小值），返回 min(10*a + b, 10*b + a)。
// 【图示推演】
// nums1 = [4, 1, 3] -> mask1 = 0b00011010 (位 1,3,4)
// nums2 = [5, 7]    -> mask2 = 0b10100000 (位 5,7)
//   mask1 & mask2 = 0 (无公共数字)
//   ctz(mask1) = 1, ctz(mask2) = 5 -> min(15, 51) = 15
// 【复杂度分析】
// 时间复杂度：O(m + n)。
// 空间复杂度：O(1)。
// ============================================================================

func minNumber(nums1 []int, nums2 []int) int {
	var mask1, mask2 uint
	for _, x := range nums1 {
		// 用位掩码记录数字出现情况
		mask1 |= 1 << x
	}
	for _, x := range nums2 {
		mask2 |= 1 << x
	}
	// 若交集掩码非零，尾随零个数即为最小公共数字
	if mask := mask1 & mask2; mask != 0 {
		return bits.TrailingZeros(mask)
	}
	a, b := bits.TrailingZeros(mask1), bits.TrailingZeros(mask2)
	return min(a*10+b, b*10+a)
}