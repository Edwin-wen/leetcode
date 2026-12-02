// ============================================================================
// 2371. 最小化网格中的最大值 - 方法一：排序 + 贪心
//
// 【算法思路】
// 网格中所有元素互不相同，为了保持同行、同列元素的相对大小且使最大值最小，按原值从小到大依次为每个位置 (i, j) 分配尽可能小的正整数。
// 维护每行与每列当前已填入的最大值 rowMax[i] 和 colMax[j]（初始为 0）：当前格子必须严格大于同行列已填的所有较小原值，因此贪心填入 max(rowMax[i], colMax[j]) + 1，并同步更新 rowMax[i] 和 colMax[j]。
//
// 【图示推演】
// 示例：grid = [[3, 1], [2, 5]]
//   按原值升序：(1, 0, 1) -> (2, 1, 0) -> (3, 0, 0) -> (5, 1, 1)
//   (0,1): max(0,0)+1=1 -> rowMax=[1,0], colMax=[0,1]
//   (1,0): max(0,0)+1=1 -> rowMax=[1,1], colMax=[1,1]
//   (0,0): max(1,1)+1=2 -> rowMax=[2,1], colMax=[2,1]
//   (1,1): max(1,1)+1=2 -> 结果 [[2,1], [1,2]]
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，对全部 mn 个元素排序占主导。
// 空间复杂度：O(mn)，用于存储三元组数组及结果矩阵。
// ============================================================================

func minScore(grid [][]int) [][]int {
	m, n := len(grid), len(grid[0])
	nums := [][]int{}
	for i, row := range grid {
		for j, v := range row {
			nums = append(nums, []int{v, i, j})
		}
	}
	// 按网格原值从小到大排序所有坐标
	sort.Slice(nums, func(i, j int) bool { return nums[i][0] < nums[j][0] })
	rowMax := make([]int, m)
	colMax := make([]int, n)
	ans := make([][]int, m)
	for i := range ans {
		ans[i] = make([]int, n)
	}
	for _, num := range nums {
		i, j := num[1], num[2]
		// 当前格子取同行与同列已填最大值加一，保证相对大小不变且最小
		ans[i][j] = max(rowMax[i], colMax[j]) + 1
		// 回写当前行与列的最大值
		rowMax[i] = ans[i][j]
		colMax[j] = ans[i][j]
	}
	return ans
}