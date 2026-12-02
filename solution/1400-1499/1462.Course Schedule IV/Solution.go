// ============================================================================
// 1462. 课程表 IV - 方法一：Floyd 算法
// 【算法思路】
// 判断课程 u 是否为课程 v 的先修课程，本质上是求有向图的传递闭包（全源可达性）。
// 使用布尔矩阵 f[i][j] 记录 i 能否到达 j，通过 Floyd 三重循环枚举中转点 k，若 f[i][k] 且 f[k][j] 则置 f[i][j] 为 true，之后 O(1) 回答每次查询。
// 【图示推演】
// 先修关系: 0 -> 1, 1 -> 2
// 初始矩阵: f[0][1] = true, f[1][2] = true
// 枚举中转点 k = 1: f[0][1] && f[1][2] 成立 -> f[0][2] = true
// 查询 [0, 2] -> 直接查表得 true
// 【复杂度分析】
// 时间复杂度：O(n^3 + q)，空间复杂度：O(n^2)，其中 n 为课程数，q 为查询数。
// ============================================================================

func checkIfPrerequisite(n int, prerequisites [][]int, queries [][]int) (ans []bool) {
	f := make([][]bool, n)
	for i := range f {
		f[i] = make([]bool, n)
	}
	for _, p := range prerequisites {
		// 标记直接先修关系
		f[p[0]][p[1]] = true
	}
	for k := 0; k < n; k++ {
		for i := 0; i < n; i++ {
			for j := 0; j < n; j++ {
				// 通过中转节点 k 更新 i 到 j 的可达性
				f[i][j] = f[i][j] || (f[i][k] && f[k][j])
			}
		}
	}
	for _, q := range queries {
		// 直接从传递闭包矩阵中获取查询结果
		ans = append(ans, f[q[0]][q[1]])
	}
	return
}