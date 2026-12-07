// ============================================================================
// 2613. 美数对 - 方法一：排序 + 分治
// 【算法思路】
// 问题等价于在二维平面上求曼哈顿距离最小的点对，距离相同时取下标字典序最小的一对。
// 先用哈希表检查是否存在重合点：重合点距离为 0，若存在则直接返回字典序最小的重复点下标对。
// 无重合点时，将所有点按 x 坐标排序后分治：先递归求左右两半的最优解 (d1, pi1, pj1)，再收集距中线 x 横向距离不超过 d1 的带状区域点集，
// 按 y 坐标排序后扫描纵坐标差不超过 d1 的点对，用曼哈顿距离与下标字典序更新当前区间最优解。
// 【图示推演】
// points 按 x 排序后分治区间 [l, r]，中线横坐标为 x = points[m].x：
//   左半最优 d_L | 右半最优 d_R -> 合并取更优者 d1
//   带状区域 |p.x - x| <= d1 内按 y 排序，仅枚举 t[j].y - t[i].y <= d1 的点对
//   比较 (dist, min(i,j), max(i,j)) 更新全局最小曼哈顿距离与最小字典序下标对
// 【复杂度分析】
// 时间复杂度：O(n log^2 n)（每层带状区域排序），实际常数极小。
// 空间复杂度：O(n)，用于存储点集、哈希表与递归栈。
// ============================================================================

func beautifulPair(nums1 []int, nums2 []int) []int {
	n := len(nums1)
	pl := map[[2]int][]int{}
	for i := 0; i < n; i++ {
		k := [2]int{nums1[i], nums2[i]}
		pl[k] = append(pl[k], i)
	}
	points := [][3]int{}
	for i := 0; i < n; i++ {
		k := [2]int{nums1[i], nums2[i]}
		// 存在重合点时距离为 0，直接返回前两个下标
		if len(pl[k]) > 1 {
			return []int{pl[k][0], pl[k][1]}
		}
		points = append(points, [3]int{nums1[i], nums2[i], i})
	}
	sort.Slice(points, func(i, j int) bool { return points[i][0] < points[j][0] })

	var dfs func(l, r int) [3]int
	dfs = func(l, r int) [3]int {
		if l >= r {
			return [3]int{1 << 30, -1, -1}
		}
		m := (l + r) >> 1
		x := points[m][0]
		t1 := dfs(l, m)
		t2 := dfs(m+1, r)
		// 比较左右子区间结果，优先最小距离，其次最小字典序
		if t1[0] > t2[0] || (t1[0] == t2[0] && (t1[1] > t2[1] || (t1[1] == t2[1] && t1[2] > t2[2]))) {
			t1 = t2
		}
		t := [][3]int{}
		for i := l; i <= r; i++ {
			if abs(points[i][0]-x) <= t1[0] {
				t = append(t, points[i])
			}
		}
		sort.Slice(t, func(i, j int) bool { return t[i][1] < t[j][1] })
		for i := 0; i < len(t); i++ {
			for j := i + 1; j < len(t); j++ {
				// 按 y 排序后，纵坐标差大于当前最优距离 d1 时立即跳出
				if t[j][1]-t[i][1] > t1[0] {
					break
				}
				pi := min(t[i][2], t[j][2])
				pj := max(t[i][2], t[j][2])
				d := dist(t[i][0], t[i][1], t[j][0], t[j][1])
				if d < t1[0] || (d == t1[0] && (pi < t1[1] || (pi == t1[1] && pj < t1[2]))) {
					t1 = [3]int{d, pi, pj}
				}
			}
		}
		return t1
	}
	ans := dfs(0, n-1)
	return []int{ans[1], ans[2]}
}

func dist(x1, y1, x2, y2 int) int {
	return abs(x1-x2) + abs(y1-y2)
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}
