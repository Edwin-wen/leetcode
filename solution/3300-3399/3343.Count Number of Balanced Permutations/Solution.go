// ============================================================================
// 3343. 统计平衡排列的数目 - 方法一：记忆化搜索 + 组合数学
// 【算法思路】
// 统计 0~9 每个数字的出现次数 cnt[i] 与数字总和 s；若 s 为奇数则不可能平衡，直接返回 0。
// 按数字种类 i = 0..9 依次决定分配给奇数位和偶数位的个数，用组合数消除相同数字的重复排列：设 dfs(i, j, a, b) 表示从数字 i 开始填、奇数位还需和 j、奇数位还剩 a 个空位、偶数位还剩 b 个空位时的平衡排列数。
// 枚举数字 i 分给奇数位的个数 l，则分给偶数位 r = cnt[i] - l；在 0 <= r <= b 且 l*i <= j 时，将 C(a, l) * C(b, r) * dfs(i+1, j-l*i, a-l, b-r) 累加到答案中。
// 【图示推演】
// 示例：num = 「123」 -> n = 3, s = 6 (目标和 s/2 = 3), 奇数位 a=1, 偶数位 b=2
// 数字 1,2,3 各 1 个：要使奇数位 1 个数字之和为 3，只能把数字 3 分给奇数位(l=1, r=0)
// 数字 1(l=0,r=1)：C(1,0)*C(2,1)=2；数字 2(l=0,r=1)：C(1,0)*C(1,1)=1；数字 3(l=1,r=0)：C(1,1)*C(0,0)=1
// 总方案数：2 * 1 * 1 = 2（即 「132」 和 「231」）
// 【复杂度分析】
// 时间复杂度：O(|Sigma| * n^2 * (n + |Sigma|))，其中 |Sigma| = 10 为数字种类数。
// 空间复杂度：O(|Sigma|^2 * n^2)，四维记忆化表与组合数预处理表的空间开销。
// ============================================================================

const (
	MX  = 80
	MOD = 1_000_000_007
)

var c [MX][MX]int

func init() {
	c[0][0] = 1
	for i := 1; i < MX; i++ {
		c[i][0] = 1
		for j := 1; j <= i; j++ {
			// 杨辉三角预处理组合数 C(i, j) mod MOD
			c[i][j] = (c[i-1][j] + c[i-1][j-1]) % MOD
		}
	}
}

func countBalancedPermutations(num string) int {
	var cnt [10]int
	s := 0
	for _, ch := range num {
		cnt[ch-'0']++
		s += int(ch - '0')
	}

	// 数字总和为奇数时无法平分，直接返回 0
	if s%2 != 0 {
		return 0
	}

	n := len(num)
	m := n/2 + 1
	f := make([][][][]int, 10)
	for i := range f {
		f[i] = make([][][]int, s/2+1)
		for j := range f[i] {
			f[i][j] = make([][]int, m)
			for k := range f[i][j] {
				f[i][j][k] = make([]int, m+1)
				for l := range f[i][j][k] {
					f[i][j][k][l] = -1
				}
			}
		}
	}

	var dfs func(i, j, a, b int) int
	dfs = func(i, j, a, b int) int {
		if i > 9 {
			// 所有数字分配完毕，检查剩余和与奇偶空位是否全为 0
			if j == 0 && a == 0 && b == 0 {
				return 1
			}
			return 0
		}
		if a == 0 && j > 0 {
			return 0
		}
		if f[i][j][a][b] != -1 {
			return f[i][j][a][b]
		}
		ans := 0
		for l := 0; l <= min(cnt[i], a); l++ {
			r := cnt[i] - l
			if r >= 0 && r <= b && l*i <= j {
				// 乘以组合数 C(a, l) * C(b, r) 消除同数字重复排列并递归
				t := c[a][l] * c[b][r] % MOD * dfs(i+1, j-l*i, a-l, b-r) % MOD
				ans = (ans + t) % MOD
			}
		}
		f[i][j][a][b] = ans
		return ans
	}

	// 从数字 0 开始，奇数位目标和 s/2，空位数 n/2 与 (n+1)/2
	return dfs(0, s/2, n/2, (n+1)/2)
}
