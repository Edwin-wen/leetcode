// ============================================================================
// 675. 为高尔夫比赛砍树 - 方法一：排序 + A* 最短路搜索
//
// 【题目描述】
// 你被请来给一个要举办高尔夫比赛的树林砍树。树林由一个 m x n 的矩阵表示， 在这个矩阵中：
//
// - 0 表示障碍，无法触碰
//
// - 1 表示地面，可以行走
//
// - 比 1 大的数 表示有树的单元格，可以行走，数值表示树的高度
//
// 每一步，你都可以向上、下、左、右四个方向之一移动一个单位，如果你站的地方有一棵树，那么你可以决定是否要砍倒它。
//
// 你需要按照树的高度从低向高砍掉所有的树，每砍过一颗树，该单元格的值变为 1（即变为地面）。
//
// 你将从 (0, 0) 点开始工作，返回你砍完所有树需要走的最小步数。 如果你无法砍完所有的树，返回 -1 。
//
// 可以保证的是，没有两棵树的高度是相同的，并且你至少需要砍倒一棵树。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：forest = [[1,2,3],[0,0,4],[7,6,5]]
// 输出：6
// 解释：沿着上面的路径，你可以用 6 步，按从最矮到最高的顺序砍掉这些树。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：forest = [[1,2,3],[0,0,0],[7,6,5]]
// 输出：-1
// 解释：由于中间一行被障碍阻塞，无法访问最下面一行中的树。
//
// 示例 3：
//
// 输入：forest = [[2,3,4],[0,0,5],[8,7,6]]
// 输出：6
// 解释：可以按与示例 1 相同的路径来砍掉所有的树。
// (0,0) 位置的树，可以直接砍去，不用算步数。
//
// 提示：
//
// - m == forest.length
//
// - n == forest[i].length
//
// - 1
//
// - 0
//
// 【算法思路】
// 题目要求从 (0, 0) 出发，必须严格按照树高从低到高的顺序砍完所有高度 > 1 的树，且每棵树高度互不相同。因此可以先把所有树收集起来按高度升序排列，总最少步数就等于依次从起点走到第 1 棵树、第 1 棵树走到第 2 棵树……直到最后一棵树的最短路径长度之和；若任意两棵树之间不可达，直接返回 -1。
// 求网格上两点 (start -> end) 的最短步数时，采用 A* 启发式搜索加速：用小根堆代替普通队列，堆中存储优先级 prio = 已走步数 dist + 启发函数 f(state, end)，其中 f 为当前格到目标格的曼哈顿距离 |r1 - r2| + |c1 - c2|。
// 由于曼哈顿距离永远不超过网格上的真实最短步数（满足可采纳性），当目标点 end 首次从堆顶弹出时，即可保证此时 dist[end] 为最短步数。
//
// 【图示推演】
// 示例：forest = [[1, 2, 3], [0, 0, 4], [7, 6, 5]]
// 按树高排序目标点：(0,1)[2] -> (0,2)[3] -> (1,2)[4] -> (2,2)[5] -> (2,1)[6] -> (2,0)[7]
// 依次累加每段最短步数：
// (0,0)->(0,1): 1步 | (0,1)->(0,2): 1步 | (0,2)->(1,2): 1步
// (1,2)->(2,2): 1步 | (2,2)->(2,1): 1步 | (2,1)->(2,0): 1步 -> 总计 6 步
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n^2 * log(mn))（最坏情况），共有至多 mn 棵树，每次 A* 搜索最多遍历 mn 个格子并进行堆操作；若用普通 BFS（如 Rust 实现）则为 O(m^2 * n^2)。
// - 空间复杂度：O(m * n)，用于存储距离表、树列表及搜索队列。
// ============================================================================

var dirs = [][]int{{-1, 0}, {1, 0}, {0, -1}, {0, 1}}

type tree struct {
	height int
	pos    int
}

func cutOffTree(forest [][]int) int {
	row, col := len(forest), len(forest[0])
	// 曼哈顿距离作为 A* 算法的启发式估价函数
	f := func(a, b int) int {
		return abs(a/col-b/col) + abs(a%col-b%col)
	}
	bfs := func(start, end int) int {
		q := hp{{f(start, end), start}}
		heap.Init(&q)
		dist := map[int]int{start: 0}
		for q.Len() > 0 {
			// 当终点从优先队列首次弹出时立即返回最短步数
			state := heap.Pop(&q).(pair).pos
			if state == end {
				return dist[state]
			}
			step := dist[state]
			for k := 0; k < 4; k++ {
				x, y := state/col+dirs[k][0], state%col+dirs[k][1]
				if x >= 0 && x < row && y >= 0 && y < col && forest[x][y] != 0 {
					nxt := x*col + y
					if d, ok := dist[nxt]; !ok || d > step+1 {
						dist[nxt] = step + 1
						// 新状态优先级为「已走距离 + 曼哈顿估价距离」
						heap.Push(&q, pair{dist[nxt] + f(nxt, end), nxt})
					}
				}
			}
		}
		return -1
	}

	var trees []tree
	for i := 0; i < row; i++ {
		for j := 0; j < col; j++ {
			if forest[i][j] > 1 {
				trees = append(trees, tree{forest[i][j], i*col + j})
			}
		}
	}
	// 将所有树按高度由低到高排序，确定砍树访问顺序
	sort.Slice(trees, func(i, j int) bool {
		return trees[i].height < trees[j].height
	})

	ans, start := 0, 0
	for _, t := range trees {
		step := bfs(start, t.pos)
		if step == -1 {
			return -1
		}
		ans += step
		start = t.pos
	}
	return ans
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}

type pair struct{ prio, pos int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].prio < h[j].prio }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }
