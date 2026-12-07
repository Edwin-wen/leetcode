// ============================================================================
// 2662. 前往目标的最小代价 - 方法一：Dijkstra
// 【算法思路】
// 最优路径只会在起点、终点以及各条特殊路径的端点之间转移，因此可以把这些关键点看作图节点，使用 Dijkstra 算法求最短路。
// 小根堆 pq 维护三元组 (d, x, y)，表示到达 (x, y) 的当前最小代价 d，初始将 (0, startX, startY) 入堆。
// 每次弹出最小代价状态 (d, x, y) 并用集合 vis 去重：先尝试直接按曼哈顿距离走到终点更新答案 ans，再枚举每条特殊路径 (x1,y1)->(x2,y2)，以代价 d + dist(x,y,x1,y1) + cost 压入出口 (x2, y2)。
// 【图示推演】
// start=(1,1), target=(4,5), roads=[(1,2)->(3,3) cost 2, (3,4)->(4,5) cost 1]：
//   出堆 (0, 1, 1): 直达终点 ans=7；入堆 (0+1+2=3, 3, 3) 等
//   出堆 (3, 3, 3): 直达终点 ans=6；经第 2 条路入堆 (3+1+1=5, 4, 5)
//   出堆 (5, 4, 5): 直达终点 ans=min(6, 5+0)=5 -> 返回 5
// 【复杂度分析】
// 时间复杂度：O(k^2 log k)，其中 k 为特殊路径数量。
// 空间复杂度：O(k^2)，优先队列中最多压入 O(k^2) 条转移边。
// ============================================================================

func minimumCost(start []int, target []int, specialRoads [][]int) int {
	ans := 1 << 30
	const n int = 1e6
	pq := hp{{0, start[0], start[1]}}
	vis := map[int]bool{}
	for len(pq) > 0 {
		p := pq[0]
		heap.Pop(&pq)
		d, x, y := p.d, p.x, p.y
		// 已确定最短路的坐标直接跳过
		if vis[x*n+y] {
			continue
		}
		vis[x*n+y] = true
		// 用从当前点直达终点的总代价更新答案
		ans = min(ans, d+dist(x, y, target[0], target[1]))
		for _, r := range specialRoads {
			x1, y1, x2, y2, cost := r[0], r[1], r[2], r[3], r[4]
			// 枚举特殊路径，经入口跳至出口并压入小根堆
			heap.Push(&pq, tuple{d + dist(x, y, x1, y1) + cost, x2, y2})
		}
	}
	return ans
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

type tuple struct {
	d, x, y int
}
type hp []tuple

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].d < h[j].d }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(tuple)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }