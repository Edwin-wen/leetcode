// ============================================================================
// 3539. 魔法序列的数组乘积之和 - 方法一：组合数学 + 记忆化搜索
// 【算法思路】
// 序列长度为 m，按 nums 的下标 i 从低位到高位依次决定下标 i 在序列中出现的次数 t (0 <= t <= j)。
// 定义 dfs(i, j, k, st) 表示当前处理到 nums[i]、还需分配 j 个序列位置、还需 k 个二进制置位、来自低位的进位为 st 时的乘积总和。
// 若下标 i 出现 t 次，从剩余 j 个位置中选 t 个的方案数为 C(j, t)，乘积贡献为 nums[i]^t；当前二进制位总和为 nt = t + st，产生置位 nt & 1，向下一位进位 nt >> 1。预处理阶乘与逆元以 O(1) 计算组合数。
// 【图示推演】
// 以 m = 2, k = 1, nums = [2, 3] 为例，调用 dfs(0, 2, 1, 0)：
// 1. i=0 选 t=2 次：C(2,2)*2^2 = 4，nt = 2+0 = 2 -> 当前位 0，进位 st=1，进入 dfs(1, 0, 1, 1)
// 2. i=1 选 t=0 次：nt = 0+1 = 1 -> 当前位 1，剩余 k=0，进位 st=0，进入 dfs(2, 0, 0, 0) 返回 1
// 3. 该分支贡献 4 * 1 = 4（对应序列 [0, 0]，2^0+2^0=2 有 1 个置位）
// 【复杂度分析】
// 时间复杂度：O(n * m^3 * k)，状态数 O(n * m^2 * k)，每个状态枚举 t 需要 O(m)。
// 空间复杂度：O(n * m^2 * k)，四维记忆化数组占用空间。
// ============================================================================

const N = 31
const MOD = 1_000_000_007

var f [N]int64
var g [N]int64

// 包初始化时预处理阶乘及其模逆元，支持 O(1) 组合数查询
func init() {
	f[0], g[0] = 1, 1
	for i := 1; i < N; i++ {
		f[i] = f[i-1] * int64(i) % MOD
		g[i] = qpow(f[i], MOD-2)
	}
}

func qpow(a, k int64) int64 {
	res := int64(1)
	for k > 0 {
		if k&1 == 1 {
			res = res * a % MOD
		}
		a = a * a % MOD
		k >>= 1
	}
	return res
}

func comb(m, n int) int64 {
	if n < 0 || n > m {
		return 0
	}
	return f[m] * g[n] % MOD * g[m-n] % MOD
}

func magicalSum(m int, k int, nums []int) int {
	n := len(nums)
	dp := make([][][][]int64, n+1)
	for i := 0; i <= n; i++ {
		dp[i] = make([][][]int64, m+1)
		for j := 0; j <= m; j++ {
			dp[i][j] = make([][]int64, k+1)
			for l := 0; l <= k; l++ {
				dp[i][j][l] = make([]int64, N)
				for s := 0; s < N; s++ {
					dp[i][j][l][s] = -1
				}
			}
		}
	}

	var dfs func(i, j, k, st int) int64
	dfs = func(i, j, k, st int) int64 {
		if k < 0 || (i == n && j > 0) {
			return 0
		}
		// 遍历完 nums 后，将残余进位 st 的二进制置位计入 k 并判断是否合法
		if i == n {
			for st > 0 {
				k -= st & 1
				st >>= 1
			}
			if k == 0 {
				return 1
			}
			return 0
		}
		if dp[i][j][k][st] != -1 {
			return dp[i][j][k][st]
		}
		res := int64(0)
		for t := 0; t <= j; t++ {
			// 当前位总和 nt = t + st，nt & 1 决定当前位是否为 1，nt >> 1 进位到下一位
			nt := t + st
			nk := k - (nt & 1)
			p := qpow(int64(nums[i]), int64(t))
			// 乘上位置分配方案数 C(j, t) 与数值贡献 nums[i]^t
			tmp := comb(j, t) * p % MOD * dfs(i+1, j-t, nk, nt>>1) % MOD
			res = (res + tmp) % MOD
		}
		dp[i][j][k][st] = res
		return res
	}

	return int(dfs(0, m, k, 0))
}
