// ============================================================================
// 3472. 至多 K 次操作后的最长回文子序列 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i, j, k) 表示在区间 s[i..j] 内至多执行 k 次相邻字符替换操作后，能得到的最长回文子序列长度。
// 边界条件为 i > j 时返回 0，i == j 时单个字符本身构成长度为 1 的回文返回 1。
// 状态转移有三种选择：跳过左端点 s[i]、跳过右端点 s[j]，或花费环形字母距离 t = min(|s[i]-s[j]|, 26-|s[i]-s[j]|) 将两端配对（需满足 t <= k），长度加 2 并递归子区间。
// 【图示推演】
// 以 s = 「abced」, k = 2 为例（环形距离：a-d=3, b-c=1, b-e=3, c-e=2）：
//   dfs(0, 4, 2) [a..d]: 距离 3 > 2 无法配对
//     ├─ 跳过左端 -> dfs(1, 4, 2) [b..d]: 距离 2 <= 2，配对得 2 + dfs(2, 3, 0)
//     │              dfs(2, 3, 0) [c..e]: 距离 2 > 0，单字符返回 1 -> 总长 3
//     └─ 跳过右端 -> dfs(0, 3, 2) [a..e]: 距离 4 > 2 -> 跳过 a 后 dfs(1, 3, 2) [b..e] 等
//   最终最大回文子序列长度为 3（如 「ccc」）。
// 【复杂度分析】
// 时间复杂度：O(n^2 * k)，其中 n 为字符串 s 的长度，状态总数为 O(n^2 * k)，每个状态转移耗时 O(1)。
// 空间复杂度：O(n^2 * k)，用于存储三维记忆化数组及递归栈空间。
// ============================================================================

func longestPalindromicSubsequence(s string, k int) int {
	n := len(s)
	// 初始化三维记忆化切片 f，全部填充 -1 表示未计算
	f := make([][][]int, n)
	for i := range f {
		f[i] = make([][]int, n)
		for j := range f[i] {
			f[i][j] = make([]int, k+1)
			for l := range f[i][j] {
				f[i][j][l] = -1
			}
		}
	}
	var dfs func(int, int, int) int
	dfs = func(i, j, k int) int {
		if i > j {
			return 0
		}
		if i == j {
			return 1
		}
		if f[i][j][k] != -1 {
			return f[i][j][k]
		}
		// 分别尝试跳过左端或右端字符，取较长回文子序列
		res := max(dfs(i+1, j, k), dfs(i, j-1, k))
		d := abs(int(s[i]) - int(s[j]))
		// 计算 s[i] 与 s[j] 在环形字母表上的最短变换代价 t
		t := min(d, 26-d)
		if t <= k {
			// 若剩余操作数 k >= t，则配对两端使长度加 2 并继续向内搜索
			res = max(res, 2+dfs(i+1, j-1, k-t))
		}
		f[i][j][k] = res
		return res
	}
	return dfs(0, n-1, k)
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}
