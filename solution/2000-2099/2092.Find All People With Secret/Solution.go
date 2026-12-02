// ============================================================================
// 2092. 找出知晓秘密的所有专家 - 方法一：按时间分组 + BFS 图遍历
//
// 【算法思路】
// 1. 秘密共享在同一时刻是瞬时且可传递的，但不同时刻之间不会逆向传播。因此先将所有会议按时间 time 升序排序。
// 2. 维护布尔数组 vis 表示每位专家是否已知晓秘密，初始 vis[0] = vis[firstPerson] = true。
// 3. 双指针 [i, j] 切分出同一时刻的所有会议，建立该时刻的临时无向图 g 并收集参与者集合 s；将 s 中所有已知情者入队，执行 BFS 将同一连通分量内的专家全部标记为知情，再推进到下一时刻。
//
// 【图示推演】
// n = 6, firstPerson = 1, 初始 vis = {0, 1}
// 按时间分组处理 meetings:
//   t = 5:  边 (1,2)   -> 1 已知情 -> BFS 传播至 2, vis = {0, 1, 2}
//   t = 8:  边 (2,3)   -> 2 已知情 -> BFS 传播至 3, vis = {0, 1, 2, 3}
//   t = 10: 边 (1,5)   -> 1 已知情 -> BFS 传播至 5, vis = {0, 1, 2, 3, 5}
//
// 【复杂度分析】
// 时间复杂度：O(m log m + n)，其中 m 为会议数、n 为专家数，排序耗时 O(m log m)，每条会议边建图与 BFS 仅处理常数次。
// 空间复杂度：O(m + n)，用于存储临时图、队列及访问数组。
// ============================================================================

func findAllPeople(n int, meetings [][]int, firstPerson int) []int {
	vis := make([]bool, n)
	vis[0], vis[firstPerson] = true, true
	// 按会议时间升序排序
	sort.Slice(meetings, func(i, j int) bool {
		return meetings[i][2] < meetings[j][2]
	})
	for i, j, m := 0, 0, len(meetings); i < m; i = j + 1 {
		j = i
		// 分组收集同一时刻的所有会议 [i, j]
		for j+1 < m && meetings[j+1][2] == meetings[i][2] {
			j++
		}
		g := map[int][]int{}
		s := map[int]bool{}
		for _, e := range meetings[i : j+1] {
			x, y := e[0], e[1]
			// 针对当前时刻建立临时邻接表并记录参与专家
			g[x] = append(g[x], y)
			g[y] = append(g[y], x)
			s[x], s[y] = true, true
		}
		q := []int{}
		for u := range s {
			if vis[u] {
				q = append(q, u)
			}
		}
		// 多源 BFS 将秘密在同一时刻的连通块内瞬时传播
		for len(q) > 0 {
			u := q[0]
			q = q[1:]
			for _, v := range g[u] {
				if !vis[v] {
					vis[v] = true
					q = append(q, v)
				}
			}
		}
	}
	var ans []int
	for i, v := range vis {
		if v {
			ans = append(ans, i)
		}
	}
	return ans
}