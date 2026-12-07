// ============================================================================
// 3965. 任务完成时间 I - 方法二：显式栈
//
// 【算法思路】
// 当树退化为长链时递归深度可达 10^5，使用显式栈模拟后序遍历可避免栈溢出。
// 栈中保存 (节点, 状态)：状态 0 表示首次访问，若是叶子直接记录 baseTime[i]，否则压入 (i, 1) 再压入所有子节点 (j, 0)；状态 1 表示子节点已全部算完，汇总 earliest 与 latest 计算 fin[i]。
//
// 【图示推演】
// 示例：0(9) -> 1(5) -> 2(3)
// 入栈/出栈模拟后序：
//   弹出 (0,0) -> 压入 (0,1), (1,0)
//   弹出 (1,0) -> 压入 (1,1), (2,0)
//   弹出 (2,0) -> 叶子, fin[2] = 3
//   弹出 (1,1) -> fin[1] = 3 + (3-3+5) = 8
//   弹出 (0,1) -> fin[0] = 8 + (8-8+9) = 17
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点最多入栈出栈两次。
// - 空间复杂度：O(n)，邻接表、完成时间数组及显式栈共占用 O(n) 空间。
// ============================================================================

func finishTime(n int, edges [][]int, baseTime []int) int64 {
	g := make([][]int, n)
	for _, e := range edges {
		g[e[0]] = append(g[e[0]], e[1])
	}
	fin := make([]int64, n)
	// 初始化显式栈，状态 0 为首次访问，状态 1 为后序汇总
	stk := [][2]int{{0, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		i, state := cur[0], cur[1]
		if state == 0 {
			if len(g[i]) == 0 {
				fin[i] = int64(baseTime[i])
			} else {
				// 非叶节点先压入状态 1 待结算，再将子节点以状态 0 入栈
				stk = append(stk, [2]int{i, 1})
				for _, j := range g[i] {
					stk = append(stk, [2]int{j, 0})
				}
			}
		} else {
			var inf int64 = 1 << 62
			earliest, latest := inf, -inf
			for _, j := range g[i] {
				earliest = min(earliest, fin[j])
				latest = max(latest, fin[j])
			}
			// 子节点全部算完后，计算当前任务完成时间并写入 fin[i]
			ownDuration := (latest - earliest) + int64(baseTime[i])
			fin[i] = latest + ownDuration
		}
	}
	return fin[0]
}
