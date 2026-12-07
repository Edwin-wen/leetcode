// ============================================================================
// 2747. 统计没有收到请求的服务器数目 - 方法一：离线查询 + 排序 + 双指针
// 【算法思路】
// 1. 将日志按时间升序排序，同时将所有查询连同原始下标按查询时间升序排序（离线处理）。
// 2. 维护滑动窗口 [r - x, r]：右指针 k 将时间 <= r 的日志加入哈希表计数，左指针 j 将时间 < r - x 的日志移出（计数归零时删除键）。
// 3. 此时哈希表大小即为窗口内收到过请求的服务器种数，n 减去该值即得当前查询答案。
// 【图示推演】
// 例: n=3, logs=[[1,3],[1,5],[2,6]] (已按时间排序), x=5, queries=[10,11]
// q=10 -> 窗口[5,10]: k 纳入 [1,3],[1,5],[2,6]; j 移出 [1,3] -> 活跃={1,2} -> ans=3-2=1
// q=11 -> 窗口[6,11]: k 不动; j 移出 [1,5] -> 活跃={2} -> ans=3-1=2
// 【复杂度分析】
// 时间复杂度：O(l log l + m log m)；空间复杂度：O(l + m)，其中 l 为日志数，m 为查询数。
// ============================================================================

func countServers(n int, logs [][]int, x int, queries []int) []int {
	// 将日志按请求时间戳升序排序
	sort.Slice(logs, func(i, j int) bool { return logs[i][1] < logs[j][1] })
	m := len(queries)
	qs := make([][2]int, m)
	for i, q := range queries {
		qs[i] = [2]int{q, i}
	}
	// 离线查询：按查询时间升序排序并保留原下标
	sort.Slice(qs, func(i, j int) bool { return qs[i][0] < qs[j][0] })
	cnt := map[int]int{}
	ans := make([]int, m)
	j, k := 0, 0
	for _, q := range qs {
		r, i := q[0], q[1]
		l := r - x
		// 右指针 k 扩展：纳入时间不超过 r 的日志
		for k < len(logs) && logs[k][1] <= r {
			cnt[logs[k][0]]++
			k++
		}
		// 左指针 j 收缩：移除时间早于 l 的过期日志
		for j < len(logs) && logs[j][1] < l {
			cnt[logs[j][0]]--
			if cnt[logs[j][0]] == 0 {
				delete(cnt, logs[j][0])
			}
			j++
		}
		// 总服务器数减去活跃服务器种数即为无请求服务器数
		ans[i] = n - len(cnt)
	}
	return ans
}