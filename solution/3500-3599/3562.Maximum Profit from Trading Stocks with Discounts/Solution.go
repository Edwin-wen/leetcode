// ============================================================================
// 3562. 折扣价交易股票的最大利润 - 方法一：树形动态规划
// 【算法思路】
// 公司层级构成以 1 为根的有向树，折扣仅取决于直属上司是否购买股票，且总预算不超过 budget，适合树形背包 DP。
// 定义 dfs(u) 返回二维数组 f[j][pre]，表示在以 u 为根的子树中、总预算不超过 j、且 u 的直属上司购买状态为 pre (0 未买，1 已买) 时的最大利润。
// 先用背包数组 nxt[j][pre] 依次合并所有子节点 v 的 DP 结果 fv（按预算 j 倒序枚举分配给子树 v 的预算 jv）；再决策节点 u 自身：不买时利润为 nxt[j][0]，购买时花费 cost = floor(present[u-1] / (pre + 1))、利润为 nxt[j - cost][1] + (future[u-1] - cost)，取两者较大值。最终答案为 dfs(1)[budget][0]。
// 【图示推演】
// 以 n = 2, present = [1, 2], future = [4, 3], hierarchy = [[1, 2]], budget = 3 为例：
// 1. 叶子节点 2：pre=0 时买需费 2 赚 1；pre=1 时半价买需费 1 赚 2 -> f2[1][1] = 2
// 2. 根节点 1 合并子树 2 得 nxt = f2；对于 pre=0, j=3：
//    不买 1：nxt[3][0] = 1；买 1 (cost=1, 赚 3)：nxt[3-1][1] + 3 = 2 + 3 = 5
// 3. 取较大值 dfs(1)[3][0] = 5
// 【复杂度分析】
// 时间复杂度：O(n * budget^2)，树上每个节点合并子节点背包耗时 O(budget^2)。
// 空间复杂度：O(n * budget)，递归栈及每层 DP 数组占用空间。
// ============================================================================

func maxProfit(n int, present []int, future []int, hierarchy [][]int, budget int) int {
	g := make([][]int, n+1)
	for _, e := range hierarchy {
		u, v := e[0], e[1]
		g[u] = append(g[u], v)
	}

	var dfs func(u int) [][2]int
	dfs = func(u int) [][2]int {
		nxt := make([][2]int, budget+1)

		for _, v := range g[u] {
			fv := dfs(v)
			for j := budget; j >= 0; j-- {
				// 倒序枚举总预算 j，将子树 v 的背包 fv 合并到 nxt
				for jv := 0; jv <= j; jv++ {
					for pre := 0; pre < 2; pre++ {
						nxt[j][pre] = max(nxt[j][pre], nxt[j-jv][pre]+fv[jv][pre])
					}
				}
			}
		}

		f := make([][2]int, budget+1)
		price := future[u-1]

		for j := 0; j <= budget; j++ {
			for pre := 0; pre < 2; pre++ {
				// 按上司购买状态 pre 计算节点 u 的实际购股成本
				cost := present[u-1] / (pre + 1)
				if j >= cost {
					buyProfit := nxt[j-cost][1] + (price - cost)
					// 比较不买 u 与买 u（令下属享受半价）的最大利润
					f[j][pre] = max(nxt[j][0], buyProfit)
				} else {
					f[j][pre] = nxt[j][0]
				}
			}
		}
		return f
	}

	return dfs(1)[budget][0]
}
