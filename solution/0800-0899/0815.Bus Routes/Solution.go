// ============================================================================
// 815. 公交路线 - 方法一：BFS
// 【算法思路】
// 求从 source 到 target 的最少乘坐公交车数，同一辆公交车内的任意两站之间只需乘车 1 次，因此应按「换乘公交次数」作为 BFS 层级扩展。
// 先建立站点到经过它的所有公交线路索引的倒排哈希表 g；若 source == target 直接返回 0，若起终点任一不在 g 中则返回 -1。
// 使用队列按 (当前站点, 已乘车数) 进行 BFS，并分别维护已访问公交线路集合 visBus 与已访问站点集合 visStop，确保每条线路与每个站点至多扩展一次。
// 【图示推演】
// 示例：routes = [[1,2,7], [3,6,7]], source = 1, target = 6
//   倒排表 g: 1->[0], 2->[0], 7->[0,1], 3->[1], 6->[1]
//   起点入队: (1, 0)
//   第 1 轮乘 0 号车 -> 站 2(1), 站 7(1) 入队
//   第 2 轮从站 7 乘 1 号车 -> 站 3(2), 站 6(2) -> 命中 target=6, 返回 2
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为所有公交线路站点总数，每条线路和每个站点最多访问一次。
// 空间复杂度：O(L)，用于存储站点到线路映射表及 BFS 队列与去重集合。
//
// 【语言实现说明】
// Go 版本使用标准库 container/list 双向链表作为 BFS 队列。
// ============================================================================

func numBusesToDestination(routes [][]int, source int, target int) int {
	if source == target {
		return 0
	}

	// 构建站点到公交线路编号列表的映射表
	g := make(map[int][]int)
	for i, route := range routes {
		for _, stop := range route {
			g[stop] = append(g[stop], i)
		}
	}

	if g[source] == nil || g[target] == nil {
		return -1
	}

	// 使用双向链表作为队列，压入起点与初始乘车数 0
	q := list.New()
	q.PushBack([2]int{source, 0})
	visBus := make(map[int]bool)
	visStop := make(map[int]bool)
	visStop[source] = true

	for q.Len() > 0 {
		front := q.Front()
		q.Remove(front)
		stop, busCount := front.Value.([2]int)[0], front.Value.([2]int)[1]

		if stop == target {
			return busCount
		}

		// 遍历经过当前站点的未访问线路，扩展其所有未访问站点
		for _, bus := range g[stop] {
			if !visBus[bus] {
				visBus[bus] = true
				for _, nextStop := range routes[bus] {
					if !visStop[nextStop] {
						visStop[nextStop] = true
						q.PushBack([2]int{nextStop, busCount + 1})
					}
				}
			}
		}
	}

	return -1
}
