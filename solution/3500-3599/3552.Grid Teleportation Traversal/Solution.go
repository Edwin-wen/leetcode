// ============================================================================
// 3552. 网格传送门旅游 - 方法一：0-1 BFS
// 【算法思路】
// 网格中向四邻域移动的边权为 1，同字母传送门之间传送的边权为 0，且每个字母的传送门最多使用一次。这是典型的边权仅为 0 和 1 的最短路问题，适合使用双端队列 0-1 BFS。
// 先预处理哈希表 g，将每个大写字母对应的所有网格坐标分组保存。从 (0, 0) 出发，维护最短距离数组 dist。
// 每次从队头弹出 (i, j)：若到达终点直接返回；若该位置是尚未使用的传送门字母 c，则将 g[c] 中所有更优位置以距离 d 压入队头并删除 g[c]（防止重复传送）；再向四个方向扩展非障碍物邻居，以距离 d + 1 压入队尾。
// 【图示推演】
// 以 matrix = [「A..」, 「.A.」, 「...」] 为例：
// 1. 初始队头弹出 (0, 0) (d=0)，为传送门 'A' -> 零代价传送至 (1, 1) (d=0) 压入队头，并删除 'A'
// 2. 队头弹出 (1, 1) (d=0) -> 普通移动扩展 (1, 2) (d=1), (2, 1) (d=1) 压入队尾
// 3. 弹出 (1, 2) (d=1) -> 扩展终点 (2, 2) (d=2)，最终返回 2
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个格子和每个传送门字母最多被松弛处理常数次。
// 空间复杂度：O(m * n)，距离数组、双端队列与传送门映射表均占 O(m * n) 空间。
// ============================================================================

type pair struct{ x, y int }

func minMoves(matrix []string) int {
	m, n := len(matrix), len(matrix[0])
	g := make(map[rune][]pair)
	for i := 0; i < m; i++ {
		for j, c := range matrix[i] {
			if unicode.IsLetter(c) {
				// 按字母分组收集所有传送门位置
				g[c] = append(g[c], pair{i, j})
			}
		}
	}
	dirs := []int{-1, 0, 1, 0, -1}
	INF := 1 << 30
	dist := make([][]int, m)
	for i := range dist {
		dist[i] = make([]int, n)
		for j := range dist[i] {
			dist[i][j] = INF
		}
	}
	dist[0][0] = 0
	q := list.New()
	q.PushBack(pair{0, 0})
	for q.Len() > 0 {
		cur := q.Remove(q.Front()).(pair)
		i, j := cur.x, cur.y
		d := dist[i][j]
		if i == m-1 && j == n-1 {
			return d
		}
		c := rune(matrix[i][j])
		if v, ok := g[c]; ok {
			for _, p := range v {
				x, y := p.x, p.y
				if d < dist[x][y] {
					dist[x][y] = d
					// 零代价传送：更新距离并压入队头
					q.PushFront(pair{x, y})
				}
			}
			// 删除已使用的传送门字母，保证每个传送门只触发一次
			delete(g, c)
		}
		for idx := 0; idx < 4; idx++ {
			x, y := i+dirs[idx], j+dirs[idx+1]
			if 0 <= x && x < m && 0 <= y && y < n && matrix[x][y] != '#' && d+1 < dist[x][y] {
				dist[x][y] = d + 1
				// 四方向普通移动代价为 1，压入队尾
				q.PushBack(pair{x, y})
			}
		}
	}
	return -1
}
