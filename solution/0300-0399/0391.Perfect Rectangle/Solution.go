// ============================================================================
// 391. 完美矩形 - 方法一：面积校验 + 顶点出现次数奇偶性
//
// 【题目描述】
// 给你一个数组 rectangles ，其中 rectangles[i] = [x_i, y_i, a_i, b_i] 表示一个坐标轴平行的矩形。这个矩形的左下顶点是 (x_i, y_i) ，右上顶点是 (a_i, b_i) 。
//
// 如果所有矩形一起精确覆盖了某个矩形区域，则返回 true ；否则，返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：rectangles = [[1,1,3,3],[3,1,4,2],[3,2,4,4],[1,3,2,4],[2,3,3,4]]
// 输出：true
// 解释：5 个矩形一起可以精确地覆盖一个矩形区域。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：rectangles = [[1,1,2,3],[1,3,2,4],[3,1,4,2],[3,2,4,4]]
// 输出：false
// 解释：两个矩形之间有间隔，无法覆盖成一个矩形。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：rectangles = [[1,1,3,3],[3,1,4,2],[1,3,2,4],[2,2,4,4]]
// 输出：false
// 解释：因为中间有相交区域，虽然形成了矩形，但不是精确覆盖。
//
// 提示：
//
// - 1 <= rectangles.length <= 2 * 10^4
//
// - rectangles[i].length == 4
//
// - -10^5 <= x_i < a_i <= 10^5
//
// - -10^5 <= y_i < b_i <= 10^5
//
// 【算法思路】
// 若干小矩形能严丝合缝、无重叠地拼成一个大矩形，必须同时满足两个充要条件：
// 1）面积相等：所有小矩形的面积之和，等于全部矩形的外接大矩形包围盒 [minX, minY, maxX, maxY] 的面积（排除空隙与同向重叠）；
// 2）顶点匹配：统计所有小矩形的 4 个顶点的出现次数，
//    大矩形的 4 个外角顶点必须各出现恰好 1 次，其余所有内部顶点只能出现 2 次（两矩形边拼接）或 4 次（四矩形十字拼合）。
//    若有任何非外角顶点出现 1 次或 3 次，说明存在错位重叠或空洞。
//
// 【图示推演】
// 以两个并排单位正方形 [0,0,1,1] 和 [1,0,2,1] 拼成 [0,0,2,1] 为例：
//   面积和 = 1 + 1 = 2 == (2-0)*(1-0)；
//   顶点频次：(0,0):1, (0,1):1, (2,0):1, (2,1):1（大矩形四角均出现 1 次）；
//   内部共有拼接顶点 (1,0):2, (1,1):2（均为 2 次） -> 返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n)（使用有序映射如 C++ map 时为 O(n log n)），n 为矩形个数；空间复杂度：O(n)，用于记录顶点出现次数。
// ============================================================================

type pair struct {
	first  int
	second int
}

func isRectangleCover(rectangles [][]int) bool {
	area := 0
	minX, minY := rectangles[0][0], rectangles[0][1]
	maxX, maxY := rectangles[0][2], rectangles[0][3]

	cnt := make(map[pair]int)
	for _, r := range rectangles {
		// 累加小矩形面积并同步扩张外接大矩形的上下左右边界
		area += (r[2] - r[0]) * (r[3] - r[1])

		minX = min(minX, r[0])
		minY = min(minY, r[1])
		maxX = max(maxX, r[2])
		maxY = max(maxY, r[3])

		// 统计各小矩形四个端点的出现次数
		cnt[pair{r[0], r[1]}]++
		cnt[pair{r[0], r[3]}]++
		cnt[pair{r[2], r[3]}]++
		cnt[pair{r[2], r[1]}]++
	}

	// 检查面积是否严密吻合以及外围四角频次是否均为 1
	if area != (maxX-minX)*(maxY-minY) ||
		cnt[pair{minX, minY}] != 1 ||
		cnt[pair{minX, maxY}] != 1 ||
		cnt[pair{maxX, maxY}] != 1 ||
		cnt[pair{maxX, minY}] != 1 {
		return false
	}

	delete(cnt, pair{minX, minY})
	delete(cnt, pair{minX, maxY})
	delete(cnt, pair{maxX, maxY})
	delete(cnt, pair{maxX, minY})

	// 移除外围四角后，剩余内部顶点频次必须为 2 或 4
	for _, c := range cnt {
		if c != 2 && c != 4 {
			return false
		}
	}
	return true
}