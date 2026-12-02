// ============================================================================
// 1001. 网格照明 - 方法一：哈希表
// 【算法思路】
// 网格边长 n 可达 10^9，不能直接开二维数组。一盏位于 (i, j) 的灯照亮行 i、列 j、主对角线 i - j 和副对角线 i + j，因此用集合 s 去重记录亮灯坐标，并用四张哈希表分别统计这四条直线上的亮灯数量。
// 每次查询 (i, j) 时，只要其所在四条直线中任意一条的灯数大于 0 即被照亮；随后遍历 (i, j) 及其周围 8 个邻格，若存在亮灯则从集合移除并将对应四条直线的计数各减 1。
// 【图示推演】
// 示例：n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,0]]
//   初始：row={0:1,4:1}, col={0:1,4:1}, diag1={0:2}, diag2={0:1,8:1}
//   查询 (1,1)：diag1[0]=2 > 0 -> ans[0]=1；关闭九宫格内的 (0,0)，diag1[0] 变为 1
//   查询 (1,0)：四条线计数均为 0 -> ans[1]=0 -> 返回 [1, 0]
// 【复杂度分析】
// 时间复杂度：O(m + q)，其中 m、q 分别为 lamps 和 queries 长度。空间复杂度：O(m)。
// ============================================================================

func gridIllumination(n int, lamps [][]int, queries [][]int) []int {
	row, col, diag1, diag2 := map[int]int{}, map[int]int{}, map[int]int{}, map[int]int{}
	type pair struct{ x, y int }
	s := map[pair]bool{}
	for _, lamp := range lamps {
		i, j := lamp[0], lamp[1]
		p := pair{i, j}
		// 去重记录亮灯位置，更新四条直线的亮灯计数
		if !s[p] {
			s[p] = true
			row[i]++
			col[j]++
			diag1[i-j]++
			diag2[i+j]++
		}
	}
	m := len(queries)
	ans := make([]int, m)
	for k, q := range queries {
		i, j := q[0], q[1]
		// 判断查询点所在的四条直线是否存在亮灯
		if row[i] > 0 || col[j] > 0 || diag1[i-j] > 0 || diag2[i+j] > 0 {
			ans[k] = 1
		}
		for x := i - 1; x <= i+1; x++ {
			for y := j - 1; y <= j+1; y++ {
				p := pair{x, y}
				// 遍历 3x3 邻域，熄灭存在的灯并更新计数
				if s[p] {
					s[p] = false
					row[x]--
					col[y]--
					diag1[x-y]--
					diag2[x+y]--
				}
			}
		}
	}
	return ans
}