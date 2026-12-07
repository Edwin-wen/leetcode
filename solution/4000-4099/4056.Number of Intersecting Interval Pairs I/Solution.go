// ============================================================================
// 4056. 统计相交区间对 I - 方法一：排序 + 双指针
// 【算法思路】
// 两个闭区间不相交当且仅当一个区间的右端点严格小于另一个区间的左端点。总区间对数为 n*(n-1)/2，采用补集思想减去所有不相交对数。
// 将所有左端点 starts 与右端点 ends 分别升序排序，顺序遍历每个左端点 start，用单调右移指针 i 统计 ends[i] < start 的区间个数，每个不相交对恰好被统计一次。
// 【图示推演】
// 示例: intervals = [[1, 2], [2, 3], [3, 4]], 总对数 = 3*2/2 = 3
// 排序后: starts = [1, 2, 3], ends = [2, 3, 4]
// start=1: ends[i]<1 的个数 i=0, ans=3-0=3
// start=2: ends[i]<2 的个数 i=0, ans=3-0=3
// start=3: ends[0]=2<3 -> i=1, ans=3-1=2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为区间数量。
// ============================================================================

func countIntersectingIntervals(intervals [][]int) int {
	n := len(intervals)
	starts := make([]int, n)
	ends := make([]int, n)
	for i, p := range intervals {
		starts[i] = p[0]
		ends[i] = p[1]
	}
	// 分别对所有区间的左端点和右端点升序排序
	slices.Sort(starts)
	slices.Sort(ends)
	// 初始化答案为总区间对数 n*(n-1)/2
	ans := n * (n - 1) / 2
	i := 0
	for _, start := range starts {
		// 推进指针 i 统计满足 ends[i] < start 的不相交区间数
		for i < n && ends[i] < start {
			i++
		}
		ans -= i
	}
	return ans
}
