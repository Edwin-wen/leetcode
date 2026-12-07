// ============================================================================
// 3669. K 因数分解 - 方法一：预处理因数 + DFS
// 【算法思路】
// 由于 n <= 10^5 且 k <= 5，先用倍数法预处理 1..10^5 内每个数的所有正因数列表 g[x]。
// 设计递归函数 dfs(i, x, mi, mx) 表示当前还需再拆出 i + 1 个因数（已放入 path 的最小值为 mi、最大值为 mx）、剩余乘积为 x：当 i == 0 时将最后的 x 放入 path[0] 并用 max(mx, x) - min(mi, x) 更新最小极差与最优方案；否则枚举 x 的每个因数 y 写入 path[i] 并递归 dfs(i - 1, x / y, min(mi, y), max(mx, y))。
// 【图示推演】
// 示例 n = 44, k = 3：
//   g[44] = [1, 2, 4, 11, 22, 44]
//   分支 y=2 -> x=22 -> 分支 y=2 -> 剩余 x=11 -> 方案 [11, 2, 2], 极差 11-2 = 9
//   遍历所有因数组合后保留极差最小的方案 [2, 2, 11]
// 【复杂度分析】
// 时间复杂度：O(M log M + d(n)^(k-1))，其中 M = 10^5 为预处理上界、d(n) 为 n 的因数个数；空间复杂度：O(M log M)。
// ============================================================================

const MX = 100001

var g [][]int

func init() {
	g = make([][]int, MX)
	for i := 1; i < MX; i++ {
		for j := i; j < MX; j += i {
			// 倍数法预处理 10^5 以内每个数的所有正因数列表
			g[j] = append(g[j], i)
		}
	}
}

var (
	cur  int
	ans  []int
	path []int
)

func minDifference(n int, k int) []int {
	cur = math.MaxInt32
	ans = nil
	path = make([]int, k)
	dfs(k-1, n, math.MaxInt32, 0)
	return ans
}

func dfs(i, x, mi, mx int) {
	if i == 0 {
		// 到达最后一个因数，计算当前分解方案的极差并更新最优解
		d := max(mx, x) - min(mi, x)
		if d < cur {
			cur = d
			path[i] = x
			ans = slices.Clone(path)
		}
		return
	}
	for _, y := range g[x] {
		path[i] = y
		// 枚举剩余值 x 的正因数 y，更新最值并递归分解 x / y
		dfs(i-1, x/y, min(mi, y), max(mx, y))
	}
}
