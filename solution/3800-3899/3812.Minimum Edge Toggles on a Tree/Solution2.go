// ============================================================================
// 3812. 翻转树上最少边 - 方法二：显式栈
// 【算法思路】
// 当树退化为长度为 10^5 的长链时，递归 DFS 可能触发栈溢出，因此使用显式栈模拟后序遍历。
// 栈中存放三元组 (a, fa, state)：state=0 表示首次进入节点，先压回 (a, fa, 1) 作为离开标记，再将所有子节点以 state=0 压栈。
// state=1 表示子树已全部处理完毕，此时汇总各子节点的 need[b]：若为真则记录边下标并将当前需求 rev 取反，最终写入 need[a]。
// 【图示推演】
// 示例：0 -(e0)- 1 -(e1)- 2, start = 「010」, target = 「100」
//   入栈顺序：(0,-1,0) -> 展开为 (0,-1,1), (1,0,0) -> 展开为 (0,-1,1), (1,0,1), (2,1,0)
//   弹出 (2,1,0)->(2,1,1): need[2] = ('0'!='0') = false
//   弹出 (1,0,1): 子节点 2 无需翻转，need[1] = ('1'!='0') = true
//   弹出 (0,-1,1): need[1]=true -> 选边 e0，rev 由 true 取反为 false -> need[0]=false
// 根节点 need[0] 为假，排序后返回 [0]
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为树中节点数。
// ============================================================================

func minimumFlips(n int, edges [][]int, start string, target string) []int {
	g := make([][]struct{ to, idx int }, n)
	for i := 0; i < n-1; i++ {
		a, b := edges[i][0], edges[i][1]
		g[a] = append(g[a], struct{ to, idx int }{b, i})
		g[b] = append(g[b], struct{ to, idx int }{a, i})
	}
	ans := []int{}
	need := make([]bool, n)
	stk := [][3]int{{0, -1, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		a, fa, state := cur[0], cur[1], cur[2]
		if state == 0 {
			// 压入离开标记 state=1，随后压入子节点以实现后序遍历
			stk = append(stk, [3]int{a, fa, 1})
			for _, p := range g[a] {
				if p.to != fa {
					stk = append(stk, [3]int{p.to, a, 0})
				}
			}
		} else {
			rev := start[a] != target[a]
			for _, p := range g[a] {
				b, i := p.to, p.idx
				// 子节点 need[b] 为真时选中对应边并取反当前节点的翻转状态
				if b != fa && need[b] {
					ans = append(ans, i)
					rev = !rev
				}
			}
			need[a] = rev
		}
	}
	// 根节点需求未消化则返回 [-1]
	if need[0] {
		return []int{-1}
	}
	sort.Ints(ans)
	return ans
}
