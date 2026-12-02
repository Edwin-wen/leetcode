// ============================================================================
// 2344. 使数组可以被整除的最少删除次数 - 方法二：数学 + 枚举（无需排序）
//
// 【算法思路】
// 求出 numsDivide 的最大公约数 x 后，无需对 nums 排序。
// 先线性扫描 nums 找出能整除 x 的最小元素 y（若不存在直接返回 -1），再统计 nums 中严格小于 y 的元素个数，即为最少删除次数。
//
// 【图示推演】
// 示例：nums = [2, 3, 2, 4, 3], numsDivide = [9, 6, 9, 3, 15]
// 1. 计算 x = gcd(9, 6, 9, 3, 15) = 3
// 2. 扫描 nums 找最小合法因子：满足 3 % v == 0 的最小值为 y = 3
// 3. 统计 nums 中小于 3 的元素：[2, 2] 共 2 个 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(m + log M + n)，其中 n、m 分别为两数组长度，M 为 numsDivide 最大值。
// 空间复杂度：O(1)。
// ============================================================================

func minOperations(nums []int, numsDivide []int) int {
	x := 0
	for _, v := range numsDivide {
		// 累求 numsDivide 的最大公约数 x
		x = gcd(x, v)
	}
	y := 1 << 30
	for _, v := range nums {
		if x%v == 0 {
			// 维护能整除 x 的最小元素 y
			y = min(y, v)
		}
	}
	if y == 1<<30 {
		return -1
	}
	ans := 0
	for _, v := range nums {
		// 所有严格小于 y 的元素都必须删除
		if v < y {
			ans++
		}
	}
	return ans
}

func gcd(a, b int) int {
	if b == 0 {
		return a
	}
	return gcd(b, a%b)
}