// ============================================================================
// 2101. 引爆最多的炸弹 - 方法一：有向图建模 + BFS
//
// 【算法思路】
// 1. 炸弹的引爆关系具有单向性（大半径可引爆小半径，反之未必）。枚举所有炸弹对 (i, j)，若欧氏距离 hypot(x1 - x2, y1 - y2) <= r1，则建立有向边 i -> j；若距离 <= r2，则建立有向边 j -> i。
// 2. 依次以每枚炸弹 k 为起点执行 BFS，统计从 k 出发可达的节点总数 cnt，更新最大值 ans；若某次 cnt == n，说明已引爆全部炸弹，直接提前返回 n。
//
// 【图示推演】
// bombs = [[2,1,3], [6,1,4]]
//   dist(0, 1) = 4
//   0 的半径 r0 = 3 < 4 (不能引爆 1)  -> g[0] = []
//   1 的半径 r1 = 4 >= 4 (可引爆 0)   -> g[1] = [0]
//   BFS(0) 可达 {0} (cnt=1); BFS(1) 可达 {1, 0} (cnt=2 == n -> 返回 2)
//
// 【复杂度分析】
// 时间复杂度：O(n^3)，建图 O(n^2)，最多 n 次 BFS，每次至多遍历 O(n^2) 条边。
// 空间复杂度：O(n^2)，有向图邻接表最多存储 O(n^2) 条边。
// ============================================================================

func maximumDetonation(bombs [][]int) (ans int) {
	n := len(bombs)
	g := make([][]int, n)
	for i, p1 := range bombs[:n-1] {
		for j := i + 1; j < n; j++ {
			p2 := bombs[j]
			// 根据两炸弹距离与各自半径建立有向引爆图
			dist := math.Hypot(float64(p1[0]-p2[0]), float64(p1[1]-p2[1]))
			if dist <= float64(p1[2]) {
				g[i] = append(g[i], j)
			}
			if dist <= float64(p2[2]) {
				g[j] = append(g[j], i)
			}
		}
	}
	for k := 0; k < n; k++ {
		q := []int{k}
		vis := make([]bool, n)
		vis[k] = true
		// 从第 k 枚炸弹出发 BFS 统计可达炸弹数量
		cnt := 0
		for len(q) > 0 {
			i := q[0]
			q = q[1:]
			cnt++
			for _, j := range g[i] {
				if !vis[j] {
					vis[j] = true
					q = append(q, j)
				}
			}
		// 覆盖全部 n 枚炸弹时直接剪枝返回
		}
		if cnt == n {
			return n
		}
		ans = max(ans, cnt)
	}
	return
}