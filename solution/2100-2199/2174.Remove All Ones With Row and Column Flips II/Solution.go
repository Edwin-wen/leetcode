// ============================================================================
// 2174. 通过翻转行或列来去除所有的 1 II - 方法一：状态压缩 + BFS
//
// 【算法思路】
// 矩阵总格子数 m * n <= 15，可将整个 0/1 矩阵压缩为一个 m*n 位的二进制整数 state，第 i*n + j 位表示 grid[i][j] 的当前状态，目标是到达全 0 状态（state == 0）。
// 以初始 state 为起点进行 BFS 按层搜索：每步枚举一个位置 (i, j)（原矩阵中为 1），将 state 中第 i 行和第 j 列对应的所有二进制位清零得到新状态 nxt，若未访问过则入队；首次出队 state == 0 时的层数即为最少操作次数。
//
// 【图示推演】
// 以 grid = [[0,1,0],[1,0,1],[0,1,0]] (3x3) 为例：
//   初始 state: 4 个 1 位于 (0,1),(1,0),(1,2),(2,1)
//   第1层 BFS：选 (1,0) 清零第1行与第0列 -> 仅剩 (0,1),(2,1)
//   第2层 BFS：选 (2,1) 清零第2行与第1列 -> state == 0
//   首次到达 0 的层数为 2，返回 2
//
// 【复杂度分析】
// - 时间复杂度：O(2^(mn) * mn * (m + n))，最多访问 2^(mn) 个状态，每个状态最多枚举 mn 个格子并清除行列。
// - 空间复杂度：O(2^(mn))，用于 BFS 队列与去重哈希集合 vis。
// ============================================================================

func removeOnes(grid [][]int) int {
	m, n := len(grid), len(grid[0])
	state := 0
	for i, row := range grid {
		for j, v := range row {
			if v == 1 {
				// 将矩阵中每个为 1 的格子压入初始位掩码 state
				state |= 1 << (i*n + j)
			}
		}
	}
	q := []int{state}
	vis := map[int]bool{state: true}
	ans := 0
	for len(q) > 0 {
		for k := len(q); k > 0; k-- {
			state = q[0]
			// 到达全 0 状态时直接返回当前 BFS 层数
			if state == 0 {
				return ans
			}
			q = q[1:]
			for i, row := range grid {
				for j, v := range row {
					if v == 0 {
						continue
					}
					nxt := state
					for r := 0; r < m; r++ {
						// 将第 j 列与第 i 行的所有位清零生成新状态 nxt
						nxt &= ^(1 << (r*n + j))
					}
					for c := 0; c < n; c++ {
						nxt &= ^(1 << (i*n + c))
					}
					if !vis[nxt] {
						vis[nxt] = true
						q = append(q, nxt)
					}
				}
			}
		}
		ans++
	}
	return -1
}