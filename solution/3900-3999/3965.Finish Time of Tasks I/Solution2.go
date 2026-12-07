// ============================================================================
// 3965. 任务完成时间 I - 方法二：显式栈
//
// 【题目描述】
// 给你一个整数 n，表示项目中的任务数量，编号从 0 到 n - 1。这些任务以任务 0 为根的 树 的形式连接。这由一个长度为 n - 1 的二维整数数组 edges 表示，其中 edges[i] = [u_i, v_i] 表示任务 u_i 是任务 v_i 的父节点。
//
// 同时给你一个长度为 n 的数组 baseTime，其中 baseTime[i] 表示完成任务 i 所需的时间。
//
// 每个任务的 完成时间 计算如下：
//
// - 叶子任务：完成时间为 baseTime[i]。
//
// - 非叶子任务：
//
// - 令 earliest 为其子节点中的 最小 完成时间，latest 为其子节点中的 最大 完成时间。
//
// - 令 ownDuration 为 (latest - earliest) + baseTime[i]。
//
// - 任务 i 的完成时间为 latest + ownDuration。
//
// 返回根任务 0 的完成时间。
//
// 示例 1：
//
// 输入： n = 3, edges = [[0,1],[1,2]], baseTime = [9,5,3]
//
// 输出： 17
//
// 解释：
//
// -
// - 0 9 1 5 2 3
//
// - 任务 2 是叶子节点，因此其完成时间为 baseTime[2] = 3。
//
// - 任务 1 有一个子任务 2：
//
// - earliest = latest = 3
//
// - ownDuration = (latest - earliest) + baseTime[1] = 5
//
// - 任务 1 的完成时间为 3 + 5 = 8
//
// - 任务 0 有一个完成时间为 8 的子任务：
//
// - earliest = latest = 8
//
// - ownDuration = (latest - earliest) + baseTime[0] = 9
//
// - 任务 0 的完成时间为 8 + 9 = 17
//
// 示例 2：
//
// 输入： n = 3, edges = [[0,1],[0,2]], baseTime = [4,7,6]
//
// 输出： 12
//
// 解释：
//
// -
// - 0 4 1 7 2 6
//
// - 任务 1 是叶子节点，因此其完成时间为 baseTime[1] = 7。
//
// - 任务 2 是叶子节点，因此其完成时间为 baseTime[2] = 6。
//
// - 任务 0 有两个子任务，完成时间分别为 7 和 6：
//
// - earliest = 6, latest = 7
//
// - ownDuration = (latest - earliest) + baseTime[0] = (7 - 6) + 4 = 5
//
// - 任务 0 的完成时间为 latest + ownDuration = 7 + 5 = 12
//
// 示例 3：
//
// 输入： n = 4, edges = [[0,1],[0,2],[2,3]], baseTime = [5,8,2,1]
//
// 输出： 18
//
// 解释：
//
// - 任务 1 是叶子节点，因此其完成时间为 baseTime[1] = 8。
//
// - 任务 3 是叶子节点，因此其完成时间为 baseTime[3] = 1。
//
// - 任务 2 有一个子任务 3：
//
// - earliest = latest = 1
//
// - ownDuration = (latest - earliest) + baseTime[2] = 0 + 2 = 2
//
// - 任务 2 的完成时间为 latest + ownDuration = 1 + 2 = 3
//
// - 任务 0 有两个子任务，完成时间分别为 8 和 3：
//
// - earliest = 3, latest = 8
//
// - ownDuration = (latest - earliest) + baseTime[0] = (8 - 3) + 5 = 10
//
// - 任务 0 的完成时间为 latest + ownDuration = 8 + 10 = 18
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - edges.length = n - 1
//
// - edges[i] == [u_i, v_i]
//
// - 0 <= u_i, v_i <= n - 1
//
// - u_i != v_i
//
// - 输入保证 edges 表示一棵有效的树。
//
// - baseTime.length == n
//
// - 1 <= baseTime[i] <= 10^5
//
// - 每个任务的完成时间保证小于 2^53。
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
