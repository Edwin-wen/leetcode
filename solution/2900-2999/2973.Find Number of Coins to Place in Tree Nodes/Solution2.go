// ============================================================================
// 2973. 树中每个节点放置的金币数目 - 方法二：显式栈 + 排序
//
// 【算法思路】
// 核心思想与方法一相同：每个子树只需向上传递最小的 2 个和最大的 3 个开销（最多 5 个），即可算出最大三数乘积。
// 为避免树退化为长链时递归深度达到 2*10^4 导致栈溢出，改用显式栈模拟后序遍历，栈帧记录 (节点 a, 父节点 fa, 状态 state)。
// state == 0 时先压入退出标记 (a, fa, 1) 再压入各子节点 (b, a, 0)；state == 1 时子节点结果 sub[b] 均已就绪，合并排序、更新 ans[a] 并截断为最多 5 个元素存入 sub[a]。
//
// 【图示推演】
// 以链 0-1-2 为例，栈操作流程：
//   弹出 (0,-1,0) -> 压入 (0,-1,1), (1,0,0)
//   弹出 (1,0,0)  -> 压入 (1,0,1),  (2,1,0)
//   弹出 (2,1,0)  -> 压入 (2,1,1) -> 弹出 (2,1,1) 计算 sub[2]
//   依次弹出 (1,0,1) 合并 sub[2] -> 弹出 (0,-1,1) 合并 sub[1] 并计算 ans[0]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个节点入栈出栈常数次，合并截断总开销 O(n log n)。
// 空间复杂度：O(n)，存储邻接表、显式栈与各节点截断后的开销列表 sub。
// ============================================================================

func placedCoins(edges [][]int, cost []int) []int64 {
	n := len(cost)
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	ans := make([]int64, n)
	for i := range ans {
		ans[i] = 1
	}
	sub := make([][]int, n)
	type frame struct{ a, fa, state int }
	stk := []frame{{0, -1, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		a, fa, state := cur.a, cur.fa, cur.state
		// 首次访问先压入后序回调帧 state=1，再将子节点入栈
		if state == 0 {
			stk = append(stk, frame{a, fa, 1})
			for _, b := range g[a] {
				if b != fa {
					stk = append(stk, frame{b, a, 0})
				}
			}
		} else {
			res := []int{cost[a]}
			for _, b := range g[a] {
				if b != fa {
					res = append(res, sub[b]...)
				}
			}
			sort.Ints(res)
			m := len(res)
			if m >= 3 {
				// 合并子节点结果并排序，取最大三数积、两小一大积与 0 的最大值
				x := int64(res[m-1]) * int64(res[m-2]) * int64(res[m-3])
				y := int64(res[0]) * int64(res[1]) * int64(res[m-1])
				ans[a] = max(x, y, int64(0))
			}
			if m > 5 {
				// 截断保留最小 2 个与最大 3 个开销存入 sub[a]
				res = []int{res[0], res[1], res[m-3], res[m-2], res[m-1]}
			}
			sub[a] = res
		}
	}
	return ans
}
