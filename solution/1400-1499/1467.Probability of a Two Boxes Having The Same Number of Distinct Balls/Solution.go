// ============================================================================
// 1467. 两个盒子中球的颜色数相同的概率 - 方法一：记忆化搜索 + 组合数学
// 【算法思路】
// 将 2n 个球均分到两个盒子共有 C(2n, n) 种等概率分法。按颜色依次枚举放入第一个盒子的球数 x，则该颜色的组合贡献为 C(balls[i], x)。
// 定义 dfs(i, j, diff) 为处理到第 i 种颜色、第一盒还需放 j 个球、两盒颜色种数差为 diff 时的合法方案数；全放第一盒 diff+1，全放第二盒 diff-1，两边都有则 diff 不变，最后除以 C(2n, n)。
// 【图示推演】
// balls = [1, 1], n = 1, 总方案 C(2, 1) = 2
// 颜色 0(1个): 放第一盒(x=1, y=+1) -> dfs(1, 0, +1)*C(1,1); 放第二盒(x=0, y=-1) -> dfs(1, 1, -1)*C(1,0)
// 颜色 1(1个): 分别补齐另一盒使 j=0 且 diff=0，各贡献 1 种方案
// 合法方案共 2 种，概率 = 2 / 2 = 1.0
// 【复杂度分析】
// 时间复杂度：O(n * k^2 * max(balls))，空间复杂度：O(n * k^2)，其中 k 为颜色种数。
// ============================================================================

func getProbability(balls []int) float64 {
	n, mx := 0, 0
	for _, x := range balls {
		n += x
		mx = max(mx, x)
	}
	n >>= 1
	m := max(mx, n<<1)
	c := make([][]int, m+1)
	for i := range c {
		c[i] = make([]int, m+1)
	}
	for i := 0; i <= m; i++ {
		c[i][0] = 1
		for j := 1; j <= i; j++ {
			// 通过递推预处理组合数矩阵
			c[i][j] = c[i-1][j-1] + c[i-1][j]
		}
	}
	k := len(balls)
	f := make([][][]int, k)
	for i := range f {
		f[i] = make([][]int, n+1)
		for j := range f[i] {
			f[i][j] = make([]int, k<<1|1)
			for h := range f[i][j] {
				f[i][j][h] = -1
			}
		}
	}
	var dfs func(int, int, int) int
	dfs = func(i, j, diff int) int {
		if i >= k {
			// 使用偏移量 k 表示 diff=0，所有球放完且两盒均分、颜色数相等时返回 1
			if j == 0 && diff == k {
				return 1
			}
			return 0
		}
		if j < 0 {
			return 0
		}
		if f[i][j][diff] != -1 {
			return f[i][j][diff]
		}
		ans := 0
		for x := 0; x <= balls[i]; x++ {
			y := 1
			if x != balls[i] {
				if x == 0 {
					y = -1
				} else {
					y = 0
				}
			}
			// 递归累加子状态方案数并乘以组合数 C(balls[i], x)
			ans += dfs(i+1, j-x, diff+y) * c[balls[i]][x]
		}
		f[i][j][diff] = ans
		return ans
	}
	return float64(dfs(0, n, k)) / float64(c[n<<1][n])
}