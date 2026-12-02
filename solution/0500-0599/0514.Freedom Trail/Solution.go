// ============================================================================
// 514. 自由之路 - 方法一：动态规划
//
// 【算法思路】
// 预处理 ring 中每个字母出现的所有下标列表 pos[c]。设 key 长 m、ring 长 n，定义 f[i][j] 为拼写完 key[0..i] 且指针恰好停在 ring[j] 处的最少总步数。
// 首字符从下标 0 旋转至 j 并确认，故 f[0][j] = min(j, n - j) + 1；对于 i >= 1，从上一字符的所有合法位置 k 转移：f[i][j] = min(f[i-1][k] + min(|j-k|, n - |j-k|) + 1)，答案为 f[m-1] 的最小值。
//
// 【图示推演】
// 以 ring = 「godding」(n = 7), key = 「gd」(m = 2) 为例：
// pos['g'] = [0, 6], pos['d'] = [2, 3]
// i=0 ('g'): f[0][0] = min(0, 7)+1 = 1, f[0][6] = min(6, 1)+1 = 2
// i=1 ('d'): j=2 由 k=0 转移得 1 + min(2, 5) + 1 = 4（最小），返回 4
//
// 【复杂度分析】
// 时间复杂度 O(m * n^2)，空间复杂度 O(m * n)。
// ============================================================================

func findRotateSteps(ring string, key string) int {
	m, n := len(key), len(ring)
	pos := [26][]int{}
	// 记录 ring 中各字母的所有出现下标
	for j, c := range ring {
		pos[c-'a'] = append(pos[c-'a'], j)
	}
	f := make([][]int, m)
	for i := range f {
		f[i] = make([]int, n)
		for j := range f[i] {
			f[i][j] = 1 << 30
		}
	}
	// 初始化 key[0] 各候选位置的最小步数
	for _, j := range pos[key[0]-'a'] {
		f[0][j] = min(j, n-j) + 1
	}
	for i := 1; i < m; i++ {
		for _, j := range pos[key[i]-'a'] {
			for _, k := range pos[key[i-1]-'a'] {
				// 状态转移：累加从上一对齐位置 k 旋转到 j 的最短弧长并加 1
				f[i][j] = min(f[i][j], f[i-1][k]+min(abs(j-k), n-abs(j-k))+1)
			}
		}
	}
	ans := 1 << 30
	for _, j := range pos[key[m-1]-'a'] {
		ans = min(ans, f[m-1][j])
	}
	return ans
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}