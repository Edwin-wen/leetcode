// ============================================================================
// 1569. 将子数组重新排列得到同一个二叉搜索树的方案数 - 方法一：组合计数 + 递归
// 【算法思路】
// 1. 同一棵 BST 的根节点必须是序列首元素 nums[0]，其余元素按小于、大于 nums[0] 分为左子树序列 left（长 m）和右子树序列 right（长 n）。
// 2. 只要左右子树各自内部保持能建出相同子树的顺序，两者的相对位置可以任意交错，共有 C(m+n, m) 种交错方式。
// 3. 因此递推式为 dfs(nums) = C(m+n, m) * dfs(left) * dfs(right) (mod 10^9+7)，预处理杨辉三角组合数表，最终结果减 1 去掉原序列本身。
// 【图示推演】
// 以 nums = [3, 4, 5, 1, 2] 为例：
//   根 = 3 -> left = [1, 2] (m=2), right = [4, 5] (n=2)
//   dfs([1, 2]) = 1, dfs([4, 5]) = 1
//   dfs(nums) = C(4, 2) * 1 * 1 = 6，减去原序列本身得 6 - 1 = 5
// 【复杂度分析】
// 时间复杂度：O(n^2)，空间复杂度：O(n^2)，其中 n 为数组长度。
// ============================================================================

func numOfWays(nums []int) int {
	n := len(nums)
	const mod = 1e9 + 7
	c := make([][]int, n)
	for i := range c {
		c[i] = make([]int, n)
	}
	c[0][0] = 1
	for i := 1; i < n; i++ {
		c[i][0] = 1
		for j := 1; j <= i; j++ {
			// 递推预处理组合数表
			c[i][j] = (c[i-1][j] + c[i-1][j-1]) % mod
		}
	}
	var dfs func(nums []int) int
	dfs = func(nums []int) int {
		if len(nums) < 2 {
			return 1
		}
		var left, right []int
		for _, x := range nums[1:] {
			// 将小于根的元素分入左子树，大于根的分入右子树
			if x < nums[0] {
				left = append(left, x)
			} else {
				right = append(right, x)
			}
		}
		m, n := len(left), len(right)
		a, b := dfs(left), dfs(right)
		// 组合数乘以左右子树递归方案数并取模
		return c[m+n][m] * a % mod * b % mod
	}
	return (dfs(nums) - 1 + mod) % mod
}