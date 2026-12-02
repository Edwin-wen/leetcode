// ============================================================================
// 2431. 最大限度地提高购买水果的口味 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j, k) 表示从第 i 个水果开始考虑，剩余预算 j 元、剩余 k 张优惠券时能获得的最大总口味，答案为 dfs(0, maxAmount, maxCoupons)。
// 对第 i 个水果有三种决策：不购买（转移到 dfs(i+1, j, k)）；预算足够时原价购买（转移到 dfs(i+1, j - price[i], k) + tastiness[i]）；有券且预算足够半价时用券购买（转移到 dfs(i+1, j - floor(price[i]/2), k - 1) + tastiness[i]）。
// 取三者最大值并记忆化存储状态 (i, j, k)，避免重叠子问题重复计算。
//
// 【图示推演】
// 示例：price = [10, 20, 20], tastiness = [5, 8, 8], maxAmount = 20, maxCoupons = 1
// dfs(0, 20, 1):
//   ├─ 不买0 -> dfs(1, 20, 1)
//   ├─ 全价买0(花10, 得5) -> 5 + dfs(1, 10, 1)
//   │    └─ 用券买1(花10, 得8) -> 5 + 8 + dfs(2, 0, 0) = 13
//   └─ 用券买0(花5, 得5)  -> 5 + dfs(1, 15, 0) = 5
// 最大总口味为 13
//
// 【复杂度分析】
// - 时间复杂度：O(n * maxAmount * maxCoupons)，每个状态仅计算一次，转移耗时 O(1)。
// - 空间复杂度：O(n * maxAmount * maxCoupons)，用于记忆化表与递归栈。
// ============================================================================

func maxTastiness(price []int, tastiness []int, maxAmount int, maxCoupons int) int {
	n := len(price)
	f := make([][][]int, n+1)
	for i := range f {
		f[i] = make([][]int, maxAmount+1)
		for j := range f[i] {
			f[i][j] = make([]int, maxCoupons+1)
		}
	}
	var dfs func(i, j, k int) int
	dfs = func(i, j, k int) int {
		if i == n {
			return 0
		}
		if f[i][j][k] != 0 {
			return f[i][j][k]
		}
		// 决策1：不购买第 i 个水果
		ans := dfs(i+1, j, k)
		if j >= price[i] {
			// 决策2：原价购买第 i 个水果并累加口味
			ans = max(ans, dfs(i+1, j-price[i], k)+tastiness[i])
		}
		if j >= price[i]/2 && k > 0 {
			// 决策3：消耗一张优惠券半价购买第 i 个水果
			ans = max(ans, dfs(i+1, j-price[i]/2, k-1)+tastiness[i])
		}
		f[i][j][k] = ans
		return ans
	}
	return dfs(0, maxAmount, maxCoupons)
}