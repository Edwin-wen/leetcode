// ============================================================================
// 3394. 判断网格图能否被切割成块 - 方法一：坐标投影 + 扫描线
// 【算法思路】
// 两条平行切割线把所有互不重叠的矩形分成三块非空区域，等价于矩形在 x 轴或 y 轴上的投影区间合并后至少形成 3 个互不相交（允许端点相接）的独立区间块。
// 分别在 x 轴和 y 轴上构造扫描线事件：起点记为 1（覆盖数 +1），终点记为 0（覆盖数 -1），同坐标时终点 0 排在起点 1 之前以允许在贴边处切割。扫描过程中每当覆盖数 overlap 降回 0 即完成一个独立块，若独立块数 lines >= 3 则存在合法的两条切割线。
// 【图示推演】
// 示例 1: y 轴投影区间 [0,2], [2,4], [2,3], [4,5]
// 扫描线排序后: (0,+1)->(2,-1)[overlap=0, lines=1]->(2,+1)->(2,+1)->(3,-1)->(4,-1)[overlap=0, lines=2]->(4,+1)->(5,-1)[overlap=0, lines=3]
// lines = 3 >= 3（对应 y=2 与 y=4 两条水平切割线）-> 返回 true
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为矩形数量，主要开销为排序。空间复杂度：O(m)。
// ============================================================================

type Pair struct {
	val int
	typ int // 1 = start, 0 = end
}

func countLineIntersections(coords []Pair) bool {
	lines := 0
	overlap := 0
	for _, p := range coords {
		if p.typ == 0 {
			overlap--
		} else {
			overlap++
		}
		// 覆盖数归零说明形成一个完整独立区间块，块数 >= 3 则合法
		if overlap == 0 {
			lines++
		}
	}
	return lines >= 3
}

func checkValidCuts(n int, rectangles [][]int) bool {
	var xCoords []Pair
	var yCoords []Pair

	for _, rect := range rectangles {
		x1, y1, x2, y2 := rect[0], rect[1], rect[2], rect[3]

		yCoords = append(yCoords, Pair{y1, 1}) // start
		yCoords = append(yCoords, Pair{y2, 0}) // end

		xCoords = append(xCoords, Pair{x1, 1})
		xCoords = append(xCoords, Pair{x2, 0})
	}

	sort.Slice(yCoords, func(i, j int) bool {
		if yCoords[i].val == yCoords[j].val {
			// 同坐标时终点 (0) 优先于起点 (1)，允许在矩形贴边处切割
			return yCoords[i].typ < yCoords[j].typ // end before start
		}
		return yCoords[i].val < yCoords[j].val
	})

	sort.Slice(xCoords, func(i, j int) bool {
		if xCoords[i].val == xCoords[j].val {
			return xCoords[i].typ < xCoords[j].typ
		}
		return xCoords[i].val < xCoords[j].val
	})

	// 水平或竖直任一方向满足即可返回 true
	return countLineIntersections(yCoords) || countLineIntersections(xCoords)
}