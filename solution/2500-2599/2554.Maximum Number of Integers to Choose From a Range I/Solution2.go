// ============================================================================
// 2554. 从一个范围内选择最多整数 I - 方法二：贪心 + 二分查找
//
// 【算法思路】
// 将哨兵 0 与 n+1 加入 banned，过滤掉大于 n+1 的元素后去重并升序排序。
// 相邻两个禁选数 i 与 j 之间的开区间 [i+1, j-1] 全是连续可选整数，且优先从小到大选取最优。
// 在区间 [i+1, j-1] 内，前 mid 个数的等差数列和为 (i+1 + i+mid) * mid / 2，
// 通过二分查找求出当前剩余额度 maxSum 最多能取的个数 left，累加答案并扣减 maxSum 直到额度耗尽。
//
// 【图示推演】
// 以 banned = [1, 6, 5], n = 5, maxSum = 6 为例：
//   加哨兵并去重排序得 ban = [0, 1, 5, 6]
//   区间 (0, 1): 长度 0，取 0 个
//   区间 (1, 5) 即 [2, 3, 4]: 二分取前 2 个 (2+3=5 <= 6)，ans=2, maxSum=1
//   区间 (5, 6): 长度 0 -> 最终返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(m log m + m log n)，其中 m 为 banned 长度，排序耗时 O(m log m)，每段二分耗时 O(log n)。
// 空间复杂度：O(m)，存储去重排序后的禁选数组。
// ============================================================================

func maxCount(banned []int, n int, maxSum int) (ans int) {
	banned = append(banned, []int{0, n + 1}...)
	sort.Ints(banned)
	ban := []int{}
	for i, x := range banned {
		// 去重并过滤掉大于 n+1 的无效禁选值
		if (i > 0 && x == banned[i-1]) || x > n+1 {
			continue
		}
		ban = append(ban, x)
	}
	for k := 1; k < len(ban); k++ {
		i, j := ban[k-1], ban[k]
		left, right := 0, j-i-1
		for left < right {
			mid := (left + right + 1) >> 1
			// 用等差数列求和公式判断本段能否取满前 mid 个数
			if (i+1+i+mid)*mid/2 <= maxSum {
				left = mid
			} else {
				right = mid - 1
			}
		}
		ans += left
		maxSum -= (i + 1 + i + left) * left / 2
		// 剩余额度耗尽时提前跳出循环
		if maxSum <= 0 {
			break
		}
	}
	return
}