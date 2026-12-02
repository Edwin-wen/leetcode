// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法三：显式栈 DFS
//
// 【算法思路】
// 当树退化为长度为 n = 10^5 的链时，递归 DFS 可能导致栈溢出，因此改用显式栈模拟深度优先遍历。
// 同样先将受限节点标记在 vis 中，初始将 0 压栈；循环弹栈，若未访问则标记已访问、答案加一，并将所有未访问邻居压栈。
//
// 【图示推演】
// 示例：n = 7, restricted = [4, 5]
//   初始 vis={4, 5}, stk=[0], ans=0
//   弹 0 -> 标访 ans=1, 压 1 | 弹 1 -> 标访 ans=2, 压 2, 3
//   弹 3 -> 标访 ans=3 | 弹 2 -> 标访 ans=4 -> 栈空返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点与边至多处理一次。
// 空间复杂度：O(n)，用于邻接表、访问数组和显式栈。
// ============================================================================

func reachableNodes(n int, edges [][]int, restricted []int) int {
	g := make([][]int, n)
	vis := make([]bool, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	for _, i := range restricted {
		// 预先标记受限节点为已访问
		vis[i] = true
	}
	ans := 0
	stk := []int{0}
	for len(stk) > 0 {
		i := stk[len(stk)-1]
		// 从显式栈弹出栈顶节点进行迭代 DFS
		stk = stk[:len(stk)-1]
		if vis[i] {
			continue
		}
		vis[i] = true
		ans++
		for _, j := range g[i] {
			// 未访问邻居压栈等待后续处理
			if !vis[j] {
				stk = append(stk, j)
			}
		}
	}
	return ans
}
