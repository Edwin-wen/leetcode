// ============================================================================
// 2467. 树上最大得分和路径 - 方法一：两次 DFS
// 【算法思路】
// 树上任意两点间路径唯一，因此 Bob 从 bob 到根节点 0 的路径是固定的。先通过第一次 DFS 找出该路径，并记录 Bob 到达各节点的时间 ts[i]（未经过的节点设为哨兵 n）。
// 再通过第二次 DFS 模拟 Alice 从节点 0 向所有叶子节点移动，携带当前到达时间 t 与累计得分 v。
// 在节点 i 处：若 t < ts[i] 则 Alice 独得 amount[i]；若 t == ts[i] 则与 Bob 平分 amount[i]/2；若 t > ts[i] 则门已被打开得 0 分。到达叶子节点时更新最大净得分。
// 【图示推演】
// 树结构: 0 - 1 - 3 - 4 (bob=3), 1 - 2
// 第一次 DFS (Bob 路线 3->1->0):
//   ts[3]=0, ts[1]=1, ts[0]=2, 其余 ts[2]=ts[4]=n
// 第二次 DFS (Alice 从 0 出发):
//   0 (t=0 < ts[0]=2): 独得 amount[0]
//   1 (t=1 == ts[1]=1): 平分 amount[1]/2
//   ├─ 2 (t=2 < n, 叶子): 独得 amount[2] -> 更新 ans
//   └─ 3 (t=2 > ts[3]=0): 门已开(+0) -> 4 (t=3 < n, 叶子): 独得 amount[4] -> 更新 ans
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为树中节点数，建图与两次 DFS 各访问每个节点至多一次。
// 空间复杂度：O(n)，邻接表、时间数组及递归栈空间均为 O(n)。
// ============================================================================

func mostProfitablePath(edges [][]int, bob int, amount []int) int {
	n := len(edges) + 1
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	ts := make([]int, n)
	for i := range ts {
		// 未经过的节点默认到达时间为哨兵 n
		ts[i] = n
	}
	var dfs1 func(int, int, int) bool
	dfs1 = func(i, fa, t int) bool {
		if i == 0 {
			ts[i] = min(ts[i], t)
			return true
		}
		for _, j := range g[i] {
			if j != fa && dfs1(j, i, t+1) {
				// 回溯标记 Bob 从 bob 到 0 路径上各节点的到达时刻
				ts[j] = min(ts[j], t+1)
				return true
			}
		}
		return false
	}
	dfs1(bob, -1, 0)
	ts[bob] = 0
	ans := -0x3f3f3f3f
	var dfs2 func(int, int, int, int)
	dfs2 = func(i, fa, t, v int) {
		// 同时到达平分收益，更早到达独享收益
		if t == ts[i] {
			v += amount[i] >> 1
		} else if t < ts[i] {
			v += amount[i]
		}
		// 判断当前节点是否为叶子节点并更新最优解
		if len(g[i]) == 1 && g[i][0] == fa {
			ans = max(ans, v)
			return
		}
		for _, j := range g[i] {
			if j != fa {
				dfs2(j, i, t+1, v)
			}
		}
	}
	dfs2(0, -1, 0, 0)
	return ans
}
