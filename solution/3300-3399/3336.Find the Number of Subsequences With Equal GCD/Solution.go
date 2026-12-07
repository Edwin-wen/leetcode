// ============================================================================
// 3336. 最大公约数相等的子序列数量 - 方法一：记忆化搜索
// 【算法思路】
// 设计 dfs(i, j, k) 表示考虑前 i+1 个元素，当前第一段子序列 GCD 为 j、第二段子序列 GCD 为 k 的合法方案数（约定空序列 GCD 为 0，且 gcd(x, 0) = x）。
// 对于当前元素 nums[i]，有三种互斥选择：不选、放入第一段（更新 j 为 gcd(nums[i], j)）、放入第二段（更新 k 为 gcd(nums[i], k)）。
// 边界条件为 i < 0 时判断 j == k 是否成立；最终结果需减去两段均为空的 1 种方案并对 10^9 + 7 取模。
// 【图示推演】
// 示例：nums = [10, 20, 30]
// 状态 (j, k) 从 (0, 0) 出发，每个元素可不选 / 入 seq1 / 入 seq2
// 由于 gcd(10,20)=gcd(10,30)=gcd(20,30)=10，最终两段 GCD 相等且非空的配对：
//   seq1=[10], seq2=[20,30] -> GCD 均为 10
//   seq1=[20,30], seq2=[10] -> GCD 均为 10，共 2 对
// 【复杂度分析】
// 时间复杂度：O(n * m^2 * log m)，其中 n 为数组长度，m = max(nums)。
// 空间复杂度：O(n * m^2)，三维记忆化数组 f 的空间开销。
// ============================================================================

func subsequencePairCount(nums []int) int {
	const mod = 1_000_000_007
	n := len(nums)
	m := slices.Max(nums)
	f := make([][][]int, n)
	for i := range f {
		f[i] = make([][]int, m+1)
		for j := range f[i] {
			f[i][j] = make([]int, m+1)
			for k := range f[i][j] {
				f[i][j][k] = -1
			}
		}
	}
	var gcd func(int, int) int
	gcd = func(a, b int) int {
		if b == 0 {
			return a
		}
		return gcd(b, a%b)
	}
	var dfs func(i, j, k int) int
	dfs = func(i, j, k int) int {
		if i < 0 {
			// 所有元素处理完毕，仅当两段子序列 GCD 相等时返回 1
			if j == k {
				return 1
			}
			return 0
		}
		res := &f[i][j][k]
		if *res < 0 {
			x := nums[i]
			// 累加不选、放入第一段、放入第二段三种选择的方案数
			*res = ((dfs(i-1, j, k)+
				dfs(i-1, gcd(x, j), k))%mod +
				dfs(i-1, j, gcd(x, k))) % mod
		}
		return *res
	}
	// 减去两段子序列均为空的 1 种情况并取模
	return (dfs(n-1, 0, 0) - 1 + mod) % mod
}
