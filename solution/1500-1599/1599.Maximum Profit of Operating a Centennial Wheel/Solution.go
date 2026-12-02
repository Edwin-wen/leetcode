// ============================================================================
// 1599. 经营摩天轮的最大利润 - 方法一：模拟
//
// 【算法思路】
// 按轮转次数逐步模拟摩天轮运行过程，维护当前等待游客数 wait、累计利润 t、历史最大利润 mx（初始为 0）及对应轮转次数 ans（初始为 -1）。
// 只要还有等待游客（wait > 0）或还有未到达的批次（i < n），就继续下一轮：先将新到达的游客并入 wait，本轮最多登舱 up = min(4, wait) 人，更新 wait 与累计利润 t += up * boardingCost - runningCost。
// 若当前利润 t 严格大于 mx，则更新 mx = t 与 ans = i（确保取到最小轮转次数）。最终若始终无正利润则返回 -1。
//
// 【图示推演】
// 以 customers = [8, 3], boardingCost = 5, runningCost = 6 为例：
//   第 1 轮: wait=0+8=8, up=4, 剩 wait=4, 利润 t = 4*5-6 = 14 > 0 -> mx=14, ans=1
//   第 2 轮: wait=4+3=7, up=4, 剩 wait=3, 利润 t = 14+14 = 28 > 14 -> mx=28, ans=2
//   第 3 轮: wait=3+0=3, up=3, 剩 wait=0, 利润 t = 28+9 = 37 > 28 -> mx=37, ans=3
//   wait=0 且无新游客，循环结束，返回 ans = 3。
//
// 【复杂度分析】
// 时间复杂度：O(n + sum(customers) / 4)，每一轮处理一批新到达或最多 4 名等待游客。
// 空间复杂度：O(1)，仅维护常数个状态变量。
// ============================================================================

func minOperationsMaxProfit(customers []int, boardingCost int, runningCost int) int {
	ans := -1
	t, mx := 0, 0
	wait, i := 0, 0
	// 存在等待游客或后续新游客时继续模拟轮转
	for wait > 0 || i < len(customers) {
		if i < len(customers) {
			wait += customers[i]
		}
		// 本轮最多 4 人登舱并更新等待人数
		up := min(4, wait)
		wait -= up
		t += up*boardingCost - runningCost
		i++
		// 仅当利润严格更大时更新最大利润及最小轮转次数
		if t > mx {
			mx = t
			ans = i
		}
	}
	return ans
}