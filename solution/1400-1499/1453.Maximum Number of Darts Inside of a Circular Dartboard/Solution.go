// ============================================================================
// 1453. 圆形靶内的最大飞镖数量 - 方法一：枚举两点确定候选圆心
// 【算法思路】
// 若最优圆至少覆盖 2 个点，总可将圆平移直至至少有 2 个飞镖落在圆周上；否则答案至少为 1。
// 枚举任意两点 P1, P2，若其距离 d <= 2r，由中垂线几何性质可算出以半径 r 过两点的两个候选圆心；对每个候选圆心统计落在圆内或圆周上（加 1e-7 浮点容差）的飞镖数并取最大值。
// 【图示推演】
// 已知 P1(x1,y1), P2(x2,y2), 距离 d <= 2r, 中点 M((x1+x2)/2, (y1+y2)/2)
// 圆心到中点距离 h = sqrt(r^2 - (d/2)^2)
// 单位法向量 n = (dy/d, -dx/d)
// 两个候选圆心：C1 = M + h*n, C2 = M - h*n -> 分别统计距离 <= r + 1e-7 的点数
// 【复杂度分析】
// 时间复杂度 O(n^3)，空间复杂度 O(1)，其中 n <= 100 为飞镖数量。
// ============================================================================

func numPoints(darts [][]int, r int) int {
	n := len(darts)
	maxDarts := 1
	for i := 0; i < n; i++ {
		for j := i + 1; j < n; j++ {
			// 枚举点对并求过这两点且半径为 r 的两个候选圆心
			for _, c := range possibleCenters(darts[i][0], darts[i][1], darts[j][0], darts[j][1], r) {
				maxDarts = max(maxDarts, countDarts(c[0], c[1], darts, r))
			}
		}
	}
	return maxDarts
}

func possibleCenters(x1, y1, x2, y2, r int) [][2]float64 {
	dx := float64(x2 - x1)
	dy := float64(y2 - y1)
	d := math.Sqrt(dx*dx + dy*dy)
	if d > 2*float64(r) {
		return nil
	}
	midX := float64(x1+x2) / 2
	midY := float64(y1+y2) / 2
	// 利用中垂线与勾股定理计算中点到圆心的偏移量
	distToCenter := math.Sqrt(float64(r*r) - (d/2)*(d/2))
	offsetX := distToCenter * dy / d
	offsetY := distToCenter * -dx / d
	return [][2]float64{{midX + offsetX, midY + offsetY}, {midX - offsetX, midY - offsetY}}
}

func countDarts(x, y float64, darts [][]int, r int) (count int) {
	for _, dart := range darts {
		// 带 1e-7 浮点容差统计落入当前圆内的飞镖数量
		if math.Hypot(float64(dart[0])-x, float64(dart[1])-y) <= float64(r)+1e-7 {
			count++
		}
	}
	return
}
