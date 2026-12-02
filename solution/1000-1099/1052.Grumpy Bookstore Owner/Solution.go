// ============================================================================
// 1052. 爱生气的书店老板 - 方法一：定长滑动窗口
//
// 【算法思路】
// 老板不生气的分钟（grumpy[i] == 0）里的顾客一定会满意，可先直接累加为固定满意人数 tot。
// 秘密技巧能连续消除 minutes 分钟内的生气状态，因此只需在所有长度为 minutes 的窗口中，找出能挽回的最大生气顾客数 mx，答案即为 tot + mx。
//
// 【图示推演】
// customers = [1, 0, 1, 2, 1, 1, 7, 5], grumpy = [0, 1, 0, 1, 0, 1, 0, 1], minutes = 3
// 固定满意客流 tot = 1 + 1 + 1 + 7 = 10
// 生气客流序列:      [0, 0, 0, 2, 0, 1, 0, 5]
// 窗口 [0..2]: 0+0+0 = 0  -> mx = 0
// 窗口 [3..5]: 2+0+1 = 3  -> mx = 3
// 窗口 [5..7]: 1+0+5 = 6  -> mx = 6 (最优窗口在最后 3 分钟)
// 最终答案: tot + mx = 10 + 6 = 16
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅需单次线性扫描；空间复杂度：O(1)。
// ============================================================================

func maxSatisfied(customers []int, grumpy []int, minutes int) int {
	var cnt, tot int
	for i, c := range customers[:minutes] {
		// 统计初始窗口内可挽回的生气顾客数
		cnt += c * grumpy[i]
		tot += c * (grumpy[i] ^ 1)
	}
	mx := cnt
	for i := minutes; i < len(customers); i++ {
		cnt += customers[i] * grumpy[i]
		// 滑动窗口向右推进一格，减去左端离开窗口的生气顾客数
		cnt -= customers[i-minutes] * grumpy[i-minutes]
		mx = max(mx, cnt)
		tot += customers[i] * (grumpy[i] ^ 1)
	}
	return tot + mx
}