// ============================================================================
// 1376. 通知所有员工所需的时间 - 方法二：显式栈
// 【算法思路】
// 为避免 n <= 10^5 的链状树导致递归栈溢出，使用显式栈模拟后序遍历。
// 栈中存 (i, state)：state=0 表示首次访问，先压入 (i, 1) 再压入所有下属 (j, 0)；state=1 表示下属已算完，汇总 time[i] = max(time[j] + informTime[i])。
// 【图示推演】
// 栈初态: [(headID, 0)]
// 展开 (i,0) -> 压入 (i,1) 与所有子员工 (j,0)
// 弹出 (i,1) 时所有子员工 time[j] 已就绪，计算 time[i]，最终返回 time[headID]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为员工总数。
// ============================================================================

func numOfMinutes(n int, headID int, manager []int, informTime []int) int {
	g := make([][]int, n)
	for i, x := range manager {
		if x != -1 {
			// 构建邻接表
			g[x] = append(g[x], i)
		}
	}
	time := make([]int, n)
	stk := [][2]int{{headID, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		i, state := cur[0], cur[1]
		// 状态 0：压入回溯标记并压入所有下属
		if state == 0 {
			stk = append(stk, [2]int{i, 1})
			for _, j := range g[i] {
				stk = append(stk, [2]int{j, 0})
			}
		} else {
			ans := 0
			for _, j := range g[i] {
				// 状态 1：汇总所有下属子树的最大通知耗时
				ans = max(ans, time[j]+informTime[i])
			}
			time[i] = ans
		}
	}
	return time[headID]
}
