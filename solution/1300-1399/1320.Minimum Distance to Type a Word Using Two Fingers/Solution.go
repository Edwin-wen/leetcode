// ============================================================================
// 1320. 二指输入的的最小距离 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j][k] 表示输入完 word[i] 后，左手在字母 j、右手在字母 k 时的最小总移动距离（字母映射为 0..25，坐标为 (x/6, x%6)）。
// 初始输入 word[0] 时任意一指落在 word[0]、另一指在任意位置 j 代价均为 0。转移第 i 个字母 b（上一字母为 a）时，分别考虑「继续移动刚按过 a 的手指到 b」以及「移动另一根位于 k 的手指到 b（此时刚按过 a 的手指停在 a）」两种情况。
// 【图示推演】
// 示例：word = 「CAKE」(C=2, A=0, K=10, E=4)
// i=0 (C): f[0][C][*] = 0, f[0][*][C] = 0
// i=1 (A): 左手 C->A 代价 dist(C,A)=2 -> f[1][A][K]=2
// i=2 (K): 右手初始就在 K -> f[2][A][K]=2 + dist(K,K)=2
// i=3 (E): 右手 K->E 代价 dist(K,E)=1 -> f[3][A][E]=3 => 答案 3
// 【复杂度分析】
// 时间复杂度：O(n * 26^2)，虽然内层在 j == a 时有 26 次循环，但 j == a 仅触发一次，每步实际转移为 O(26)。
// 空间复杂度：O(n * 26^2)，用于存储三维 DP 数组 f。
// ============================================================================

func minimumDistance(word string) int {
	n := len(word)
	f := make([][26][26]int, n)
	const inf = 1 << 30
	for i := range f {
		for j := range f[i] {
			for k := range f[i][j] {
				f[i][j][k] = inf
			}
		}
	}
	for j := range f[0] {
		// 首字母任一指落位、另一指任意位置，初始移动代价为 0
		f[0][word[0]-'A'][j] = 0
		f[0][j][word[0]-'A'] = 0
	}
	dist := func(a, b int) int {
		x1, y1 := a/6, a%6
		x2, y2 := b/6, b%6
		// 计算 6 列布局下两字母坐标的曼哈顿距离
		return abs(x1-x2) + abs(y1-y2)
	}
	for i := 1; i < n; i++ {
		a, b := int(word[i-1]-'A'), int(word[i]-'A')
		d := dist(a, b)
		for j := 0; j < 26; j++ {
			// 继续移动刚按过 a 的手指到 b
			f[i][b][j] = min(f[i][b][j], f[i-1][a][j]+d)
			f[i][j][b] = min(f[i][j][b], f[i-1][j][a]+d)
			if j == a {
				for k := 0; k < 26; k++ {
					t := dist(k, b)
					// 切换另一根原在 k 的手指移动到 b
					f[i][b][j] = min(f[i][b][j], f[i-1][k][a]+t)
					f[i][j][b] = min(f[i][j][b], f[i-1][a][k]+t)
				}
			}
		}
	}
	ans := inf
	for j := 0; j < 26; j++ {
		ans = min(ans, f[n-1][word[n-1]-'A'][j])
		ans = min(ans, f[n-1][j][word[n-1]-'A'])
	}
	return ans
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}