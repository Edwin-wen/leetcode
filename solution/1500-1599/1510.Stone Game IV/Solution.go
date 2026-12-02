// ============================================================================
// 1510. 石子游戏 IV - 方法一：记忆化搜索
// 【算法思路】
// 博弈局面仅由当前剩余石子数 i 决定：定义 dfs(i) 表示剩余 i 个石子时先手是否必胜，i <= 0 时无法操作为必败态 false。
// 枚举所有合法平方数取法 j^2 <= i，只要存在某个后继状态 dfs(i - j^2) 为 false（对手必败），当前状态即为必胜态 true；用数组或缓存记忆化避免重复计算。
// 【图示推演】
// n = 4: dfs(0)=F, dfs(1): 取1->dfs(0)=F => T
// dfs(2): 取1->dfs(1)=T => F; dfs(3): 取1->dfs(2)=F => T
// dfs(4): 取4->dfs(0)=F => T (Alice 必胜)
// 【复杂度分析】
// 时间复杂度：O(n * sqrt(n))，空间复杂度：O(n)。
// ============================================================================

func winnerSquareGame(n int) bool {
	f := make([]int8, n+1)

	var dfs func(int) bool
	dfs = func(i int) bool {
		if i <= 0 {
			return false
		}
		// 若状态 i 已计算过则直接返回缓存结果
		if f[i] != 0 {
			return f[i] == 1
		}
		k := int(math.Sqrt(float64(i)))
		for j := 1; j <= k; j++ {
			// 存在某种平方数取法使对手必败，则当前必胜
			if !dfs(i - j*j) {
				f[i] = 1
				return true
			}
		}
		// 记录当前状态为必败态
		f[i] = -1
		return false
	}

	return dfs(n)
}
