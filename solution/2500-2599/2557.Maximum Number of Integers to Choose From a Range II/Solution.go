// ============================================================================
// 2557. 从一个范围内选择最多整数 II - 方法一：去重 + 排序 + 二分查找
//
// 【算法思路】
// 本题数据规模 n <= 10^9、maxSum <= 10^15，无法逐个枚举 [1, n] 中的整数。
// 在 banned 中加入哨兵 0 与 n+1 后去重并排序，相邻两个禁选数 i 与 j 之间的 [i+1, j-1] 是连续可选区间。
// 按从小到大的顺序贪心处理每个连续区间：区间前 mid 个数的和为等差数列公式 (i+1 + i+mid) * mid / 2，
// 通过二分查找求出当前剩余 maxSum 最多可选个数 left，累加到答案并扣减 maxSum，额度耗尽即停止。
//
// 【图示推演】
// 以 banned = [4, 3, 5, 6], n = 7, maxSum = 18 为例：
//   加哨兵并去重排序得 ban = [0, 3, 4, 5, 6, 8]
//   区间 (0, 3) 即 [1, 2]: 取满 2 个 (1+2=3 <= 18)，ans=2, maxSum=15
//   区间 (3,4),(4,5),(5,6) 均为空；区间 (6, 8) 即 [7]: 取 1 个 (7 <= 15)，ans=3
//   最终返回 3。
//
// 【复杂度分析】
// 时间复杂度：O(m log m + m log n)，其中 m 为 banned 长度，排序耗时 O(m log m)，每段二分 O(log n)。
// 空间复杂度：O(m)，存储去重排序后的禁选列表。
// ============================================================================

func maxCount(banned []int, n int, maxSum int64) (ans int) {
	banned = append(banned, []int{0, n + 1}...)
	sort.Ints(banned)
	ban := []int{}
	for i, x := range banned {
		// 对排序后的禁选数组去重得到相邻边界
		if i > 0 && x == banned[i-1] {
			continue
		}
		ban = append(ban, x)
	}
	for k := 1; k < len(ban); k++ {
		i, j := ban[k-1], ban[k]
		left, right := 0, j-i-1
		for left < right {
			mid := (left + right + 1) >> 1
			// 二分检验当前连续区间前 mid 个数之和是否不超过 maxSum
			if int64((i+1+i+mid)*mid/2) <= maxSum {
				left = mid
			} else {
				right = mid - 1
			}
		}
		ans += left
		// 扣减剩余可用总和，不足时提前跳出
		maxSum -= int64((i + 1 + i + left) * left / 2)
		if maxSum <= 0 {
			break
		}
	}
	return
}