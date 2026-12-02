// ============================================================================
// 2184. 建造坚实的砖墙的方法数 - 方法一：DFS + 动态规划
// 【算法思路】
// 由于 width <= 10，单层砖块的合法排列总数较少。先通过 DFS 枚举所有总宽度恰好为 width 的砖块排列存入数组。
// 接着两两检查排列是否相容：用双指针比较两排砖块的前缀和（即内部砖缝位置），若除首尾外不存在相同砖缝，则在邻接表 g 中连边。最后使用动态规划，dp[i][j] 表示第 i 层使用第 j 种排列的方案数，从上一层所有相容状态转移累加并取模。
// 【图示推演】
// 以 height = 2, width = 3, bricks = [1, 2] 为例：
// DFS 得到单层合法排列：0:[1,1,1] (缝1,2), 1:[1,2] (缝1), 2:[2,1] (缝2)
// 相容关系 g：0 与谁都不相容(含缝1和2)；1 与 2 相容；2 与 1 相容
// 第 0 层：dp[0] = [1, 1, 1]
// 第 1 层：dp[1][0]=0, dp[1][1]=dp[0][2]=1, dp[1][2]=dp[0][1]=1
// 总方案数：0 + 1 + 1 = 2
// 【复杂度分析】
// 时间复杂度：O(height * n^2)，其中 n 为单层合法排列数（width <= 10 时 n <= 512）。
// 空间复杂度：O(n^2 + height * n)，用于存储相容图 g 和 DP 表。
// ============================================================================

func buildWall(height int, width int, bricks []int) int {
	mod := int(1e9) + 7
	res := [][]int{}
	t := []int{}
	var dfs func(int)
	dfs = func(v int) {
		if v > width {
			return
		}
		// 累加宽度等于 width 时，拷贝当前路径存入合法排列集 res
		if v == width {
			res = append(res, slices.Clone(t))
			return
		}
		for _, x := range bricks {
			t = append(t, x)
			dfs(v + x)
			t = t[:len(t)-1]
		}
	}
	check := func(a, b []int) bool {
		s1, s2 := a[0], b[0]
		i, j := 1, 1
		// 双指针比较两排砖块的前缀和，判断内部砖缝是否重合
		for i < len(a) && j < len(b) {
			if s1 == s2 {
				return false
			}
			if s1 < s2 {
				s1 += a[i]
				i++
			} else {
				s2 += b[j]
				j++
			}
		}
		return true
	}
	dfs(0)
	n := len(res)
	g := make([][]int, n)
	// 枚举所有排列对，建立相容转移图 g
	for i := 0; i < n; i++ {
		if check(res[i], res[i]) {
			g[i] = append(g[i], i)
		}
		for j := i + 1; j < n; j++ {
			if check(res[i], res[j]) {
				g[i] = append(g[i], j)
				g[j] = append(g[j], i)
			}
		}
	}
	dp := make([][]int, height)
	for i := range dp {
		dp[i] = make([]int, n)
	}
	// 第 0 层每种单层排列的方案数初始化为 1
	for j := 0; j < n; j++ {
		dp[0][j] = 1
	}
	for i := 1; i < height; i++ {
		for j := 0; j < n; j++ {
			// 按层进行 DP 转移，累加所有相容上一层状态的方案数
			for _, k := range g[j] {
				dp[i][j] += dp[i-1][k]
				dp[i][j] %= mod
			}
		}
	}
	ans := 0
	for j := 0; j < n; j++ {
		ans += dp[height-1][j]
		ans %= mod
	}
	return ans
}