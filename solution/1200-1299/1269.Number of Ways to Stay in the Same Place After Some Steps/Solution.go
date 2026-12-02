// ============================================================================
// 1269. 停在原地的方案数 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示当前位于下标 i、还剩余 j 步操作时，最终恰好停在下标 0 的方案数，答案为 dfs(0, steps)。
// 虽然 arrLen 可达 10^6，但 steps <= 500，若当前位置 i > j 则即使每步向左也无法回到原点，直接剪枝返回 0；同样越界（i < 0 或 i >= arrLen 或 j < 0）返回 0。
// 当 i == 0 && j == 0 时找到一种合法方案返回 1；否则枚举本步偏移量 k in {-1, 0, 1}（左移、不动、右移），累加 dfs(i + k, j - 1) 并对 10^9 + 7 取模，使用二维数组 f 记忆化。
//
// 【图示推演】
// steps = 3, arrLen = 2:
// dfs(0, 3) = dfs(0, 2) + dfs(1, 2) (左移越界为 0)
// dfs(0, 2) = dfs(0, 1) + dfs(1, 1) = 1 + 1 = 2
// dfs(1, 2) = dfs(0, 1) + dfs(1, 1) = 1 + 1 = 2 (位置 2 越界) -> 总计 2 + 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(steps^2)，有效状态数不超过 steps * steps，每个状态转移 O(1)。
// 空间复杂度：O(steps^2)，用于记忆化表 f 与递归栈。
// ============================================================================

func numWays(steps int, arrLen int) int {
	const mod int = 1e9 + 7
	f := make([][]int, steps)
	for i := range f {
		f[i] = make([]int, steps+1)
		for j := range f[i] {
			f[i][j] = -1
		}
	}
	var dfs func(i, j int) int
	dfs = func(i, j int) (ans int) {
		// 剪枝：位置越界或 i > j 无法返回原点时返回 0
		if i > j || i >= arrLen || i < 0 || j < 0 {
			return 0
		}
		// 到达终点状态 (0, 0) 返回 1
		if i == 0 && j == 0 {
			return 1
		}
		if f[i][j] != -1 {
			return f[i][j]
		}
		for k := -1; k <= 1; k++ {
			// 累加左移、不动、右移三种转移方案数并取模
			ans += dfs(i+k, j-1)
			ans %= mod
		}
		f[i][j] = ans
		return
	}
	return dfs(0, steps)
}