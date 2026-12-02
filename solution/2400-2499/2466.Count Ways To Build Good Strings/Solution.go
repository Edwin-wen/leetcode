// ============================================================================
// 2466. 统计构造好字符串的方案数 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i) 表示当前已构造出长度为 i 的字符串时，继续追加字符所能形成的好字符串总数。
// 若 i > high 则越界返回 0；若 low <= i <= high，当前串本身合法先计 1，再分别向 i + zero 和 i + one 递归并累加结果。
// 使用记忆化数组缓存每个长度 i 的结果，每步对 10^9 + 7 取模，答案为 dfs(0)。
// 【图示推演】
// 示例: low = 2, high = 3, zero = 1, one = 2
// dfs(0) -> dfs(1) + dfs(2)
//   ├─ dfs(1) -> dfs(2) + dfs(3)
//   │   ├─ dfs(2): 合法(+1) + dfs(3) + dfs(4)=0 -> 1 + 1 = 2
//   │   └─ dfs(3): 合法(+1) + dfs(4)=0 + dfs(5)=0 -> 1
//   └─ dfs(2) = 2 (命中缓存)
// 最终 dfs(0) = (2 + 1) + 2 = 5。
// 【复杂度分析】
// 时间复杂度：O(high)，每个长度状态 [0, high] 最多计算一次。
// 空间复杂度：O(high)，记忆化数组与递归调用栈空间均为 O(high)。
// ============================================================================

func countGoodStrings(low int, high int, zero int, one int) int {
	f := make([]int, high+1)
	for i := range f {
		f[i] = -1
	}
	const mod int = 1e9 + 7
	var dfs func(i int) int
	dfs = func(i int) int {
		// 当前长度超过 high，返回 0
		if i > high {
			return 0
		}
		// 已计算过的状态直接复用缓存
		if f[i] != -1 {
			return f[i]
		}
		ans := 0
		// 长度落在合法区间内，当前串本身算 1 种
		if i >= low && i <= high {
			ans++
		}
		// 累加追加 zero 个 0 与 one 个 1 的方案数
		ans += dfs(i+zero) + dfs(i+one)
		ans %= mod
		f[i] = ans
		return ans
	}
	return dfs(0)
}
