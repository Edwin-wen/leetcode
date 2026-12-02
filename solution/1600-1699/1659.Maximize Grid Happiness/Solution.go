// ============================================================================
// 1659. 最大化网格幸福感 - 方法一：三进制状态压缩 + 记忆化搜索
//
// 【算法思路】
// 每格有 3 种状态：0 空置、1 内向、2 外向，因此一行可用长度 n 的三进制数表示（共 3^n <= 243 种）。
// 先预处理每种行状态 cur 的行内幸福感 f[cur]、消耗的内向/外向人数 ix[cur]/ex[cur]，以及任意两相邻行之间的贡献 g[pre][cur]。
// 定义记忆化搜索 dfs(i, pre, ic, ec) 表示第 i 行起、上一行状态为 pre、剩余 ic 个内向和 ec 个外向时的最大幸福感。
//
// 【图示推演】
//   相邻两格修正矩阵 h[x][y]（双方合计）：
//     (内, 内) -> -30-30 = -60
//     (内, 外) -> -30+20 = -10
//     (外, 外) -> +20+20 = +40
//   状态转移：dfs(i, pre, ic, ec) = max(f[cur] + g[pre][cur] + dfs(i+1, cur, ic-ix[cur], ec-ex[cur]))
//
// 【复杂度分析】
// 时间复杂度：O(m * 3^(2n) * ic * ec)，预处理 g 为 O(n * 3^(2n))，搜索每个状态枚举 3^n 种当前行。
// 空间复杂度：O(m * 3^n * ic * ec + 3^(2n))，记忆化数组与行间贡献表空间。
// ============================================================================

func getMaxGridHappiness(m int, n int, introvertsCount int, extrovertsCount int) int {
	mx := int(math.Pow(3, float64(n)))
	f := make([]int, mx)
	g := make([][]int, mx)
	// 相邻两格双向幸福感修正矩阵 h
	h := [3][3]int{{0, 0, 0}, {0, -60, -10}, {0, -10, 40}}
	bits := make([][]int, mx)
	ix := make([]int, mx)
	ex := make([]int, mx)
	memo := make([][][][]int, m)
	for i := range g {
		g[i] = make([]int, mx)
		bits[i] = make([]int, n)
	}
	for i := range memo {
		memo[i] = make([][][]int, mx)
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
	for i := 0; i < mx; i++ {
		mask := i
		for j := 0; j < n; j++ {
			// 解码三进制行状态，预处理行内得分 f 与人数 ix/ex
			x := mask % 3
			mask /= 3
			bits[i][j] = x
			if x == 1 {
				ix[i]++
				f[i] += 120
			} else if x == 2 {
				ex[i]++
				f[i] += 40
			}
			if j > 0 {
				f[i] += h[x][bits[i][j-1]]
			}
		}
	}
	for i := 0; i < mx; i++ {
		for j := 0; j < mx; j++ {
			for k := 0; k < n; k++ {
				// 预处理相邻两行之间的纵向幸福感贡献 g[i][j]
				g[i][j] += h[bits[i][k]][bits[j][k]]
			}
		}
	}
	var dfs func(int, int, int, int) int
	dfs = func(i, pre, ic, ec int) int {
		if i == m || (ic == 0 && ec == 0) {
			return 0
		}
		if memo[i][pre][ic][ec] != -1 {
			return memo[i][pre][ic][ec]
		}
		ans := 0
		for cur := 0; cur < mx; cur++ {
			if ix[cur] <= ic && ex[cur] <= ec {
				// 枚举合法的当前行状态 cur 并递归转移
				ans = max(ans, f[cur]+g[pre][cur]+dfs(i+1, cur, ic-ix[cur], ec-ex[cur]))
			}
		}
		memo[i][pre][ic][ec] = ans
		return ans
	}
	return dfs(0, 0, introvertsCount, extrovertsCount)
}