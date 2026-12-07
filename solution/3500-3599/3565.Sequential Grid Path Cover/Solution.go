// ============================================================================
// 3565. 顺序网格路径覆盖 - 方法一：状态压缩 + DFS
// 【算法思路】
// 网格规模至多 5 x 5 = 25 格，可用 64 位整数位掩码 st 压缩记录每个格子的访问状态（第 i*n + j 位为 1 表示已访问）。
// 路径必须覆盖全部 m * n 个格子且按 1 -> 2 -> ... -> k 顺序访问非零格子，因此合法起点只能是值为 0 或 1 的格子。
// 定义 dfs(i, j, v) 表示当前走到 (i, j)、下一个期望遇到的非零数字为 v：先加入路径并置位 st，若 grid[i][j] == v 则令 v 加 1；向四邻域扩展未访问且值为 0 或 v 的格子；若路径长度达到 m * n 返回 true，否则回溯弹出路径并清除访问位。
// 【图示推演】
// 以 grid = [[0, 0, 0], [0, 1, 2]], k = 2 为例：
// 1. 起点 (0, 0) (值 0, v=1) -> (1, 0) (值 0, v=1) -> (1, 1) (值 1 == v -> v=2)
// 2. 继续扩展 (1, 2) (值 2 == v -> v=3) -> (0, 2) (值 0) -> (0, 1) (值 0)
// 3. 路径长度达到 2 * 3 = 6，直接返回完整路径
// 【复杂度分析】
// 时间复杂度：最坏情况指数级，剪枝后在 m, n <= 5 规模下极快收敛。
// 空间复杂度：O(m * n)，用于存储当前路径与递归调用栈。
// ============================================================================

func findPath(grid [][]int, k int) [][]int {
	_ = k
	m := len(grid)
	n := len(grid[0])
	var st uint64
	path := [][]int{}
	dirs := []int{-1, 0, 1, 0, -1}

	f := func(i, j int) int { return i*n + j }

	var dfs func(int, int, int) bool
	dfs = func(i, j, v int) bool {
		path = append(path, []int{i, j})
		if len(path) == m*n {
			return true
		}
		idx := f(i, j)
		st |= 1 << idx
		// 置位标记已访问，若当前格为期望值 v 则递增 v
		if grid[i][j] == v {
			v++
		}
		for t := 0; t < 4; t++ {
			a, b := dirs[t], dirs[t+1]
			x, y := i+a, j+b
			if 0 <= x && x < m && 0 <= y && y < n {
				idx2 := f(x, y)
				if (st>>idx2)&1 == 0 && (grid[x][y] == 0 || grid[x][y] == v) {
					// 向四邻域扩展未访问且值为 0 或 v 的格子
					if dfs(x, y, v) {
						return true
					}
				}
			}
		}
		path = path[:len(path)-1]
		// 回溯撤销路径节点与位掩码标记
		st ^= 1 << idx
		return false
	}

	for i := 0; i < m; i++ {
		for j := 0; j < n; j++ {
			if grid[i][j] == 0 || grid[i][j] == 1 {
				// 尝试从每个值为 0 或 1 的格子出发搜索
				if dfs(i, j, 1) {
					return path
				}
				path = path[:0]
				st = 0
			}
		}
	}
	return [][]int{}
}
