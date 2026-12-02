// ============================================================================
// 2251. 花期内花的数目 - 方法二：有序差分 + 离线查询
// 【算法思路】
// 每朵花的花期 [start, end] 对应区间加 1，可用有序映射（或排序后的差分事件）在 start 处加 1、在 end + 1 处减 1。
// 将所有查询按到达时刻 people[i] 升序排列（保留原下标以便回填答案）。
// 用双指针顺序扫描差分事件，将所有时刻 <= t 的增量累加到当前开放花数 s 中，即为该游客到达时看到的花数。
// 【图示推演】
// 以 flowers = [[1,6],[3,7]], people = [2,7] 为例：
// 差分事件 d: 1:+1, 3:+1, 7:-1, 8:-1
//   查询 t=2: 累加时刻 <=2 的事件 -> s = 1 -> ans = 1
//   查询 t=7: 继续累加时刻 3(+1), 7(-1) -> s = 1 -> ans = 1
// 按原下标回填返回。
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，其中 n 为花的数量，m 为人数。
// 空间复杂度：O(n + m)，用于存储差分表与查询下标数组。
// ============================================================================

func fullBloomFlowers(flowers [][]int, people []int) []int {
	d := map[int]int{}
	for _, f := range flowers {
		// 记录差分事件：在开花时刻加 1，在凋谢后下一时刻减 1
		d[f[0]]++
		d[f[1]+1]--
	}
	ts := []int{}
	for t := range d {
		ts = append(ts, t)
	}
	sort.Ints(ts)
	m := len(people)
	idx := make([]int, m)
	for i := range idx {
		idx[i] = i
	}
	// 按游客到达时间对查询下标离线排序
	sort.Slice(idx, func(i, j int) bool { return people[idx[i]] < people[idx[j]] })
	ans := make([]int, m)
	s, i := 0, 0
	for _, j := range idx {
		t := people[j]
		// 双指针累加所有 <= t 的差分事件，得到时刻 t 的开放花数
		for i < len(ts) && ts[i] <= t {
			s += d[ts[i]]
			i++
		}
		ans[j] = s
	}
	return ans
}