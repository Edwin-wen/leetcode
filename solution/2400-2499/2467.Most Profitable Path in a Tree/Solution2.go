// ============================================================================
// 2467. 树上最大得分和路径 - 方法二：两次显式栈迭代遍历
// 【算法思路】
// 为避免链状树导致递归深度达到 O(n) 引发栈溢出，改用显式栈进行两次迭代遍历。
// 第一次用显式栈从根节点 0 遍历整棵树，记录每个节点的父节点 parent[j] = i；随后从 bob 沿 parent 一路回溯到 0，直接写入 Bob 的到达时间 ts[x] = t。
// 第二次用显式栈模拟 Alice 从 0 出发的前序遍历，按 t 与 ts[i] 的大小关系累加得分，遇到叶子节点（仅与父节点相连）时更新答案。
// 【图示推演】
// 阶段一: 显式栈从 0 出发构建 parent 数组
// 阶段二: 从 bob 沿 parent 链回溯至 0，写入 ts[x] = 0, 1, 2, ...
// 阶段三: 显式栈 walk 存放状态 (节点 i, 父节点 fa, 时刻 t, 得分 v)
//   弹出 (i, fa, t, v) -> 比较 t 与 ts[i] 更新 v
//   若 i 为叶子 -> ans = max(ans, v); 否则将子节点入栈
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为节点数，每个节点与每条边均只处理常数次。
// 空间复杂度：O(n)，邻接表、父节点数组、时间数组及显式栈空间均为 O(n)。
// ============================================================================

func mostProfitablePath(edges [][]int, bob int, amount []int) int {
	n := len(edges) + 1
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	parent := make([]int, n)
	for i := range parent {
		parent[i] = -1
	}
	seen := make([]bool, n)
	seen[0] = true
	stk := []int{0}
	for len(stk) > 0 {
		i := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		for _, j := range g[i] {
			if !seen[j] {
				// 迭代遍历整棵树，记录父节点关系
				seen[j] = true
				parent[j] = i
				stk = append(stk, j)
			}
		}
	}
	ts := make([]int, n)
	for i := range ts {
		ts[i] = n
	}
	// 沿 parent 链从 bob 回溯至 0，记录 Bob 到达时刻
	for x, t := bob, 0; x != -1; x, t = parent[x], t+1 {
		ts[x] = t
	}
	ans := -0x3f3f3f3f
	type frame struct{ i, fa, t, v int }
	walk := []frame{{0, -1, 0, 0}}
	for len(walk) > 0 {
		f := walk[len(walk)-1]
		walk = walk[:len(walk)-1]
		// 按到达先后顺序累加当前节点得分
		v := f.v
		if f.t == ts[f.i] {
			v += amount[f.i] >> 1
		} else if f.t < ts[f.i] {
			v += amount[f.i]
		}
		// 当前节点为叶子时更新最大得分
		if len(g[f.i]) == 1 && g[f.i][0] == f.fa {
			ans = max(ans, v)
			continue
		}
		for _, j := range g[f.i] {
			if j != f.fa {
				walk = append(walk, frame{j, f.i, f.t + 1, v})
			}
		}
	}
	return ans
}
