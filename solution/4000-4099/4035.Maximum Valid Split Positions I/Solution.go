// ============================================================================
// 4035. 最多有效分割位置 I - 方法一：枚举删除位置 + 前后缀 GCD
// 【算法思路】
// 数组长度 n <= 1000，直接枚举被移除元素的下标 del（del = -1 表示不移除），构造剩余数组 arr 并计算得分取最大值。
// 对给定数组 arr，预处理前缀最大公约数 pre[i] 与后缀最大公约数 suf[i]，统计满足 pre[i] == suf[i + 1] 的分割位置数量即可。
// 【图示推演】
// 示例 nums = [10, 30, 15, 10]：
//   枚举 del = 2（移除 15），得 arr = [10, 30, 10]
//   pre = [10, 10, 10]，suf = [10, 10, 10]
//   i=0: pre[0]=10 == suf[1]=10；i=1: pre[1]=10 == suf[2]=10 -> 得分 2
//   取所有删除方案的最大得分，返回 2
// 【复杂度分析】
// 时间复杂度：O(n^2 log M)，枚举 O(n) 种删除方案，每次前后缀 GCD 耗时 O(n log M)。
// 空间复杂度：O(n)，用于存储剩余数组及前后缀 GCD 数组。
// ============================================================================

func maxValidSplits(nums []int) int {
	n := len(nums)
	calc := func(arr []int) int {
		m := len(arr)
		pre := make([]int, m)
		suf := make([]int, m)
		pre[0] = arr[0]
		// 分别预处理 arr 的前缀 GCD 与后缀 GCD
		for i := 1; i < m; i++ {
			pre[i] = gcd(pre[i-1], arr[i])
		}
		suf[m-1] = arr[m-1]
		for i := m - 2; i >= 0; i-- {
			suf[i] = gcd(suf[i+1], arr[i])
		}
		ans := 0
		for i := 0; i < m-1; i++ {
			// 统计满足 pre[i] == suf[i+1] 的有效分割点数
			if pre[i] == suf[i+1] {
				ans++
			}
		}
		return ans
	}
	ans := 0
	// 枚举删除位置 del（含 -1 不删除）并取最大得分
	for del := -1; del < n; del++ {
		arr := make([]int, 0, n)
		for i, x := range nums {
			if i != del {
				arr = append(arr, x)
			}
		}
		ans = max(ans, calc(arr))
	}
	return ans
}

func gcd(a, b int) int {
	if b == 0 {
		return a
	}
	return gcd(b, a%b)
}
