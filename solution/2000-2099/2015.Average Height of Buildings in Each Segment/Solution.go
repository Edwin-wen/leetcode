// ============================================================================
// 2015. 每段建筑物的平均高度 - 方法一：差分 + 有序扫描线
//
// 【算法思路】
// 建筑区间 [start, end) 坐标跨度大但端点稀疏，用差分哈希表 cnt 记录每个端点的建筑数量变化（start 加 1，end 减 1），用有序映射 d 记录高度和变化（start 加 height，end 减 height）。
// 按坐标升序遍历所有事件点 k，维护当前区间 [last, k) 内的总高度 s 与建筑栋数 m；若 m > 0，则该段平均高度为 avg = s / m。
// 若当前段与答案中上一段紧密相连（ans.back()[1] == last）且平均高度相同，则直接延长上一段右端点为 k，否则追加新段 [last, k, avg]。
//
// 【图示推演】
// 以 buildings = [[1,5,2], [3,10,4]] 为例：
//   事件点：1(+2, +1栋), 3(+4, +1栋), 5(-2, -1栋), 10(-4, -1栋)
//   扫描 [1,3): s=2, m=1 -> avg=2 -> [1,3,2]
//   扫描 [3,5): s=6, m=2 -> avg=3 -> [3,5,3]
//   扫描 [5,10): s=4, m=1 -> avg=4 -> [5,10,4]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为建筑物数量，排序事件点占主导。
// 空间复杂度：O(n)。
// ============================================================================

func averageHeightOfBuildings(buildings [][]int) [][]int {
	cnt := make(map[int]int)
	d := make(map[int]int)

	for _, e := range buildings {
		start, end, height := e[0], e[1], e[2]
		// 对建筑物数量与高度和在起止端点做差分记录
		cnt[start]++
		cnt[end]--
		d[start] += height
		d[end] -= height
	}

	s, m := 0, 0
	last := -1
	var ans [][]int

	keys := make([]int, 0, len(d))
	for k := range d {
		keys = append(keys, k)
	}
	// 对所有离散事件点坐标升序排序
	sort.Ints(keys)

	for _, k := range keys {
		v := d[k]
		if m > 0 {
			avg := s / m
			// 若当前段与上一段首尾相接且平均高度相同，则合并右端点
			if len(ans) > 0 && ans[len(ans)-1][2] == avg && ans[len(ans)-1][1] == last {
				ans[len(ans)-1][1] = k
			} else {
				ans = append(ans, []int{last, k, avg})
			}
		}
		s += v
		m += cnt[k]
		last = k
	}

	return ans
}
