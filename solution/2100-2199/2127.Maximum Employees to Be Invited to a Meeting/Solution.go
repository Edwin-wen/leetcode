// ============================================================================
// 2127. 参加会议的最多员工数 - 方法一：图的最大环 + 最长链
// 【算法思路】
// 每位员工恰有一条出边指向喜欢的员工，因此有向图由若干互不相交的基环内向树组成。圆桌安排只有两种合法形态：
// 1）选取一个长度 >= 3 的最大环单独入座；2）选取所有长度为 2 的互喜欢二元环，每个端点各接上指向它的最长入链，且多个二元环组件可以同时入座。通过遍历找最大环、拓扑排序求各点最长入链 dist，取两者较大值。
// 【图示推演】
// 以 favorite = [2, 2, 1, 2] 为例 (0->2, 3->2, 1<->2)：
//   二元环: 1 <-> 2，指向 2 的最长链为 0->2 (或 3->2)，故 dist[2] = 2, dist[1] = 1
//   所有二元环贡献和 = dist[1] + dist[2] = 1 + 2 = 3
//   最大环长 = 2，最终答案 = max(2, 3) = 3
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为员工数量。
// ============================================================================

func maximumInvitations(favorite []int) int {
	// 分别计算最大环长度与所有二元环及其最长入链之和
	a, b := maxCycle(favorite), topologicalSort(favorite)
	return max(a, b)
}

func maxCycle(fa []int) int {
	n := len(fa)
	vis := make([]bool, n)
	ans := 0
	for i := range fa {
		if vis[i] {
			continue
		}
		j := i
		cycle := []int{}
		for !vis[j] {
			cycle = append(cycle, j)
			vis[j] = true
			j = fa[j]
		}
		for k, v := range cycle {
			// 若终点 j 在本次路径 cycle 中，则形成长度为 len(cycle) - k 的环
			if v == j {
				ans = max(ans, len(cycle)-k)
				break
			}
		}
	}
	return ans
}

func topologicalSort(fa []int) int {
	n := len(fa)
	indeg := make([]int, n)
	dist := make([]int, n)
	for i := range fa {
		dist[i] = 1
	}
	for _, v := range fa {
		indeg[v]++
	}
	q := []int{}
	for i, v := range indeg {
		if v == 0 {
			q = append(q, i)
		}
	}
	for len(q) > 0 {
		i := q[0]
		q = q[1:]
		// 拓扑剥离非环节点，递推更新指向 fa[i] 的最长链长度
		dist[fa[i]] = max(dist[fa[i]], dist[i]+1)
		indeg[fa[i]]--
		if indeg[fa[i]] == 0 {
			q = append(q, fa[i])
		}
	}
	ans := 0
	for i := range fa {
		if i == fa[fa[i]] {
			ans += dist[i]
		}
	}
	return ans
}