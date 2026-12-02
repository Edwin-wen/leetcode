// ============================================================================
// 2013. 检测正方形 - 方法一：嵌套哈希表
//
// 【算法思路】
// 使用嵌套哈希表 cnt[x][y] 记录平面上每个点 (x, y) 出现的次数，add(x, y) 只需将对应计数加 1。
// 查询 count(x1, y1) 时，枚举数据流中所有不同的横坐标 x2（x2 != x1），由此确定正方形的边长 d = x2 - x1（面积为正）。
// 固定底边 (x1, y1)-(x2, y1) 后，另外两个顶点唯一落在上方 (x1, y1 + d), (x2, y1 + d) 或下方 (x1, y1 - d), (x2, y1 - d)，分别将三个顶点的出现次数相乘并累加即可。
//
// 【图示推演】
// 已添加点：(3,10), (11,2), (3,2)，查询 (x1, y1) = (11, 10)：
//   枚举 x2 = 3 -> d = 3 - 11 = -8
//   上方 y1 + d = 2 -> 点 (3,10), (11,2), (3,2) 计数均为 1 -> 乘积 1*1*1 = 1
//   下方 y1 - d = 18 -> 计数为 0 -> 乘积 0  ==> 返回 1
//
// 【复杂度分析】
// 时间复杂度：add 为 O(1)，count 为 O(X)，其中 X 为不同横坐标的数量（不超过 1001）。
// 空间复杂度：O(n)，其中 n 为添加的点数。
// ============================================================================

type DetectSquares struct {
	cnt map[int]map[int]int
}

func Constructor() DetectSquares {
	return DetectSquares{map[int]map[int]int{}}
}

func (this *DetectSquares) Add(point []int) {
	x, y := point[0], point[1]
	if _, ok := this.cnt[x]; !ok {
		this.cnt[x] = map[int]int{}
	}
	// 记录点 (x, y) 的出现频次
	this.cnt[x][y]++
}

func (this *DetectSquares) Count(point []int) (ans int) {
	x1, y1 := point[0], point[1]
	if cnt1, ok := this.cnt[x1]; ok {
		for x2, cnt2 := range this.cnt {
			if x2 != x1 {
				// 枚举不同横坐标 x2，确定正方形边长 d
				d := x2 - x1
				// 分别累加上下两侧构成正方形的三点频次乘积
				ans += cnt2[y1] * cnt1[y1+d] * cnt2[y1+d]
				ans += cnt2[y1] * cnt1[y1-d] * cnt2[y1-d]
			}
		}
	}
	return
}

/**
 * Your DetectSquares object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Add(point);
 * param_2 := obj.Count(point);
 */