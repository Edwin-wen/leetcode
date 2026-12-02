// ============================================================================
// 2059. 转化数字的最小运算数 - 方法一：BFS
// 【算法思路】
// 只有落在 [0, 1000] 内的数字才能继续执行运算，因此有效中间状态至多 1001 个。求从 start 到 goal 的最少操作数即无权图最短路问题，使用 BFS 求解。
// 队列存储 (当前值 x, 步数 step)，每次对 nums 中每个元素尝试加、减、异或三种运算得到 nx：若 nx == goal 立即返回 step + 1；若 nx 在 [0, 1000] 内且未访问过则标记并入队。
// 【图示推演】
// 示例：nums = [3, 5, 7], start = 0, goal = -4
//   第 0 步：队列 [(0, 0)]
//   第 1 步：0+3=3, 0+5=5, 0+7=7 等合法态入队（0-7=-7 越界且 != -4，不入队）
//   第 2 步：从 3 扩展 3-7 = -4 == goal -> 立即返回 2。
// 【复杂度分析】
// 时间复杂度：O(M * n)，其中 M = 1001 为有效状态数，n 为 nums 长度。
// 空间复杂度：O(M)，用于存储访问数组与 BFS 队列。
// ============================================================================

func minimumOperations(nums []int, start int, goal int) int {
	type pair struct {
		x    int
		step int
	}

	ops := []func(int, int) int{
		func(x, y int) int { return x + y },
		func(x, y int) int { return x - y },
		func(x, y int) int { return x ^ y },
	}
	vis := make([]bool, 1001)
	q := []pair{{start, 0}}

	for len(q) > 0 {
		x, step := q[0].x, q[0].step
		q = q[1:]
		for _, num := range nums {
			for _, op := range ops {
				// 尝试对 x 执行加、减、异或运算得到后继状态 nx
				nx := op(x, num)
				// 命中目标值 goal 时立即返回最少步数
				if nx == goal {
					return step + 1
				}
				// 仅保留 [0, 1000] 范围内的未访问中间状态继续扩展
				if nx >= 0 && nx <= 1000 && !vis[nx] {
					q = append(q, pair{nx, step + 1})
					vis[nx] = true
				}
			}
		}
	}
	return -1
}