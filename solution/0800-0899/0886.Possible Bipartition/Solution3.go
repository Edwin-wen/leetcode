// ============================================================================
// 886. 可能的二分法 - 方法三：显式栈迭代染色
//
// 【算法思路】
// 核心二分图染色逻辑与方法一完全一致，但使用显式栈（迭代 DFS）替代递归调用，避免当嫌恶关系形成长链时触发递归深度上限（如 Python 默认递归栈限制）。
// 遍历所有节点，遇到未染色节点 start 则染为 1 并入栈；每次弹出节点 i，检查其所有邻居 j：若与 i 同色则返回 false，若未染色则染为 3 - color[i] 并压栈。
//
// 【图示推演】
// 示例：n = 4, dislikes = [[1, 2], [1, 3], [2, 4]]（转为 0-based）
// start=0: color[0]=1, stk=[0]
// 弹 0: 邻居 1, 2 染 2, stk=[1, 2]
// 弹 2: 邻居 0(色1!=2), stk=[1]
// 弹 1: 邻居 0(色1!=2), 邻居 3 染 1, stk=[3]
// 弹 3: 邻居 1(色2!=1), 栈空 -> 无冲突返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，每个节点与每条边均访问常数次。
// - 空间复杂度：O(n + m)，邻接表、颜色数组与显式栈空间。
// ============================================================================

func possibleBipartition(n int, dislikes [][]int) bool {
	g := make([][]int, n)
	for _, e := range dislikes {
		a, b := e[0]-1, e[1]-1
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	color := make([]int, n)
	for start := 0; start < n; start++ {
		if color[start] != 0 {
			continue
		}
		color[start] = 1
		stk := []int{start}
		// 用切片模拟显式栈进行迭代染色
		for len(stk) > 0 {
			i := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			for _, j := range g[i] {
				// 检测到同色邻居，返回 false
				if color[j] == color[i] {
					return false
				}
				if color[j] == 0 {
					// 给未染色邻居染相反颜色并压入栈
					color[j] = 3 - color[i]
					stk = append(stk, j)
				}
			}
		}
	}
	return true
}
