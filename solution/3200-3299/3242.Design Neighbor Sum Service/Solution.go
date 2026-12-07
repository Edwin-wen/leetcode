// ============================================================================
// 3242. 设计相邻元素求和服务 - 方法一：哈希表
// 【算法思路】
// 由于网格中元素互不相同，初始化时遍历 grid，用哈希表 d 记录每个值对应的坐标 (i, j)。
// 将上下左右四方向与对角线四方向分别压缩存储在 dirs[0] 和 dirs[1] 中，查询时 O(1) 取出坐标并遍历对应 4 个方向的合法邻居累加求和。
// 【图示推演】
// grid = [[0,1,2],[3,4,5],[6,7,8]]
// 哈希表 d: 4 -> (1, 1)
// adjacentSum(4): 方向 dirs[0] (-1,0),(0,1),(1,0),(0,-1) -> 1+5+7+3 = 16
// diagonalSum(4): 方向 dirs[1] (-1,1),(1,1),(1,-1),(-1,-1) -> 2+8+6+0 = 16
// 【复杂度分析】
// 初始化时间复杂度 O(mn)，单次查询时间复杂度 O(1)，空间复杂度 O(mn)。
// ============================================================================

type NeighborSum struct {
	grid [][]int
	d    map[int][2]int
	dirs [2][5]int
}

func Constructor(grid [][]int) NeighborSum {
	d := map[int][2]int{}
	for i, row := range grid {
		for j, x := range row {
			// 预处理每个网格值到其坐标 (i, j) 的映射
			d[x] = [2]int{i, j}
		}
	}
	// dirs[0] 表示上下左右四方向，dirs[1] 表示四条对角线方向
	dirs := [2][5]int{{-1, 0, 1, 0, -1}, {-1, 1, 1, -1, -1}}
	return NeighborSum{grid, d, dirs}
}

func (this *NeighborSum) AdjacentSum(value int) int {
	return this.cal(value, 0)
}

func (this *NeighborSum) DiagonalSum(value int) int {
	return this.cal(value, 1)
}

func (this *NeighborSum) cal(value, k int) int {
	p := this.d[value]
	s := 0
	for q := 0; q < 4; q++ {
		x, y := p[0]+this.dirs[k][q], p[1]+this.dirs[k][q+1]
		// 边界检查后累加合法邻居的值
		if x >= 0 && x < len(this.grid) && y >= 0 && y < len(this.grid[0]) {
			s += this.grid[x][y]
		}
	}
	return s
}

/**
 * Your NeighborSum object will be instantiated and called as such:
 * obj := Constructor(grid);
 * param_1 := obj.AdjacentSum(value);
 * param_2 := obj.DiagonalSum(value);
 */
