// ============================================================================
// 2850. 将石头分散到网格图的最少移动次数 - 方法一：朴素 BFS
//
// 【算法思路】
// 将 3 × 3 网格序列化为长度为 9 的字符串（或元组）作为状态节点，目标状态为 「111111111」。
// 从初始状态出发进行广度优先搜索（BFS）：每次将任意石头数 > 1 的格子移动 1 颗石头到相邻石头数 < 2 的格子，
// 用哈希集合 vis 去重。首次到达目标状态时的搜索层数即为最少移动次数。
//
// 【图示推演】
// 以 grid = [[1,1,0],[1,1,1],[1,2,1]] 为例：
//   第 0 层： 「110111121」
//   第 1 层： (2,1)->(2,2) 得 「110111112」
//   第 2 层： (2,2)->(1,2) 得 「110112111」
//   第 3 层： (1,2)->(0,2) 得 「111111111」 => 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(S)，其中 S 为可达网格状态数（3×3 和为 9 的状态总数不超过 C(17, 8) = 24310）。
// 空间复杂度：O(S)，用于存储 BFS 队列与已访问状态集合。
// ============================================================================

type Queue []string

func (q *Queue) Push(s string) {
	*q = append(*q, s)
}

func (q *Queue) Pop() string {
	s := (*q)[0]
	*q = (*q)[1:]
	return s
}

func (q *Queue) Empty() bool {
	return len(*q) == 0
}

func minimumMoves(grid [][]int) int {
	q := Queue{f(grid)}
	vis := map[string]bool{f(grid): true}
	dirs := []int{-1, 0, 1, 0, -1}

	for ans := 0; ; ans++ {
		sz := len(q)
		for ; sz > 0; sz-- {
			p := q.Pop()
			// 首次到达全 1 状态，返回当前层数
			if p == "111111111" {
				return ans
			}
			cur := g(p)

			for i := 0; i < 3; i++ {
				for j := 0; j < 3; j++ {
					// 从石头数大于 1 的格子向相邻格子移动一颗石头
					if cur[i][j] > 1 {
						for d := 0; d < 4; d++ {
							x, y := i+dirs[d], j+dirs[d+1]
							if x >= 0 && x < 3 && y >= 0 && y < 3 && cur[x][y] < 2 {
								nxt := make([][]int, 3)
								for r := range nxt {
									nxt[r] = append([]int(nil), cur[r]...)
								}
								nxt[i][j]--
								nxt[x][y]++
								s := f(nxt)
								// 状态去重并入队
								if !vis[s] {
									vis[s] = true
									q.Push(s)
								}
							}
						}
					}
				}
			}
		}
	}
}

func f(grid [][]int) string {
	var sb strings.Builder
	for _, row := range grid {
		for _, x := range row {
			sb.WriteByte(byte(x) + '0')
		}
	}
	return sb.String()
}

func g(s string) [][]int {
	grid := make([][]int, 3)
	for i := range grid {
		grid[i] = make([]int, 3)
		for j := 0; j < 3; j++ {
			grid[i][j] = int(s[i*3+j] - '0')
		}
	}
	return grid
}