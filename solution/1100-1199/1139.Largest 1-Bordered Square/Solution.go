// ============================================================================
// 1139. 最大的以 1 为边界的正方形 - 方法一：前缀和 + 枚举
// 【算法思路】
// 逆序遍历网格，预处理两个辅助数组：down[i][j] 表示从 (i, j) 向下连续 1 的个数，right[i][j] 表示从 (i, j) 向右连续 1 的个数。
// 从大到小枚举正方形边长 k（min(m, n) 到 1），再枚举左上角 (i, j)：若左、上、下、右四条边对应的连续 1 长度（down[i][j]、right[i][j]、right[i+k-1][j]、down[i][j+k-1]）均 >= k，则首次满足即返回最大面积 k * k。
// 【图示推演】
// 示例：grid = [[1,1,1],[1,0,1],[1,1,1]]
// down:  [[3,1,3], [2,0,2], [1,1,1]]
// right: [[3,2,1], [1,0,1], [3,2,1]]
// 枚举 k=3, (i,j)=(0,0): down[0][0]=3, right[0][0]=3, right[2][0]=3, down[0][2]=3 均>=3 -> 返回 9
// 【复杂度分析】
// 时间复杂度：O(m * n * min(m, n))，其中 m、n 为网格行数和列数。
// 空间复杂度：O(m * n)，用于存储 down 和 right 预处理数组。
// ============================================================================

func largest1BorderedSquare(grid [][]int) int {
	m, n := len(grid), len(grid[0])
	down := make([][]int, m)
	right := make([][]int, m)
	for i := range down {
		down[i] = make([]int, n)
		right[i] = make([]int, n)
	}
	for i := m - 1; i >= 0; i-- {
		for j := n - 1; j >= 0; j-- {
			if grid[i][j] == 1 {
				// 逆序递推每个位置向下、向右连续 1 的个数
				down[i][j], right[i][j] = 1, 1
				if i+1 < m {
					down[i][j] += down[i+1][j]
				}
				if j+1 < n {
					right[i][j] += right[i][j+1]
				}
			}
		}
	}
	// 从最大可能边长 k 向下枚举
	for k := min(m, n); k > 0; k-- {
		for i := 0; i <= m-k; i++ {
			for j := 0; j <= n-k; j++ {
				// 检查左、上、下、右四条边连续 1 长度是否均 >= k
				if down[i][j] >= k && right[i][j] >= k && right[i+k-1][j] >= k && down[i][j+k-1] >= k {
					return k * k
				}
			}
		}
	}
	return 0
}