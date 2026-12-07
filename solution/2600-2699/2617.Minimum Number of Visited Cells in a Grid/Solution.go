// ============================================================================
// 2617. 网格图中最少访问的格子数 - 方法一：优先队列
// 【算法思路】
// 记 dist[i][j] 为从 (0, 0) 到 (i, j) 的最少访问格子数，初始 dist[0][0] = 1，其余为 -1。
// 到达 (i, j) 只能来自同行左侧某个满足 grid[i][j'] + j' >= j 的格子，或同列上方某个满足 grid[i'][j] + i' >= i 的格子。
// 为每一行和每一列分别维护一个按 dist 排序的小根堆：按行列顺序遍历 (i, j) 时，先弹出堆顶已无法跳到当前位置的过期元素，
// 再用有效堆顶的 dist + 1 松弛 dist[i][j]；若 (i, j) 可达，则将其压入对应的行堆与列堆。
// 【图示推演】
// 按行优先顺序扫描格子 (i, j)：
//   1. 行小根堆 row[i] 弹出 grid[i][j'] + j' < j 的过期堆顶 -> 若非空用 top.dist + 1 更新 dist[i][j]
//   2. 列小根堆 col[j] 弹出 grid[i'][j] + i' < i 的过期堆顶 -> 若非空用 top.dist + 1 更新 dist[i][j]
//   3. 若 dist[i][j] != -1，将 (dist[i][j], j) 入 row[i]，(dist[i][j], i) 入 col[j]
// 【复杂度分析】
// 时间复杂度：O(m * n * log(m * n))，每个格子至多入行堆、列堆各一次并出堆各一次。
// 空间复杂度：O(m * n)，用于 dist 数组与行列优先队列。
// ============================================================================

func minimumVisitedCells(grid [][]int) int {
	m, n := len(grid), len(grid[0])
	dist := make([][]int, m)
	// 为每行每列初始化小根堆
	row := make([]hp, m)
	col := make([]hp, n)
	for i := range dist {
		dist[i] = make([]int, n)
		for j := range dist[i] {
			dist[i][j] = -1
		}
	}
	dist[0][0] = 1
	for i := 0; i < m; i++ {
		for j := 0; j < n; j++ {
			// 弹出同行中跳不到当前列 j 的过期元素并用堆顶松弛
			for len(row[i]) > 0 && grid[i][row[i][0].second]+row[i][0].second < j {
				heap.Pop(&row[i])
			}
			if len(row[i]) > 0 && (dist[i][j] == -1 || row[i][0].first+1 < dist[i][j]) {
				dist[i][j] = row[i][0].first + 1
			}
			// 弹出同列中跳不到当前行 i 的过期元素并用堆顶松弛
			for len(col[j]) > 0 && grid[col[j][0].second][j]+col[j][0].second < i {
				heap.Pop(&col[j])
			}
			if len(col[j]) > 0 && (dist[i][j] == -1 || col[j][0].first+1 < dist[i][j]) {
				dist[i][j] = col[j][0].first + 1
			}
			if dist[i][j] != -1 {
				heap.Push(&row[i], pair{dist[i][j], j})
				heap.Push(&col[j], pair{dist[i][j], i})
			}
		}
	}
	return dist[m-1][n-1]
}

type pair struct {
	first  int
	second int
}

type hp []pair

func (a hp) Len() int      { return len(a) }
func (a hp) Swap(i, j int) { a[i], a[j] = a[j], a[i] }
func (a hp) Less(i, j int) bool {
	return a[i].first < a[j].first || (a[i].first == a[j].first && a[i].second < a[j].second)
}
func (a *hp) Push(x any) { *a = append(*a, x.(pair)) }
func (a *hp) Pop() any   { l := len(*a); t := (*a)[l-1]; *a = (*a)[:l-1]; return t }