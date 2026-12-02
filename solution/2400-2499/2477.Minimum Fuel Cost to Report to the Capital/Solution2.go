// ============================================================================
// 2477. 到达首都的最少油耗 - 方法二：贪心 + 显式栈后序遍历
// 【算法思路】
// 与方法一贪心思想相同：子树 b 的 t 名代表沿边 (b, a) 向上汇合所需最少油耗为 ceil(t / seats)。
// 为防止链状树导致 O(n) 递归深度栈溢出，使用显式栈模拟后序遍历：状态 0 表示首次进入节点，先压入状态 1 的离开标记再压入所有子节点；状态 1 表示子节点已全部处理完毕，此时汇总各子节点人数 t 并累加边油耗。
// 【图示推演】
// 显式栈状态转移 (节点 a, 父节点 fa, 状态 state):
//   state=0 (进入): 压入 (a, fa, 1)，再将所有子节点 b 压入 (b, a, 0)
//   state=1 (离开): 子节点 sz[b] 均已计算完毕
//                   ans += ceil(sz[b] / seats), sz[a] += sz[b]
// 遍历结束后 ans 即为到达首都 0 的最少总油耗。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为城市数，每个节点恰好入栈、出栈两次。
// 空间复杂度：O(n)，邻接表、子树人数数组与显式栈共占用 O(n) 空间。
// ============================================================================

func minimumFuelCost(roads [][]int, seats int) (ans int64) {
	n := len(roads) + 1
	g := make([][]int, n)
	for _, e := range roads {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	sz := make([]int, n)
	for i := range sz {
		sz[i] = 1
	}
	stk := [][3]int{{0, -1, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		a, fa, state := cur[0], cur[1], cur[2]
		// 进入阶段：先压入后序处理标记，再压入所有子节点
		if state == 0 {
			stk = append(stk, [3]int{a, fa, 1})
			for _, b := range g[a] {
				if b != fa {
					stk = append(stk, [3]int{b, a, 0})
				}
			}
		} else {
			for _, b := range g[a] {
				if b != fa {
					t := sz[b]
					// 离开阶段：按 ceil(t/seats) 累加边 (b, a) 油耗
					ans += int64((t + seats - 1) / seats)
					// 将子树人数累加到父节点
					sz[a] += t
				}
			}
		}
	}
	return
}
