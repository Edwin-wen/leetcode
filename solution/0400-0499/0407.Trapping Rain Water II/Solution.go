// ============================================================================
// 407. 接雨水 II - 方法一：优先队列（小根堆）
//
// 【题目描述】
// 给你一个 m x n 的矩阵，其中的值均为非负整数，代表二维高度图每个单元的高度，请计算图中形状最多能接多少体积的雨水。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: heightMap = [[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]
// 输出: 4
// 解释: 下雨后，雨水将会被上图蓝色的方块中。总的接雨水量为1+2+1=4。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: heightMap = [[3,3,3,3,3],[3,2,2,2,3],[3,2,1,2,3],[3,2,2,2,3],[3,3,3,3,3]]
// 输出: 10
//
// 提示:
//
// - m == heightMap.length
//
// - n == heightMap[i].length
//
// - 1 <= m, n <= 200
//
// - 0 <= heightMap[i][j] <= 2 * 10^4
//
// 【算法思路】
// 二维矩阵中水会从最外圈边界流出，任意格子的最终蓄水高度由「所有通往边界路径上的最大高度的最小值」（木桶短板）决定。
// 将矩阵四条边界上的格子作为初始围栏加入小根堆并标记已访问；每次弹出当前堆中最低的围栏 (h, i, j) 向四周未访问邻居 (x, y) 扩展。
// 若邻居高度 heightMap[x][y] < h，则该格可积水 h - heightMap[x][y]，并将更新后的围栏高度 max(h, heightMap[x][y]) 入堆作为新边界。
//
// 【图示推演】
// 以 heightMap = [[3,3,3],[3,1,3],[3,3,3]] 为例：
//   边界高度全为 3 入堆，中心 (1,1) 高度为 1 未入堆。
//   弹出最低边界 (h=3) 访问邻居 (1,1)：
//     1 < 3 -> 积水 += 3 - 1 = 2
//     以新围栏高度 max(3, 1) = 3 入堆并标记已访问。
//   所有格子均访问完毕，总接水量 = 2。
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，每个单元格最多入堆、出堆各一次。
// 空间复杂度：O(mn)，访问数组 vis 与小根堆最多存储 mn 个元素。
//
// 【语言实现说明】
// Go 标准库无泛型优先队列，文件末尾通过结构体 tuple 与切片类型 hp 手动实现 container/heap.Interface 接口构造小根堆。
// ============================================================================

func trapRainWater(heightMap [][]int) (ans int) {
	m, n := len(heightMap), len(heightMap[0])
	pq := hp{}
	vis := make([][]bool, m)
	for i, row := range heightMap {
		vis[i] = make([]bool, n)
		for j, v := range row {
			// 将矩阵四条边界作为初始围栏入堆并标记已访问
			if i == 0 || i == m-1 || j == 0 || j == n-1 {
				heap.Push(&pq, tuple{v, i, j})
				vis[i][j] = true
			}
		}
	}
	dirs := []int{-1, 0, 1, 0, -1}
	for len(pq) > 0 {
		// 弹出当前最低围栏节点向四周扩展
		p := heap.Pop(&pq).(tuple)
		for k := 0; k < 4; k++ {
			x, y := p.i+dirs[k], p.j+dirs[k+1]
			if x >= 0 && x < m && y >= 0 && y < n && !vis[x][y] {
				// 邻居高度低于当前瓶颈 p.v 时累加接水量
				ans += max(0, p.v-heightMap[x][y])
				vis[x][y] = true
				// 以灌水后水位 max(p.v, heightMap[x][y]) 更新围栏并入堆
				heap.Push(&pq, tuple{max(p.v, heightMap[x][y]), x, y})
			}
		}
	}
	return
}

type tuple struct{ v, i, j int }
type hp []tuple

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].v < h[j].v }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(tuple)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }