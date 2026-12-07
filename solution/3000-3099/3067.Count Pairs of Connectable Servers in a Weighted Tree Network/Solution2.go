// ============================================================================
// 3067. 在带权树网络中统计可连接服务器对数目 - 方法二：枚举 + 显式栈
//
// 【算法思路】
// 与方法一思想相同，固定中转点 a 后分别统计各相邻分支内到 a 的距离能被 signalSpeed 整除的节点数 t，
// 并利用前缀累计 s 按 ans[a] += s * t 计算跨分支配对数。
// 为避免树退化为链时递归过深导致栈溢出（如 Python 递归深度限制），
// 改用显式栈模拟 DFS：栈中存放三元组 (当前节点, 父节点, 到 a 的累计距离)，迭代统计合法节点数。
//
// 【图示推演】
// 从邻居 b 出发，初始栈 stk = [(b, a, w)]：
//   弹出 (u, parent, ws)：若 ws % signalSpeed == 0 则 cnt += 1
//   将 u 除 parent 外的所有邻居 (v, u, ws + w_uv) 压栈
// 栈空后返回 cnt，与此前分支累计 s 相乘加入 ans[a]。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为节点数，枚举 n 个中转点，每次迭代遍历整棵树 O(n)。
// 空间复杂度：O(n)，邻接表与显式栈所需空间。
// ============================================================================

func countPairsOfConnectableServers(edges [][]int, signalSpeed int) []int {
	n := len(edges) + 1
	type pair struct{ x, w int }
	g := make([][]pair, n)
	for _, e := range edges {
		a, b, w := e[0], e[1], e[2]
		g[a] = append(g[a], pair{b, w})
		g[b] = append(g[b], pair{a, w})
	}
	count := func(start, fa, dist int) int {
		cnt := 0
		// 用显式栈保存 (当前节点, 父节点, 累计距离) 替代递归
		stk := [][3]int{{start, fa, dist}}
		for len(stk) > 0 {
			cur := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			a, parent, ws := cur[0], cur[1], cur[2]
			// 累计距离能被 signalSpeed 整除时计数加一
			if ws%signalSpeed == 0 {
				cnt++
			}
			for _, e := range g[a] {
				b, w := e.x, e.w
				if b != parent {
					stk = append(stk, [3]int{b, a, ws + w})
				}
			}
		}
		return cnt
	}
	ans := make([]int, n)
	for a := 0; a < n; a++ {
		s := 0
		for _, e := range g[a] {
			t := count(e.x, a, e.w)
			// 当前分支的 t 个合法节点与此前分支累计的 s 个节点两两配对
			ans[a] += s * t
			s += t
		}
	}
	return ans
}
