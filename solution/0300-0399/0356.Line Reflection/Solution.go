// ============================================================================
// 356. 直线镜像 - 方法一：极值中线 + 集合查重
//
// 【算法思路】
// 若所有点关于平行于 y 轴的某条竖直线 x = mid 成镜像对称，则最左端点的横坐标 minX 与最右端点的横坐标 maxX 必然互为镜像，即 mid = (minX + maxX) / 2。
// 令 s = minX + maxX（避免除以 2 产生浮点数误差）。先遍历一次所有点，求得 minX、maxX 并将全部点去重存入集合 pointSet；
// 再遍历每个点 (x, y)，验证其镜像点 (s - x, y) 是否也存在于 pointSet 中。若全部存在则返回 true，否则返回 false。
//
// 【图示推演】
// 以 points = [[1, 1], [-1, 1]] 为例：
//   扫描得到 minX = -1, maxX = 1 -> s = -1 + 1 = 0, pointSet = {(1,1), (-1,1)}
//   检验 (1, 1): 对称点 (0 - 1, 1) = (-1, 1) 在集合中
//   检验 (-1, 1): 对称点 (0 - (-1), 1) = (1, 1) 在集合中 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n)（基于哈希集合）或 O(n log n)（基于平衡树集合），其中 n 为点数。
// 空间复杂度：O(n)，集合最多存储 n 个坐标点。
// ============================================================================

func isReflected(points [][]int) bool {
	const inf = 1 << 30
	minX, maxX := inf, -inf
	pointSet := map[[2]int]bool{}
	for _, p := range points {
		// 遍历所有点记录 x 极值并存入哈希集合
		minX = min(minX, p[0])
		maxX = max(maxX, p[0])
		pointSet[[2]int{p[0], p[1]}] = true
	}
	// 计算对称横坐标之和 s = minX + maxX
	s := minX + maxX
	for _, p := range points {
		// 逐点检查其镜像点 (s - x, y) 是否存在
		if !pointSet[[2]int{s - p[0], p[1]}] {
			return false
		}
	}
	return true
}