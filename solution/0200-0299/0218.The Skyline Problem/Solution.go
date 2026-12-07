// ============================================================================
// 218. 天际线问题 - 方法一：扫描线 + 大根堆（优先队列）
//
// 【题目描述】
// 城市的 天际线 是从远处观看该城市中所有建筑物形成的轮廓的外部轮廓。给你所有建筑物的位置和高度，请返回 由这些建筑物形成的 天际线 。
//
// 每个建筑物的几何信息由数组 buildings 表示，其中三元组 buildings[i] = [lefti, righti, heighti] 表示：
//
// - left_i 是第 i 座建筑物左边缘的 x 坐标。
//
// - right_i 是第 i 座建筑物右边缘的 x 坐标。
//
// - height_i 是第 i 座建筑物的高度。
//
// 你可以假设所有的建筑都是完美的长方形，在高度为 0 的绝对平坦的表面上。
//
// 天际线 应该表示为由 “关键点” 组成的列表，格式 [[x_1,y_1],[x_2,y_2],...] ，并按 x 坐标 进行 排序 。关键点是水平线段的左端点。列表中最后一个点是最右侧建筑物的终点，y 坐标始终为 0 ，仅用于标记天际线的终点。此外，任何两个相邻建筑物之间的地面都应被视为天际线轮廓的一部分。
//
// 注意：输出天际线中不得有连续的相同高度的水平线。例如 [...[2 3], [4 5], [7 5], [11 5], [12 7]...] 是不正确的答案；三条高度为 5 的线应该在最终输出中合并为一个：[...[2 3], [4 5], [12 7], ...]
//
// 示例 1：
//
// [图示见题面]
//
// 输入：buildings = [[2,9,10],[3,7,15],[5,12,12],[15,20,10],[19,24,8]]
// 输出：[[2,10],[3,15],[7,12],[12,0],[15,10],[20,8],[24,0]]
// 解释：
// 图 A 显示输入的所有建筑物的位置和高度，
// 图 B 显示由这些建筑物形成的天际线。图 B 中的红点表示输出列表中的关键点。
//
// 示例 2：
//
// 输入：buildings = [[0,2,3],[2,5,3]]
// 输出：[[0,3],[5,0]]
//
// 提示：
//
// - 1 <= buildings.length <= 10^4
//
// - 0 <= left_i < right_i <= 2^31 - 1
//
// - 1 <= height_i <= 2^31 - 1
//
// - buildings 按 left_i 非递减排序
//
// 【算法思路】
// 天际线高度只会出现在建筑物的左边界或右边界横坐标处。收集所有建筑物的左右边界放入数组 lines 并升序排序，作为扫描线事件。
// 由于 buildings 默认已按左边界升序排列，维护单调指针 city：当扫描到位置 line 时，将左边界 <= line 的建筑加入大根堆（保存高度与右边界）。
// 先弹出堆顶所有右边界 <= line 的过期建筑（右侧开区间不包含 right），此时堆顶高度（堆空则为 0）即为该处的天际线高度；若与前一个关键点高度不同则输出。
//
// 【图示推演】
// 例：buildings = [[2,9,10], [3,7,15], [5,12,12]]
//   边界事件：[2, 3, 5, 7, 9, 12]
//   line=2:  入(10,9) -> 最高 10 -> 输出 [2,10]
//   line=3:  入(15,7) -> 最高 15 -> 输出 [3,15]
//   line=5:  入(12,12) -> 最高仍 15 (与上一点同高，合并跳过)
//   line=7:  (15,7) 过期弹出 -> 堆顶 (12,12) -> 输出 [7,12]
//   line=9:  最高仍 12 (跳过)；line=12: 全弹出 -> 最高 0 -> 输出 [12,0]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序边界点及每座建筑至多入堆出堆一次。
// 空间复杂度：O(n)，存储边界线数组和优先队列。
// ============================================================================

type Matrix struct{ left, right, height int }
type Queue []Matrix

func (q Queue) Len() int           { return len(q) }
func (q Queue) Top() Matrix        { return q[0] }
func (q Queue) Swap(i, j int)      { q[i], q[j] = q[j], q[i] }
func (q Queue) Less(i, j int) bool { return q[i].height > q[j].height }
func (q *Queue) Push(x any)        { *q = append(*q, x.(Matrix)) }
func (q *Queue) Pop() any {
	old, x := *q, (*q)[len(*q)-1]
	*q = old[:len(old)-1]
	return x
}

func getSkyline(buildings [][]int) [][]int {
	skys, lines, pq := make([][]int, 0), make([]int, 0), &Queue{}
	heap.Init(pq)
	for _, v := range buildings {
		lines = append(lines, v[0], v[1])
	}
	sort.Ints(lines)
	city, n := 0, len(buildings)
	for _, line := range lines {
		// 把左边界不超过 line 且尚未结束的建筑压入大根堆
		for ; city < n && buildings[city][0] <= line && buildings[city][1] > line; city++ {
			v := Matrix{left: buildings[city][0], right: buildings[city][1], height: buildings[city][2]}
			heap.Push(pq, v)
		}
		// 清理堆顶已过期（right <= line）的建筑，保证当前堆顶真实覆盖 line
		for pq.Len() > 0 && pq.Top().right <= line {
			heap.Pop(pq)
		}
		high := 0
		if pq.Len() != 0 {
			high = pq.Top().height
		}
		// 相邻两个关键点高度相同时不重复输出，实现水平线合并
		if len(skys) > 0 && skys[len(skys)-1][1] == high {
			continue
		}
		skys = append(skys, []int{line, high})
	}
	return skys
}
