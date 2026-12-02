// ============================================================================
// 1182. 与目标颜色间的最短距离 - 方法一：预处理左右最近位置
// 【算法思路】
// 颜色只有 1、2、3 三种。从右向左扫描预处理 right[i][c]，表示下标 i 及右侧最近的颜色 c 的下标（无则为 +∞）；从左向右扫描预处理 left[i+1][c]，表示下标 i 及左侧最近的颜色 c 的下标（无则为 -∞）。
// 对每次查询 (i, c)，O(1) 计算两侧距离较小值 d = min(i - left[i+1][c-1], right[i][c-1] - i)，若 d > n 说明该颜色不存在，返回 -1。
// 【图示推演】
// 以 colors = [1, 1, 2, 1, 3, 2, 2, 3, 3], query = [1, 3] 为例：
//   下标 1 左侧无颜色 3 -> left[2][2] = -∞
//   下标 1 右侧最近颜色 3 在下标 4 -> right[1][2] = 4
//   最短距离 d = min(1 - (-∞), 4 - 1) = 3 ≤ n -> 返回 3。
// 【复杂度分析】
// 时间复杂度：O(n + q)，n 为颜色数组长度，q 为查询数；空间复杂度：O(n)。
// ============================================================================

func shortestDistanceColor(colors []int, queries [][]int) (ans []int) {
	n := len(colors)
	const inf = 1 << 30
	right := make([][3]int, n+1)
	left := make([][3]int, n+1)
	right[n] = [3]int{inf, inf, inf}
	left[0] = [3]int{-inf, -inf, -inf}
	for i := n - 1; i >= 0; i-- {
		for j := 0; j < 3; j++ {
			right[i][j] = right[i+1][j]
		}
		// 从右向左预处理右侧最近各颜色的下标
		right[i][colors[i]-1] = i
	}
	for i := 1; i <= n; i++ {
		for j := 0; j < 3; j++ {
			left[i][j] = left[i-1][j]
		}
		// 从左向右预处理左侧最近各颜色的下标
		left[i][colors[i-1]-1] = i - 1
	}
	for _, q := range queries {
		i, c := q[0], q[1]-1
		// 取左右最近距离的最小值，大于 n 说明颜色不存在
		d := min(i-left[i+1][c], right[i][c]-i)
		if d > n {
			d = -1
		}
		ans = append(ans, d)
	}
	return
}