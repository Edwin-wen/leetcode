// ============================================================================
// 587. 安装栅栏 - 方法一：Andrew 单调链凸包算法
//
// 【题目描述】
// 给定一个数组 trees，其中 trees[i] = [x_i, y_i] 表示树在花园中的位置。
//
// 你被要求用最短长度的绳子把整个花园围起来，因为绳子很贵。只有把 所有的树都围起来，花园才围得很好。
//
// 返回恰好位于围栏周边的树木的坐标。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: points = [[1,1],[2,2],[2,0],[2,4],[3,3],[4,2]]
// 输出: [[1,1],[2,0],[3,3],[2,4],[4,2]]
//
// 示例 2:
//
// [图示见题面]
//
// 输入: points = [[1,2],[2,2],[4,2]]
// 输出: [[4,2],[2,2],[1,2]]
//
// 注意:
//
// - 1 <= points.length <= 3000
//
// - points[i].length == 2
//
// - 0 <= x_i, y_i <= 100
//
// -
//
// 所有给定的点都是 唯一 的。
//
// 【算法思路】
// 将所有坐标按 x 升序、x 相同时按 y 升序排列。先从左到右扫描构造下凸壳，再从右到左扫描构造上凸壳。
// 由于栅栏边上的共线点也必须保留，仅当叉积 cross(栈顶, 次栈顶, 新点) < 0（发生右拐）时才弹出栈顶；并用 vis 避免重复选取下凸壳顶点。
//
// 【图示推演】
//   排序后起点 P0 必在凸包上，先正向扫下凸壳:
//     stack 压入点时若新拐向 < 0 则退栈并清除 vis
//   再逆向扫上凸壳 (跳过已用点, 起点 P0 未被 vis 标记故最终回到 P0):
//     最后剔除栈尾重复的起点 P0 即得完整凸包顶点集
//
// 【复杂度分析】
// 时间复杂度 O(n log n)（排序主导，扫描为 O(n)），空间复杂度 O(n)。
// ============================================================================

func outerTrees(trees [][]int) [][]int {
	n := len(trees)
	if n < 4 {
		return trees
	}
	// 按横坐标优先、纵坐标其次升序排序
	sort.Slice(trees, func(i, j int) bool {
		if trees[i][0] == trees[j][0] {
			return trees[i][1] < trees[j][1]
		}
		return trees[i][0] < trees[j][0]
	})
	cross := func(i, j, k int) int {
		a, b, c := trees[i], trees[j], trees[k]
		return (b[0]-a[0])*(c[1]-b[1]) - (b[1]-a[1])*(c[0]-b[0])
	}
	vis := make([]bool, n)
	stk := []int{0}
	for i := 1; i < n; i++ {
		// 从左往右构建下凸壳，出现顺时针右转时弹出栈顶
		for len(stk) > 1 && cross(stk[len(stk)-1], stk[len(stk)-2], i) < 0 {
			vis[stk[len(stk)-1]] = false
			stk = stk[:len(stk)-1]
		}
		vis[i] = true
		stk = append(stk, i)
	}
	m := len(stk)
	for i := n - 1; i >= 0; i-- {
		if vis[i] {
			continue
		}
		// 从右往左构建上凸壳，跳过下凸壳已选顶点后合并去尾
		for len(stk) > m && cross(stk[len(stk)-1], stk[len(stk)-2], i) < 0 {
			stk = stk[:len(stk)-1]
		}
		stk = append(stk, i)
	}
	var ans [][]int
	for i := 0; i < len(stk)-1; i++ {
		ans = append(ans, trees[stk[i]])
	}
	return ans
}