// ============================================================================
// 834. 树中距离之和 - 方法二：换根 DP（显式栈迭代）
// 【算法思路】
// 当树退化为长度为 3*10^4 的链时，递归 DFS 可能触发栈溢出；改用显式栈模拟两遍遍历，彻底避免递归深度限制。
// 第一遍用带状态标记 state 的栈模拟后序遍历：state=0 时累加深度到 ans[0]，将自身以 state=1 重新入栈再压入子节点；state=1 时所有子节点 size 已算完，汇总 size[i] = 1 + sum(size[j])。
// 第二遍用显式栈 walk 模拟前序换根，按转移公式 t - size[j] + n - size[j] 将父节点答案推向子节点。
// 【图示推演】
// 以链 0 - 1 - 2 (n = 3) 为例：
//   第一遍后序栈: (0,0)->(0,1),(1,0)->(1,1),(2,0)->(2,1) => ans[0]=3, size=[3,2,1]
//   第二遍换根栈: (0,3) -> 压入 (1, 3-2+1=2) -> 压入 (2, 2-1+2=3)
//   最终 ans = [3, 2, 3]。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点在两个显式栈中各进出常数次。
// 空间复杂度：O(n)，用于邻接表、size 数组与显式栈。
// ============================================================================

func sumOfDistancesInTree(n int, edges [][]int) []int {
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	ans := make([]int, n)
	size := make([]int, n)
	type frame struct{ i, fa, d, state int }
	stk := []frame{{0, -1, 0, 0}}
	for len(stk) > 0 {
		f := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		// state=0 首次访问：累计深度并压入 state=1 帧以实现后序汇总
		if f.state == 0 {
			ans[0] += f.d
			stk = append(stk, frame{f.i, f.fa, f.d, 1})
			for _, j := range g[f.i] {
				if j != f.fa {
					stk = append(stk, frame{j, f.i, f.d + 1, 0})
				}
			}
		} else {
			// state=1 后序阶段：所有子树 size 已就绪，累加得到 size[f.i]
			size[f.i] = 1
			for _, j := range g[f.i] {
				if j != f.fa {
					size[f.i] += size[j]
				}
			}
		}
	}
	type step struct{ i, fa, t int }
	walk := []step{{0, -1, ans[0]}}
	for len(walk) > 0 {
		f := walk[len(walk)-1]
		walk = walk[:len(walk)-1]
		ans[f.i] = f.t
		for _, j := range g[f.i] {
			if j != f.fa {
				// 前序换根栈：将父节点距离和转移给子节点 j
				walk = append(walk, step{j, f.i, f.t - size[j] + n - size[j]})
			}
		}
	}
	return ans
}
