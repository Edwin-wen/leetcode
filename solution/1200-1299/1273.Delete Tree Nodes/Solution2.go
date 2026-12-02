// ============================================================================
// 1273. 删除树节点 - 方法二：显式栈模拟后序遍历
// 【算法思路】
// 当树退化为长度为 n（最大 10^4）的链时，递归 DFS 可能导致调用栈过深，因此改用显式栈模拟后序遍历。
// 栈中元素为 (节点 i, 状态 state)：state = 0 表示首次进入节点，先重新压入 (i, 1) 再压入所有子节点 (j, 0)。
// 当弹出 state = 1 时，所有子节点已计算完毕，直接汇总 sum[j] 与 cnt[j]；若总权和 s == 0 则将 cnt[i] 置为 0。
// 【图示推演】
// 以 0 -> [1, 2] 为例，栈变化过程（栈顶在右）：
//   初始：[(0,0)]
//   弹出 (0,0) -> 压入 (0,1), (1,0), (2,0)  栈：[(0,1), (1,0), (2,0)]
//   依次处理完子树 2 和子树 1，写入 sum[2],cnt[2] 与 sum[1],cnt[1]
//   最后弹出 (0,1) -> 汇总子节点结果，判断 sum[0] 是否为 0，得到 cnt[0]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈、出栈各两次；空间复杂度：O(n)，用于邻接表、显式栈与结果数组。
// ============================================================================

func deleteTreeNodes(nodes int, parent []int, value []int) int {
	g := make([][]int, nodes)
	for i := 1; i < nodes; i++ {
		g[parent[i]] = append(g[parent[i]], i)
	}
	sum := make([]int, nodes)
	cnt := make([]int, nodes)
	// 使用显式栈模拟后序遍历，state=0 展开、state=1 汇总
	stk := [][2]int{{0, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		i, state := cur[0], cur[1]
		// 首次弹出时重新压入回溯状态并展开子节点
		if state == 0 {
			stk = append(stk, [2]int{i, 1})
			for _, j := range g[i] {
				stk = append(stk, [2]int{j, 0})
			}
		} else {
			s, m := value[i], 1
			for _, j := range g[i] {
				s += sum[j]
				m += cnt[j]
			}
			// 汇总完所有子节点后，若权和为 0 则删除整棵子树
			if s == 0 {
				m = 0
			}
			sum[i] = s
			cnt[i] = m
		}
	}
	return cnt[0]
}
