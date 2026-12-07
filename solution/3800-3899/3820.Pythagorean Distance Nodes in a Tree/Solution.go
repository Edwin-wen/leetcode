// ============================================================================
// 3820. 树上的勾股距离节点 - 方法一：BFS + 枚举
// 【算法思路】
// 树中任意两点间的距离等于以其中一个点为源点做广度优先搜索（BFS）得到的最短路径边数。
// 分别以 x、y、z 为起点执行三次 BFS，得到所有节点到这三个目标节点的距离数组 d1、d2、d3；随后枚举每个节点 u，将其三个距离升序排列为 a <= b <= c，判断是否满足 a^2 + b^2 == c^2（注意使用 64 位整数防止平方溢出）。
// 【图示推演】
// 以 n = 4, edges = [[0,1],[0,2],[0,3]], x = 1, y = 2, z = 3 为例：
//   BFS(1) -> d1 = [1, 0, 2, 2]
//   BFS(2) -> d2 = [1, 2, 0, 2]
//   BFS(3) -> d3 = [1, 2, 2, 0]
//   节点 0: (1,1,1) -> 1+1 != 1 (否); 节点 1,2,3: (0,2,2) -> 0+4 == 4 (是) => 共 3 个。
// 【复杂度分析】
// 时间复杂度：O(n)，建图、三次 BFS 与枚举校验均为线性时间。
// 空间复杂度：O(n)，用于存储邻接表、BFS 队列与三个距离数组。
// ============================================================================

func specialNodes(n int, edges [][]int, x int, y int, z int) int {
	g := make([][]int, n)
	for _, e := range edges {
		u, v := e[0], e[1]
		g[u] = append(g[u], v)
		g[v] = append(g[v], u)
	}

	const inf = int(1e9)

	bfs := func(i int) []int {
		dist := make([]int, n)
		for k := 0; k < n; k++ {
			dist[k] = inf
		}
		q := make([]int, 0)
		dist[i] = 0
		q = append(q, i)
		for len(q) > 0 {
			sz := len(q)
			for ; sz > 0; sz-- {
				u := q[0]
				q = q[1:]
				for _, v := range g[u] {
					// 首次到达节点 v 时更新最短距离并入队
					if dist[v] > dist[u]+1 {
						dist[v] = dist[u] + 1
						q = append(q, v)
					}
				}
			}
		}
		return dist
	}

	// 分别从 x、y、z 出发执行 BFS 求单源最短路
	d1 := bfs(x)
	d2 := bfs(y)
	d3 := bfs(z)

	ans := 0
	for i := 0; i < n; i++ {
		a := []int{d1[i], d2[i], d3[i]}
		sort.Ints(a)
		x0, x1, x2 := int64(a[0]), int64(a[1]), int64(a[2])
		// 转为 int64 防溢出，校验升序三距离是否满足勾股定理
		if x0*x0+x1*x1 == x2*x2 {
			ans++
		}
	}
	return ans
}
