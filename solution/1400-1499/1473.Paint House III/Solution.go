// ============================================================================
// 1473. 粉刷房子 III - 方法一：动态规划
//
// 【算法思路】
// 1. 定义三维状态 f[i][j][k]：将前 i+1 栋房子（下标 0..i）涂色完成，第 i 栋颜色为 j（1..n），且恰好形成 k 个街区的最小总花费。
// 2. 初始化第 0 栋房子：若未涂色则对每种颜色 j 令 f[0][j][1] = cost[0][j-1]；若已涂色则仅 f[0][houses[0]][1] = 0，其余状态为无穷大。
// 3. 状态转移：遍历 i = 1..m-1，若第 i 栋未涂色则枚举当前颜色 j 并加上 cost[i][j-1]，若已涂色则颜色固定为 houses[i] 且花费为 0。
//    枚举街区数 k 和上一栋颜色 j0：若 j == j0 则街区数不变，从 f[i-1][j][k] 转移；若 j != j0 则新增街区，从 f[i-1][j0][k-1] 转移。
// 4. 最终在 f[m-1][1..n][target] 中取最小值，若仍为无穷大则说明无合法方案，返回 -1。
//
// 【图示推演】
// 状态转移示意（第 i 栋颜色 j，街区数 k，涂色花费 c）：
//   同色延续 (j0 == j) : f[i-1][j][k]   + c --╲
//                                              +--> min -> f[i][j][k]
//   异色新街区 (j0 != j): f[i-1][j0][k-1] + c --╱
//   边界：k <= min(target, i + 1)，已涂色房子 c = 0 且 j 固定。
//
// 【复杂度分析】
// - 时间复杂度：O(m * n^2 * target)，四层循环分别枚举房子、当前颜色、街区数与前一栋颜色。
// - 空间复杂度：O(m * n * target)，用于存储三维 DP 状态表。
// ============================================================================

func minCost(houses []int, cost [][]int, m int, n int, target int) int {
	f := make([][][]int, m)
	const inf = 1 << 30
	// 初始化三维 DP 切片为无穷大 inf
	for i := range f {
		f[i] = make([][]int, n+1)
		for j := range f[i] {
			f[i][j] = make([]int, target+1)
			for k := range f[i][j] {
				f[i][j][k] = inf
			}
		}
	}
	// 初始化第 0 栋房子的状态
	if houses[0] == 0 {
		for j := 1; j <= n; j++ {
			f[0][j][1] = cost[0][j-1]
		}
	} else {
		f[0][houses[0]][1] = 0
	}
	for i := 1; i < m; i++ {
		if houses[i] == 0 {
			for j := 1; j <= n; j++ {
				for k := 1; k <= target && k <= i+1; k++ {
					for j0 := 1; j0 <= n; j0++ {
						if j == j0 {
							// 同色转移：街区数不变，累加当前涂色花费
							f[i][j][k] = min(f[i][j][k], f[i-1][j][k]+cost[i][j-1])
						} else {
							// 异色转移：街区数加 1，累加当前涂色花费
							f[i][j][k] = min(f[i][j][k], f[i-1][j0][k-1]+cost[i][j-1])
						}
					}
				}
			}
		} else {
			j := houses[i]
			for k := 1; k <= target && k <= i+1; k++ {
				for j0 := 1; j0 <= n; j0++ {
					if j == j0 {
						f[i][j][k] = min(f[i][j][k], f[i-1][j][k])
					} else {
						f[i][j][k] = min(f[i][j][k], f[i-1][j0][k-1])
					}
				}
			}
		}
	}
	ans := inf
	for j := 1; j <= n; j++ {
		// 汇总最后一栋房子形成 target 个街区的最小花费
		ans = min(ans, f[m-1][j][target])
	}
	if ans == inf {
		return -1
	}
	return ans
}