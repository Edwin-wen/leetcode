// ============================================================================
// 473. 火柴拼正方形 - 方法一：降序排序 + 回溯剪枝
//
// 【算法思路】
// 先计算所有火柴总长 s，若不能被 4 整除或最长火柴大于目标边长 x = s / 4，直接返回 false。
// 将火柴按长度从大到小排序，优先放置较长火柴以尽早触发长度超限剪枝。维护长度为 4 的数组 edges 记录当前正方形四条边已填入的长度。
// DFS 枚举第 u 根火柴放入第 i 条边（0 <= i < 4）：剪枝一，若 edges[i] + matchsticks[u] > x 则跳过；剪枝二，若 edges[i] == edges[i - 1]，说明前一条等长边已经尝试失败过，跳过当前对称边以避免重复搜索。
//
// 【图示推演】
// 以 matchsticks = [1, 1, 2, 2, 2] 为例，总和 8，目标边长 x = 2：
// 降序排列: [2, 2, 2, 1, 1]
// u=0(2): 放边0 -> edges=[2,0,0,0]
// u=1(2): 边0超限，放边1 -> edges=[2,2,0,0]
// u=2(2): 放边2 -> edges=[2,2,2,0]
// u=3(1), u=4(1): 均只能放入边3 -> edges=[2,2,2,2]，全部用完返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(4^n)，每根火柴最多尝试 4 条边，经降序与同长边去重剪枝后实际远小于上界。
// 空间复杂度：O(n)，递归栈深度为火柴数量 n。
// ============================================================================

func makesquare(matchsticks []int) bool {
	s := 0
	for _, v := range matchsticks {
		s += v
	}
	if s%4 != 0 {
		return false
	}
	// 降序排列火柴棒以加快回溯剪枝速度
	sort.Sort(sort.Reverse(sort.IntSlice(matchsticks)))
	edges := make([]int, 4)
	var dfs func(u, x int) bool
	dfs = func(u, x int) bool {
		if u == len(matchsticks) {
			return true
		}
		for i := 0; i < 4; i++ {
			// 等长边去重剪枝：相同当前长度的边只需尝试一次
			if i > 0 && edges[i-1] == edges[i] {
				continue
			}
			edges[i] += matchsticks[u]
			// 仅当放入后不超过目标边长 x 时才继续向下递归
			if edges[i] <= x && dfs(u+1, x) {
				return true
			}
			edges[i] -= matchsticks[u]
		}
		return false
	}
	return dfs(0, s/4)
}