// ============================================================================
// 1878. 矩阵中最大的三个菱形和 - 方法一：对角线前缀和 + 枚举中心点 + 有序集合
//
// 【算法思路】
// 预处理两条对角线方向的前缀和：s1[i][j] 为左上到右下对角线前缀和，s2[i][j] 为右上到左下对角线前缀和（1-indexed）。
// 枚举每个格子 (i, j) 作为菱形中心及合法半径 k，利用 s1、s2 在 O(1) 时间内求出四条边之和并修正上下顶点的重复/遗漏计算。
// 用有序集合去重并只保留最大的 3 个菱形和，最后降序返回。
//
// 【图示推演】
// 中心 (i, j)，半径 k 的菱形四个顶点: 上(i-k,j) 下(i+k,j) 左(i,j-k) 右(i,j+k)
//       上(i-k,j)
//     c ╱       ╲ b      a = s1[i+k][j] - s1[i][j-k] (左下边)
// 左(i,j-k)   右(i,j+k)  b = s1[i][j+k] - s1[i-k][j] (右上边)
//     a ╲       ╱ d      c = s2[i][j-k] - s2[i-k][j] (左上边)
//       下(i+k,j)        d = s2[i+k][j] - s2[i][j+k] (右下边)
// 总和 = a + b + c + d - grid[下] + grid[上] (消除下顶点重复、补回上顶点)
//
// 【复杂度分析】
// 时间复杂度：O(m * n * min(m, n))，空间复杂度：O(m * n)，其中 m、n 为矩阵行列数。
// ============================================================================

func getBiggestThree(grid [][]int) []int {
	m, n := len(grid), len(grid[0])
	s1 := make([][]int, m+1)
	s2 := make([][]int, m+1)
	for i := range s1 {
		s1[i] = make([]int, n+2)
		s2[i] = make([]int, n+2)
	}
	for i := 1; i <= m; i++ {
		for j := 1; j <= n; j++ {
			// 预处理主对角线前缀和 s1
			s1[i][j] = s1[i-1][j-1] + grid[i-1][j-1]
			// 预处理副对角线前缀和 s2
			s2[i][j] = s2[i-1][j+1] + grid[i-1][j-1]
		}
	}

	ss := treemap.NewWithIntComparator()
	for i := 1; i <= m; i++ {
		for j := 1; j <= n; j++ {
			// 计算中心 (i, j) 可扩展的最大半径 l
			l := min(i-1, m-i, j-1, n-j)
			ss.Put(grid[i-1][j-1], nil)
			for k := 1; k <= l; k++ {
				a := s1[i+k][j] - s1[i][j-k]
				b := s1[i][j+k] - s1[i-k][j]
				c := s2[i][j-k] - s2[i-k][j]
				d := s2[i+k][j] - s2[i][j+k]
				// O(1) 计算菱形边界和并插入有序集合
				ss.Put(a+b+c+d-grid[i+k-1][j-1]+grid[i-k-1][j-1], nil)
			}
			// 若集合元素超过 3 个，移除最小值
			for ss.Size() > 3 {
				x, _ := ss.Min()
				ss.Remove(x.(int))
			}
		}
	}
	ans := make([]int, ss.Size())
	for i, k := range ss.Keys() {
		ans[len(ans)-i-1] = k.(int)
	}
	return ans
}