// ============================================================================
// 3991. 使用前缀反转对数组进行排序 - 方法一：BFS
// 【算法思路】
// 由于数组长度 n <= 8，排列的状态总数至多为 8! = 40320，且每次操作代价均为 1，可将每个排列视为图中的一个节点，通过广度优先搜索（BFS）求从初始排列到升序目标排列 [0, 1, ..., n-1] 的最短步数。
// 每次从队列取出当前排列，枚举 pre 中的每个合法前缀长度 x 并翻转前 x 个元素得到新状态；为高效判重，将排列编码为 8 进制整数（或 Python 元组）存入访问集合 vis，首次到达目标状态即返回当前步数，队列为空则返回 -1。
// 【图示推演】
// 示例：nums = [2, 0, 1], pre = [2, 3], target = [0, 1, 2]
// 第 0 层：[2, 0, 1]
// 第 1 层（由 [2, 0, 1] 扩展）：
//   翻转前 2 个 -> [0, 2, 1]（入队）
//   翻转前 3 个 -> [1, 0, 2]（入队）
// 第 2 层（由 [1, 0, 2] 扩展）：
//   翻转前 2 个 -> [0, 1, 2] == target，返回最少操作次数 2。
// 【复杂度分析】
// 时间复杂度 O(n! * m * n)，空间复杂度 O(n! * n)，其中 n 为数组长度，m 为 pre 的长度。
// ============================================================================

func sortArray(nums []int, pre []int) int {
	n := len(nums)

	target := 0
	for i := 0; i < n; i++ {
		// 将目标排列 [0..n-1] 编码为 8 进制整数
		target = target*8 + i
	}

	start := 0
	for _, x := range nums {
		start = start*8 + x
	}

	if start == target {
		return 0
	}

	vis := map[int]bool{start: true}

	type pair struct {
		state []int
		dist  int
	}
	q := []pair{{append([]int(nil), nums...), 0}}

	for len(q) > 0 {
		p := q[0]
		q = q[1:]

		state := p.state
		dist := p.dist
		nd := dist + 1

		for _, x := range pre {
			nxt := append([]int(nil), state...)

			// 双指针翻转新状态的前 x 个元素
			for l, r := 0, x-1; l < r; l, r = l+1, r-1 {
				nxt[l], nxt[r] = nxt[r], nxt[l]
			}

			key := 0
			for _, v := range nxt {
				key = key*8 + v
			}

			// 首次生成目标排列即返回最少步数 nd
			if key == target {
				return nd
			}

			// 新状态未访问过则标记并加入 BFS 队列
			if !vis[key] {
				vis[key] = true
				q = append(q, pair{nxt, nd})
			}
		}
	}

	return -1
}
