// ============================================================================
// 1770. 执行乘法运算的最大分数 - 方法一：记忆化搜索
//
// 【算法思路】
// 每步只能从 nums 头部或尾部取一个元素与 multipliers[k] 相乘。设已从头部取了 i 个、从尾部取了 j 个，则当前步数 k = i + j。
// 定义 dfs(i, j) 表示在已取前 i 个和后 j 个的局面下，剩余操作能获得的最大分数。
// 转移为取头部 nums[i] 或取尾部 nums[n - 1 - j] 两种选择的最大值，配合二维数组 f 记忆化避免重复计算。
//
// 【图示推演】
// 以 nums = [1, 2, 3], multipliers = [3, 2, 1] 为例 (n=3, m=3)：
//   dfs(0,0), k=0: max(1*3 + dfs(1,0), 3*3 + dfs(0,1))
//   dfs(0,1), k=1: max(1*2 + dfs(1,1), 2*2 + dfs(0,2)) = 4 + 1 = 5
//   dfs(0,2), k=2: max(1*1 + 0, 1*1 + 0) = 1
//   故 dfs(0,0) = 9 + 5 = 14
//
// 【复杂度分析】
// 时间复杂度：O(m^2)，状态 (i, j) 满足 i + j < m，共 O(m^2) 个状态，每状态转移 O(1)。
// 空间复杂度：O(m^2)，用于记忆化表与递归调用栈。
// ============================================================================

func maximumScore(nums []int, multipliers []int) int {
	n, m := len(nums), len(multipliers)
	f := make([][]int, m)
	for i := range f {
		f[i] = make([]int, m)
		for j := range f[i] {
			f[i][j] = 1 << 30
		}
	}
	var dfs func(i, j int) int
	dfs = func(i, j int) int {
		// 已完成 m 次操作时终止递归
		if i >= m || j >= m || i+j >= m {
			return 0
		}
		// 命中记忆化缓存直接返回
		if f[i][j] != 1<<30 {
			return f[i][j]
		}
		k := i + j
		// 比较取左端 nums[i] 与取右端 nums[n-j-1] 的总得分
		a := dfs(i+1, j) + nums[i]*multipliers[k]
		b := dfs(i, j+1) + nums[n-j-1]*multipliers[k]
		f[i][j] = max(a, b)
		return f[i][j]
	}
	return dfs(0, 0)
}