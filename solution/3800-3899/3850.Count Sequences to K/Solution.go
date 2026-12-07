// ============================================================================
// 3850. 统计结果等于 K 的序列数目 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i, p, q) 表示处理到下标 i、当前有理数为既约分数 p/q 时，后续能使最终结果等于 k 的方案数。
// 每个位置枚举「不变、乘以 nums[i]、除以 nums[i]」三种分支，乘除后立即用 gcd 约分防止分子分母膨胀；用记忆化缓存避免重复子问题。
// 【图示推演】
// 以 nums = [2, 3, 2], k = 6 为例，从 dfs(0, 1, 1) 出发：
//   i=0(x=2): 乘->(2,1) ╱ 不变->(1,1) ╱ 除->(1,2)
//   分支 (2,1) -> i=1 乘 3 -> (6,1) -> i=2 不变 -> (6,1) == 6/1 (计 1)
//   分支 (1,1) -> i=1 乘 3 -> (3,1) -> i=2 乘 2 -> (6,1) == 6/1 (计 1)
//   其余分支终点均不为 6/1，总方案数 = 2
// 【复杂度分析】
// 时间复杂度：O(n^4 + log k)；空间复杂度：O(n^4)，其中 n 为数组长度。
// ============================================================================

func countSequences(nums []int, k int64) int {
	n := len(nums)
	type state struct {
		i int
		p int64
		q int64
	}
	f := make(map[state]int)

	var gcd func(int64, int64) int64
	gcd = func(a, b int64) int64 {
		for b != 0 {
			a, b = b, a%b
		}
		return a
	}

	var dfs func(int, int64, int64) int
	dfs = func(i int, p int64, q int64) int {
		// 递归边界：所有元素处理完，判断 p/q 是否等于 k/1
		if i == n {
			if p == k && q == 1 {
				return 1
			}
			return 0
		}

		key := state{i, p, q}
		// 命中记忆化缓存则直接返回
		if v, ok := f[key]; ok {
			return v
		}

		// 分支 1：保持当前值不变
		res := dfs(i+1, p, q)

		x := int64(nums[i])

		// 分支 2：乘以 x 后约分
		g1 := gcd(p*x, q)
		res += dfs(i+1, (p*x)/g1, q/g1)

		// 分支 3：除以 x 后约分
		g2 := gcd(p, q*x)
		res += dfs(i+1, p/g2, (q*x)/g2)

		f[key] = res
		return res
	}

	return dfs(0, 1, 1)
}
