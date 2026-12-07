// ============================================================================
// 3965. 任务完成时间 I - 方法一：DFS
//
// 【算法思路】
// 任务依赖构成以 0 为根的有向树，非叶任务的完成时间依赖于其所有子任务的最早与最晚完成时间，适合自底向上后序 DFS。
// 叶子节点直接返回 baseTime[i]；非叶节点遍历子节点求出 earliest 与 latest，自身耗时 ownDuration = (latest - earliest) + baseTime[i]，总完成时间为 latest + ownDuration。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2]], baseTime = [9,5,3]
// 树结构：0(9) -> 1(5) -> 2(3)
// 自底向上计算：
//   dfs(2) = 3 (叶子)
//   dfs(1)：earliest=3, latest=3, own=(3-3)+5=5 -> 3+5 = 8
//   dfs(0)：earliest=8, latest=8, own=(8-8)+9=9 -> 8+9 = 17
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点与每条边恰好访问一次。
// - 空间复杂度：O(n)，邻接表与递归栈空间均为 O(n)。
// ============================================================================

func finishTime(n int, edges [][]int, baseTime []int) int64 {
	g := make([][]int, n)

	// 根据边列表构建有向树邻接表
	for _, e := range edges {
		g[e[0]] = append(g[e[0]], e[1])
	}

	var dfs func(int) int64

	dfs = func(i int) int64 {
		// 叶子节点直接返回基础耗时
		if len(g[i]) == 0 {
			return int64(baseTime[i])
		}

		var INF int64 = 1 << 62
		var earliest int64 = INF
		var latest int64 = -INF

		// 遍历子节点收集最早完成时间 earliest 与最晚完成时间 latest
		for _, j := range g[i] {
			a := dfs(j)
			earliest = min(earliest, a)
			latest = max(latest, a)
		}

		// 计算自身耗时并返回当前任务的最终完成时间
		ownDuration := (latest - earliest) + int64(baseTime[i])
		return latest + ownDuration
	}

	return dfs(0)
}
