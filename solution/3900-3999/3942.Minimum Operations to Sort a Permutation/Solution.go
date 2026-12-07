// ============================================================================
// 3942. 排序排列的最少操作数 - 方法一：分类讨论
//
// 【算法思路】
// 左旋与整体反转只能保持环上的相邻关系，因此排列可排序当且仅当从 0 出发沿环顺时针（步长 +1）或逆时针（步长 -1）单调递增。
// 找到 0 的下标 zero：若顺时针递增，可直接左旋 zero 次，或「反转 + 左旋 (n-zero) 次 + 反转」共 n - zero + 2 次；若逆时针递增，可「左旋 (zero+1) 次 + 反转」共 zero + 2 次，或「反转 + 左旋 (n-zero-1) 次」共 n - zero 次。取所有合法方案的最小值，均不合法则返回 -1。
//
// 【图示推演】
// 示例：nums = [0, 2, 1], n = 3, zero = 0
// 顺时针 check(+1): 0 -> 2 -> 1 (2 > 1 失败)
// 逆时针 check(-1): 0 -> 1 -> 2 (递增成立)
//   方案1 (先旋后翻): zero + 2 = 2
//   方案2 (先翻后旋): n - zero = 3 => 取最小值 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，查找 0 与两次环序校验各耗时 O(n)。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================

func minOperations(nums []int) int {
	n := len(nums)

	zero := 0
	// 找到数字 0 的位置下标 zero
	for i, x := range nums {
		if x == 0 {
			zero = i
			break
		}
	}

	// 校验从 0 开始按给定步长绕环是否单调递增
	check := func(step int) bool {
		for i := 1; i < n; i++ {
			prev := (zero + (i-1)*step + n) % n
			curr := (zero + i*step + n) % n

			if nums[prev] > nums[curr] {
				return false
			}
		}

		return true
	}

	ans := math.MaxInt

	// 顺时针合法时更新最少操作数
	if check(1) {
		ans = min(ans, zero)
		ans = min(ans, n-zero+2)
	}

	// 逆时针合法时更新最少操作数
	if check(-1) {
		ans = min(ans, zero+2)
		ans = min(ans, n-zero)
	}

	if ans == math.MaxInt {
		return -1
	}

	return ans
}