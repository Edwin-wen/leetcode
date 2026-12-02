// ============================================================================
// 2464. 有效分割中的最少子数组数目 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i) 表示将子数组 nums[i..n-1] 合法分割所需的最少子数组数目。
// 枚举当前子数组的右端点 j (i <= j < n)，若 gcd(nums[i], nums[j]) > 1，则 [i, j] 构成合法段，可用 1 + dfs(j + 1) 更新答案。
// 使用记忆化数组 f[i] 缓存已计算的状态，若 dfs(0) 仍为无穷大则说明无解，返回 -1。
// 【图示推演】
// 示例: nums = [2, 6, 3, 4, 3], n = 5
// dfs(0): nums[0]=2
//   ├─ j=0: gcd(2,2)=2>1 -> 1 + dfs(1)
//   ├─ j=1: gcd(2,6)=2>1 -> 1 + dfs(2)
//   │   └─ dfs(2): nums[2]=3, j=4 时 gcd(3,3)=3>1 -> 1 + dfs(5) = 1
//   └─ j=3: gcd(2,4)=2>1 -> 1 + dfs(4) = 1 + 1 = 2
// 最终 dfs(0) = min(..., 1 + 1) = 2，对应分割 [2,6] | [3,4,3]。
// 【复杂度分析】
// 时间复杂度：O(n^2 * log M)，其中 n 为数组长度，M 为数组元素最大值，共 O(n^2) 次最大公约数计算。
// 空间复杂度：O(n)，记忆化数组及递归栈空间均为 O(n)。
// ============================================================================

func validSubarraySplit(nums []int) int {
	n := len(nums)
	f := make([]int, n)
	var dfs func(int) int
	const inf int = 0x3f3f3f3f
	dfs = func(i int) int {
		// 递归边界：已覆盖全部元素，返回 0 段
		if i >= n {
			return 0
		}
		// 命中记忆化缓存，直接返回
		if f[i] > 0 {
			return f[i]
		}
		ans := inf
		for j := i; j < n; j++ {
			// 判断区间 [i, j] 首尾是否不互质
			if gcd(nums[i], nums[j]) > 1 {
				// 累加当前 1 段并递归求解后缀 j+1
				ans = min(ans, 1+dfs(j+1))
			}
		}
		f[i] = ans
		return ans
	}
	ans := dfs(0)
	if ans < inf {
		return ans
	}
	return -1
}

func gcd(a, b int) int {
	if b == 0 {
		return a
	}
	return gcd(b, a%b)
}
