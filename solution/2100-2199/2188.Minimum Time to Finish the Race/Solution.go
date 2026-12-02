// ============================================================================
// 2188. 完成比赛的最少时间 - 方法一：预处理 + 动态规划
// 【算法思路】
// 连续使用同一条轮胎 (f, r) 跑第 i 圈耗时为 f * r^(i-1)。一旦单圈耗时超过 changeTime + f，就不如换新胎再跑一圈；由于 r >= 2 且 changeTime <= 10^5，单条轮胎最多连续使用 17 圈。
// 先预处理 cost[i] 表示用同一条轮胎连续跑 i 圈（1 <= i <= 17）的最小总耗时。再定义 f[i] 为跑完 i 圈的最小耗时，枚举最后一段连跑的圈数 j，状态转移为 f[i] = min(f[i - j] + cost[j]) + changeTime；初始化 f[0] = -changeTime 以抵消首段无需换胎的开销。
// 【图示推演】
// 以 tires = [[2,3],[3,4]], changeTime = 5, numLaps = 4 为例：
// 预处理 cost：cost[1]=2(胎0), cost[2]=2+6=8(胎0), 第3圈耗时18 > 5+2 停止
// 初始化 f[0] = -5
// f[1] = f[0] + cost[1] + 5 = 2
// f[2] = min(f[1]+cost[1], f[0]+cost[2]) + 5 = min(4, 3) + 5 = 8
// f[3] = min(f[2]+2, f[1]+8) + 5 = 15
// f[4] = min(f[3]+2, f[2]+8) + 5 = 21
// 【复杂度分析】
// 时间复杂度：O((n + numLaps) * log(changeTime))，其中 n 为轮胎种类数，单胎连跑上限约 17 圈。
// 空间复杂度：O(numLaps + log(changeTime))。
// ============================================================================

func minimumFinishTime(tires [][]int, changeTime int, numLaps int) int {
	const inf = 1 << 30
	// 预处理同一条轮胎连跑 i 圈的最小耗时 cost[i]
	cost := [18]int{}
	for i := range cost {
		cost[i] = inf
	}
	for _, e := range tires {
		f, r := e[0], e[1]
		s, t := 0, f
		// 单圈耗时不超过 changeTime + f 时才可能不换胎继续跑
		for i := 1; t <= changeTime+f; i++ {
			s += t
			cost[i] = min(cost[i], s)
			t *= r
		}
	}
	f := make([]int, numLaps+1)
	for i := range f {
		f[i] = inf
	}
	// f[0] 设为 -changeTime 以抵消首段无需换胎的开销
	f[0] = -changeTime
	for i := 1; i <= numLaps; i++ {
		for j := 1; j < min(18, i+1); j++ {
			// 枚举最后一段连跑圈数 j 更新 f[i]
			f[i] = min(f[i], f[i-j]+cost[j])
		}
		f[i] += changeTime
	}
	return f[numLaps]
}