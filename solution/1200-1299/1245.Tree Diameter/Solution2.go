// ============================================================================
// 1245. 树的直径 - 方法二：两次显式栈
//
// 【算法思路】
// 与方法一采用相同的「两次遍历求树的直径」定理，但使用显式栈替代系统递归，避免树退化为长链时触发栈溢出。
// 每次搜索将三元组 (当前节点 i, 父节点 fa, 当前距离 t) 压入栈中；弹出节点时若 t > ans 则更新最远距离与最远节点，再将所有非父邻接点以距离 t + 1 入栈。
// 第一次从节点 0 找到直径一端 node，第二次从 node 出发得到的最大距离即为树的直径。
//
// 【图示推演】
// edges = [[0,1],[1,2],[2,3],[1,4],[4,5]]
// farthest(0): 显式栈遍历得最远点 node = 3 (dist = 3)
// farthest(3): 显式栈从 3 出发得最远点 5 (dist = 4) -> 返回直径 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为节点数，两次显式栈 DFS 各遍历每个节点一次。
// 空间复杂度：O(n)，用于存储邻接表与显式栈。
// ============================================================================

func treeDiameter(edges [][]int) int {
	n := len(edges) + 1
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	farthest := func(start int) (int, int) {
		ans, node := 0, start
		// 使用显式栈维护 (当前节点, 父节点, 距离) 三元组
		stk := [][3]int{{start, -1, 0}}
		for len(stk) > 0 {
			cur := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			i, fa, t := cur[0], cur[1], cur[2]
			// 更新本次搜索的最远距离 ans 与端点 node
			if ans < t {
				ans, node = t, i
			}
			for _, j := range g[i] {
				if j != fa {
					stk = append(stk, [3]int{j, i, t + 1})
				}
			}
		}
		return node, ans
	}
	// 第一次找到直径一端，第二次从该端求得直径
	node, _ := farthest(0)
	_, ans := farthest(node)
	return ans
}
