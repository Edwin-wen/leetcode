// ============================================================================
// 752. 打开转盘锁 - 方法二：双向 BFS
// 【算法思路】
// 单向 BFS 在最坏情况下可能扩展近半个状态空间；由于起点 「0000」 和终点 target 均已知，可同时从两端出发进行双向 BFS，在中间相遇时即可拼出最短路径。
// 维护两个队列 q1、q2 及对应的距离哈希表 m1、m2，每轮优先选择元素数量更少的队列向外扩展一层。若扩展出的合法邻居已出现在另一方向的哈希表中，则两方向步数之和加 1 即为最短旋转次数。
// 【图示推演】
// 以起点 「0000」、终点 「0202」 为例：
//   正向 q1: 「0000」(0) -> 「1000」(1) -> 「1100」(2) -> 「1200」(3)
//   反向 q2: 「0202」(0) -> 「1202」(1) -> 「1201」(2) -> 「1200」(3)
//   状态 「1200」 在 m1 和 m2 中相遇，总步数 = 3 + 3 = 6。
// 【复杂度分析】
// 时间复杂度：O(b^d * d^2 + m * d)，双向扩展显著减少实际访问的状态数，其中 b = 10, d = 4。
// 空间复杂度：O(b^d * d + m * d)，用于存储双端队列、距离哈希表与死亡数字集合。
// ============================================================================

func openLock(deadends []string, target string) int {
	if target == "0000" {
		return 0
	}
	s := make(map[string]bool)
	for _, d := range deadends {
		s[d] = true
	}
	if s["0000"] {
		return -1
	}
	next := func(t string) []string {
		s := []byte(t)
		var res []string
		for i, b := range s {
			s[i] = b - 1
			if s[i] < '0' {
				s[i] = '9'
			}
			res = append(res, string(s))
			s[i] = b + 1
			if s[i] > '9' {
				s[i] = '0'
			}
			res = append(res, string(s))
			s[i] = b
		}
		return res
	}

	// 对当前较小队列向外扩展一层
	extend := func(m1, m2 map[string]int, q *[]string) int {
		for n := len(*q); n > 0; n-- {
			p := (*q)[0]
			*q = (*q)[1:]
			step, _ := m1[p]
			for _, t := range next(p) {
				if s[t] {
					continue
				}
				if _, ok := m1[t]; ok {
					continue
				}
				// 在对侧哈希表中命中，说明双端搜索相遇
				if v, ok := m2[t]; ok {
					return step + 1 + v
				}
				m1[t] = step + 1
				*q = append(*q, t)
			}
		}
		return -1
	}

	bfs := func() int {
		q1 := []string{"0000"}
		q2 := []string{target}
		m1 := map[string]int{"0000": 0}
		m2 := map[string]int{target: 0}
		for len(q1) > 0 && len(q2) > 0 {
			t := -1
			// 始终选择较短的队列进行下一轮扩展
			if len(q1) <= len(q2) {
				t = extend(m1, m2, &q1)
			} else {
				t = extend(m2, m1, &q2)
			}
			if t != -1 {
				return t
			}
		}
		return -1
	}

	return bfs()
}