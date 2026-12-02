// ============================================================================
// 1659. 最大化网格幸福感 - 方法二：轮廓线记忆化搜索
//
// 【算法思路】
// 按格子逐个搜索 pos = 0 .. m*n - 1，用长度为 n 的三进制数 pre 维护最近 n 个已填格子的状态（轮廓线）。
// 当前格 pos 的上方邻居状态为 up = pre / 3^(n-1)，左侧邻居状态为 left = pre % 3（第 0 列时为 0）。
// 枚举当前格填 0/1/2，滚动更新轮廓线 cur = (pre % 3^(n-1)) * 3 + i，累加自身幸福感与 h[up][i] + h[left][i] 后递归。
//
// 【图示推演】
//   假设 n = 3，轮廓线 pre 保存最近 3 格 [up, ..., left]：
//     当前格 pos 填 i 后，弹出最高位 up，低位左移并拼入 i -> cur = (pre % 3^(n-1)) * 3 + i
//     本步增量 = 自身(0/120/40) + h[up][i] + h[left][i]
//     递归求解 dfs(pos + 1, cur, nic, nec) 并取最大值
//
// 【复杂度分析】
// 时间复杂度：O(m * n * 3^n * ic * ec)，每个状态仅需枚举 3 种填法。
// 空间复杂度：O(m * n * 3^n * ic * ec)，记忆化搜索状态表空间。
// ============================================================================

func getMaxGridHappiness(m int, n int, introvertsCount int, extrovertsCount int) int {
	p := int(math.Pow(3, float64(n-1)))
	h := [3][3]int{{0, 0, 0}, {0, -60, -10}, {0, -10, 40}}
	memo := make([][][][]int, m*n)
	for i := range memo {
		memo[i] = make([][][]int, p*3)
		for j := range memo[i] {
			memo[i][j] = make([][]int, introvertsCount+1)
			for k := range memo[i][j] {
				memo[i][j][k] = make([]int, extrovertsCount+1)
				for l := range memo[i][j][k] {
					memo[i][j][k][l] = -1
				}
			}
		}
	}
	var dfs func(int, int, int, int) int
	dfs = func(pos, pre, ic, ec int) int {
		if pos == m*n || (ic == 0 && ec == 0) {
			return 0
		}
		if memo[pos][pre][ic][ec] != -1 {
			return memo[pos][pre][ic][ec]
		}
		ans := 0
		// 提取轮廓线最高位作为上方邻居状态 up
		up := pre / p
		// 提取轮廓线最低位作为左侧邻居状态 left（行首置 0）
		left := pre % 3
		if pos%n == 0 {
			left = 0
		}
		for i := 0; i < 3; i++ {
			if (i == 1 && ic == 0) || (i == 2 && ec == 0) {
				continue
			}
			// 滚动轮廓线，去掉最高位并拼入当前格状态 i
			cur := pre%p*3 + i
			nic, nec := ic, ec
			c := 0
			if i == 1 {
				nic--
				c = 120
			} else if i == 2 {
				nec--
				c = 40
			}
			// 计算当前格与上、左邻居的幸福感修正
			a := h[up][i] + h[left][i]
			b := dfs(pos+1, cur, nic, nec)
			ans = max(ans, a+b+c)
		}
		memo[pos][pre][ic][ec] = ans
		return ans
	}
	return dfs(0, 0, introvertsCount, extrovertsCount)
}