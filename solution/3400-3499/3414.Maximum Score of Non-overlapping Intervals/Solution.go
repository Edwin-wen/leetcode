// ============================================================================
// 3414. 不重叠区间的最大得分 - 方法一：排序 + 二分查找 + 动态规划
//
// 【算法思路】
// 将每个区间附加原始下标后按左端点升序排序，并用二分查找预处理 nxt[i]，表示第一个左端点严格大于区间 i 右端点的位置（端点重合视为重叠）。
// 定义 f[i][k] 表示从排序后第 i 个区间起最多选 k 个不重叠区间的最大权重和，g[i][k] 记录对应的字典序最小原始下标有序列表。
// 倒序转移：不选第 i 个区间继承 (f[i+1][k], g[i+1][k])；选第 i 个区间则从 (f[nxt[i]][k-1], g[nxt[i]][k-1]) 转移并有序插入当前原始下标，权重更大或同权字典序更小时更新。
//
// 【图示推演】
// 排序后区间 (l, r, w, orig_idx) 与 nxt[i] 转移示意:
//   i=0 [1,3,2,0] -> nxt[0]=2 ([4,5] 起不重叠)
//   i=1 [1,5,5,2] -> nxt[1]=3 ([6,9] 起不重叠)
//   转移 f[i][k] = max(不选: f[i+1][k], 选: f[nxt[i]][k-1] + w_i)
//   同分时比较升序原始下标序列 g[i][k]，最终返回 g[0][4]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分均为 O(n log n)，DP 状态数 4n 且下标列表长度不超过 4。
// 空间复杂度：O(n)，用于存储排序数组、nxt 数组及 DP 状态表。
// ============================================================================

func maximumWeight(intervals [][]int) []int {
	n := len(intervals)
	arr := make([][4]int, n)
	for i, e := range intervals {
		arr[i] = [4]int{e[0], e[1], e[2], i}
	}
	// 附加原始下标后按左端点、右端点升序排序
	sort.Slice(arr, func(i, j int) bool {
		if arr[i][0] != arr[j][0] {
			return arr[i][0] < arr[j][0]
		}
		return arr[i][1] < arr[j][1]
	})
	nxt := make([]int, n)
	for i := 0; i < n; i++ {
		l, r := i+1, n
		// 二分查找首个左端点严格大于当前右端点的不重叠区间 nxt[i]
		for l < r {
			mid := (l + r) >> 1
			if arr[mid][0] > arr[i][1] {
				r = mid
			} else {
				l = mid + 1
			}
		}
		nxt[i] = l
	}
	f := make([][5]int64, n+1)
	g := make([][5][]int, n+1)
	for i := n - 1; i >= 0; i-- {
		for k := 1; k < 5; k++ {
			s1, a1 := f[i+1][k], g[i+1][k]
			a2 := append([]int(nil), g[nxt[i]][k-1]...)
			x := arr[i][3]
			// 将当前原始下标有序插入方案切片，保持升序便于字典序比较
			j := sort.SearchInts(a2, x)
			a2 = append(a2, 0)
			copy(a2[j+1:], a2[j:])
			a2[j] = x
			s2 := f[nxt[i]][k-1] + int64(arr[i][2])
			// 优先取权重更大者，权重相同时取下标序列字典序更小者
			if s2 > s1 || (s2 == s1 && lessInts(a2, a1)) {
				f[i][k] = s2
				g[i][k] = a2
			} else {
				f[i][k] = s1
				g[i][k] = a1
			}
		}
	}
	return g[0][4]
}

func lessInts(a, b []int) bool {
	m := min(len(a), len(b))
	for i := 0; i < m; i++ {
		if a[i] != b[i] {
			return a[i] < b[i]
		}
	}
	return len(a) < len(b)
}
