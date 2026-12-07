// ============================================================================
// 3367. 移除边之后的权重最大和 - 方法二：树形 DP + 显式栈
// 【算法思路】
// 当树退化为长度为 n <= 10^5 的链时，递归 DFS 可能导致调用栈溢出。改用显式栈模拟后序遍历，栈帧记录 (节点 u, 父节点 fa, 状态 state)。
// state=0 表示首次进入节点，先压回 (u, fa, 1) 再压入所有子节点；state=1 表示子树已结算完毕，收集孩子边正增量 w + reserve[v] - keep[v] 并降序贪心选取前 k-1 或 k 条，更新 reserve[u] 与 keep[u]。
// 【图示推演】
// 示例: edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2
// 1. 压入 (0,-1,0) -> 弹出后压入 (0,-1,1), (1,0,0), (2,0,0)
// 2. 展开节点 2 -> 结算叶子 3, 4 后回到 (2,0,1): 增量 [12, 6] -> reserve[2]=12, keep[2]=18
// 3. 结算节点 1 -> reserve[1]=0, keep[1]=0
// 4. 回到 (0,-1,1): s=18, 增量 [4] (边(0,2)增量为 -4 忽略) -> keep[0]=22, reserve[0]=22
// 【复杂度分析】
// 时间复杂度：O(n log n)，所有节点排序增量列表的总开销为 O(n log n)。空间复杂度：O(n)。
// ============================================================================

func maximizeSumOfWeights(edges [][]int, k int) int64 {
	n := len(edges) + 1
	g := make([][][]int, n)
	for _, e := range edges {
		u, v, w := e[0], e[1], e[2]
		g[u] = append(g[u], []int{v, w})
		g[v] = append(g[v], []int{u, w})
	}
	// keep/reserve 分别记录不连父边与连父边时的子树最大权和
	keep := make([]int64, n)
	reserve := make([]int64, n)
	stk := [][3]int{{0, -1, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		u, fa, state := cur[0], cur[1], cur[2]
		// state==0 时先压回结算状态 1，再压入全部子节点
		if state == 0 {
			stk = append(stk, [3]int{u, fa, 1})
			for _, e := range g[u] {
				if e[0] != fa {
					stk = append(stk, [3]int{e[0], u, 0})
				}
			}
		} else {
			var s int64
			var t []int64
			for _, e := range g[u] {
				v, w := e[0], e[1]
				if v == fa {
					continue
				}
				a, b := keep[v], reserve[v]
				s += a
				// 计算连接子节点 v 的净增量，仅收集大于 0 的增量
				d := int64(w) + b - a
				if d > 0 {
					t = append(t, d)
				}
			}
			sort.Slice(t, func(i, j int) bool {
				return t[i] > t[j]
			})
			for i := 0; i < min(len(t), k-1); i++ {
				s += t[i]
			}
			// 前 k-1 条最大增量计入 reserve[u]，第 k 条计入 keep[u]
			reserve[u] = s
			if len(t) >= k {
				s += t[k-1]
			}
			keep[u] = s
		}
	}
	return max(keep[0], reserve[0])
}
