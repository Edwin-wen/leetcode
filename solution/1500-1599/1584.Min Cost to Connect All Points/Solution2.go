// ============================================================================
// 1584. 连接所有点的最小费用 - 方法二：Kruskal 算法
//
// 【算法思路】
// 1. 枚举所有点对 (i, j) 生成无向边 (cost, i, j)，并按曼哈顿距离 cost 升序排序。
// 2. 使用并查集维护连通性，按边权从小到大遍历：若两端已在同一连通块则跳过（避免成环），否则合并两端并累加费用。
// 3. 当剩余连通分量数降至 1（即已选出 n - 1 条边）时提前结束并返回总费用。
//
// 【图示推演】
// points = [[0,0], [2,2], [3,10], [5,2], [7,0]]
// 按权排序关键边: (3, 1-3), (4, 0-1), (4, 3-4), (7, 0-3 跳过), (9, 1-2)
// 依次合并 1-3(+3), 0-1(+4), 3-4(+4), 1-2(+9) -> 连通块数=1，返回 20
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 log n)，共有 O(n^2) 条边，排序占主导。
// - 空间复杂度：O(n^2)，用于存储全部边列表。
// ============================================================================

func minCostConnectPoints(points [][]int) int {
	n := len(points)
	var g [][]int
	for i, p := range points {
		x1, y1 := p[0], p[1]
		for j := i + 1; j < n; j++ {
			x2, y2 := points[j][0], points[j][1]
			g = append(g, []int{abs(x1-x2) + abs(y1-y2), i, j})
		}
	}
	sort.Slice(g, func(i, j int) bool {
		// 将所有边按曼哈顿距离从小到大排序
		return g[i][0] < g[j][0]
	})
	ans := 0
	p := make([]int, n)
	for i := range p {
		p[i] = i
	}
	var find func(x int) int
	find = func(x int) int {
		if p[x] != x {
			p[x] = find(p[x])
		}
		return p[x]
	}
	for _, e := range g {
		cost, i, j := e[0], e[1], e[2]
		// 若两点已连通则跳过，避免形成环
		if find(i) == find(j) {
			continue
		}
		p[find(i)] = find(j)
		ans += cost
		n--
		if n == 1 {
			// 合并满 n - 1 条边后全图连通，提前返回最小总费用
			return ans
		}
	}
	return 0
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}