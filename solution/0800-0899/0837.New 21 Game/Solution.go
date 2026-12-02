// ============================================================================
// 837. 新 21 点 - 方法一：记忆化搜索 + 差分优化
// 【算法思路】
// 定义 dfs(i) 表示当前得分为 i 时，最终停止抽牌后分数不超过 n 的概率。当 i >= k 时停止抽牌，返回 1（若 i <= n）或 0。
// 朴素转移 dfs(i) = (dfs(i+1) + ... + dfs(i+maxPts)) / maxPts 单次耗时 O(maxPts)。将 dfs(i) 与 dfs(i+1) 两式相减消去中间项，得到 O(1) 差分递推式：
// 当 i < k - 1 时，dfs(i) = dfs(i+1) + (dfs(i+1) - dfs(i+maxPts+1)) / maxPts；而边界 i = k - 1 可直接闭式计算为 min(n - k + 1, maxPts) / maxPts。
// 【图示推演】
// 以 n = 6, k = 1, maxPts = 10 为例：
//   dfs(0): 0 == k - 1，直接闭式计算 min(6 - 1 + 1, 10) / 10 = 6 / 10 = 0.6。
// 以 n = 3, k = 2, maxPts = 2 为例：
//   dfs(1) = min(3-2+1, 2)/2 = 1.0；dfs(2)=1, dfs(3)=1
//   dfs(0) = dfs(1) + (dfs(1) - dfs(3)) / 2 = 1.0 + (1.0 - 1.0) / 2 = 1.0。
// 【复杂度分析】
// 时间复杂度：O(k)，每个状态 i ∈ [0, k) 仅计算一次，单次转移 O(1)。
// 空间复杂度：O(k)，用于记忆化数组与递归栈。
// ============================================================================

func new21Game(n int, k int, maxPts int) float64 {
	f := make([]float64, k)
	var dfs func(int) float64
	dfs = func(i int) float64 {
		// 点数达到 k 停止抽牌，判断是否不超过 n
		if i >= k {
			if i <= n {
				return 1
			}
			return 0
		}
		if i == k-1 {
			// i == k-1 时一步结束，闭式计算成功概率
			return float64(min(n-k+1, maxPts)) / float64(maxPts)
		}
		if f[i] > 0 {
			return f[i]
		}
		// 差分递推公式，O(1) 计算 dfs(i) 并记忆化
		f[i] = dfs(i+1) + (dfs(i+1)-dfs(i+maxPts+1))/float64(maxPts)
		return f[i]
	}
	return dfs(0)
}
