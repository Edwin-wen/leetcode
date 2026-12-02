// ============================================================================
// 2322. 从树中删除边的最小分数 - 方法一：DFS + 子树异或和
// 【算法思路】
// 先计算整棵树的异或和 s。枚举每个节点 i 及其邻接点 j，将边 (i, j) 作为第一条被删除的边，把树分成两个连通块。
// 先用 dfs(i, j) 求出包含 i 且不经过 j 的连通块异或和 s1（则另一块异或和为 s ^ s1）。
// 再用 dfs2(i, j) 遍历该连通块，对块内每棵子树异或和 s2（对应删除该子树与父节点的边），三块异或和为 s ^ s1、s2、s1 ^ s2，更新极差最小值。
// 【图示推演】
// nums = [1, 5, 5, 4, 11], 整树异或 s = 1^5^5^4^11 = 14
// 删第一条边 (1, 0): 含 1 的块 {1,2,3,4} 异或 s1 = 15, 另一块 {0} 异或 s^s1 = 1
// 在 {1,2,3,4} 中删边 (1, 2): 子树 {2} 异或 s2 = 5, 剩余 {1,3,4} 异或 s1^s2 = 10
// 三块异或 {1, 5, 10} -> 分数 = 10 - 1 = 9
// 【复杂度分析】
// 时间复杂度：O(n^2)，树有 n-1 条边，枚举有向边 2(n-1) 次，每次 DFS 遍历 O(n)。
// 空间复杂度：O(n)，邻接表与递归栈空间均为 O(n)。
// ============================================================================

func minimumScore(nums []int, edges [][]int) int {
	n := len(nums)
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	s, s1 := 0, 0
	ans := math.MaxInt32
	for _, x := range nums {
		// 预计算整棵树的异或和 s
		s ^= x
	}
	var dfs func(i, fa int) int
	dfs = func(i, fa int) int {
		res := nums[i]
		for _, j := range g[i] {
			if j != fa {
				res ^= dfs(j, i)
			}
		}
		return res
	}
	var dfs2 func(i, fa int) int
	dfs2 = func(i, fa int) int {
		res := nums[i]
		for _, j := range g[i] {
			if j != fa {
				s2 := dfs2(j, i)
				res ^= s2
				// 计算三个连通块异或和的极差并更新答案
				mx := max(s^s1, s2, s1^s2)
				mn := min(s^s1, s2, s1^s2)
				ans = min(ans, mx-mn)
			}
		}
		return res
	}
	for i := 0; i < n; i++ {
		for _, j := range g[i] {
			// 枚举第一条被删边 (i, j)，求 s1 后再在块内枚举第二条边
			s1 = dfs(i, j)
			dfs2(i, j)
		}
	}
	return ans
}
