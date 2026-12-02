// ============================================================================
// 2250. 统计包含每个点的矩形数目 - 方法一：按高度分组 + 排序二分
// 【算法思路】
// 矩形高度 h 的范围很小（1 <= h <= 100），而宽度 l 可达 10^9，因此按高度 h 将所有矩形的宽度 l 分组存入 d[h]，并对每组宽度升序排序。
// 点 (x, y) 被矩形 (l, h) 包含当且仅当 l >= x 且 h >= y。
// 对每个查询点 (x, y)，枚举高度 h in [y, 100]，在有序数组 d[h] 中二分查找首个 >= x 的位置，累加该高度下宽度 >= x 的矩形数量。
// 【图示推演】
// 以 rectangles = [[1,2],[2,3],[2,5]], points = [[2,1],[1,4]] 为例：
// 按高度分组排序：d[2]=[1], d[3]=[2], d[5]=[2]
// 查询 (2, 1): h=2 得 0, h=3 得 1, h=5 得 1 -> 共 2 个
// 查询 (1, 4): h=5 得 1 -> 共 1 个
// 返回 [2, 1]。
// 【复杂度分析】
// 时间复杂度：O(n log n + q * H log n)，其中 n 为矩形数，q 为查询点数，H = 100 为最大高度。
// 空间复杂度：O(n + H)，用于按高度分组存储所有矩形的宽度。
// ============================================================================

func countRectangles(rectangles [][]int, points [][]int) []int {
	n := 101
	d := make([][]int, 101)
	for _, r := range rectangles {
		// 按矩形高度分组存储宽度并排序
		d[r[1]] = append(d[r[1]], r[0])
	}
	for _, v := range d {
		sort.Ints(v)
	}
	var ans []int
	for _, p := range points {
		x, y := p[0], p[1]
		cnt := 0
		// 枚举所有高度 h >= y 的分组
		for h := y; h < n; h++ {
			xs := d[h]
			left, right := 0, len(xs)
			for left < right {
				mid := (left + right) >> 1
				if xs[mid] >= x {
					right = mid
				} else {
					left = mid + 1
				}
			}
			// 二分找到首个 >= x 的下标 left，累加 len(xs) - left
			cnt += len(xs) - left
		}
		ans = append(ans, cnt)
	}
	return ans
}