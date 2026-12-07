// ============================================================================
// 3117. 划分数组得到最小的值之和 - 方法二：滚动哈希表动态规划
// 【算法思路】
// 为避免深递归导致的栈溢出，改用从左到右逐元素推进的迭代动态规划，仅维护当前层的状态映射 f[(j, a)] = 最小代价。
// 初始状态为 (0, -1) -> 0（a = -1 表示当前段为空）。处理 nums[i] 时计算 na = a & nums[i]，若剩余元素不足或 na < andValues[j] 则剪枝丢弃。
// 合法状态可延续到下一层的 (j, na)；若 na == andValues[j] 则可在此截断并累加 nums[i] 到下一段 (j + 1, -1)（最后一段须在 i == n - 1 时结束）。
// 【图示推演】
// 示例：nums = [1, 4, 3, 3, 2], andValues = [0, 3, 3, 2]
// 初始：f = {(0, -1): 0}
// i=0(x=1): g = {(0, 1): 0}
// i=1(x=4): na=0==andValues[0] -> g = {(0, 0): 0, (1, -1): 4}
// 依次推进至 i=4，最终 f[(4, -1)] = 12。
// 【复杂度分析】
// 时间复杂度：O(n * m * log M)，每层活跃状态数为 O(m * log M)。
// 空间复杂度：O(m * log M)，仅保留当前层与下一层哈希表。
// ============================================================================

func minimumValueSum(nums []int, andValues []int) int {
	n, m := len(nums), len(andValues)
	const stride = 100001
	f := map[int]int{0: 0}
	for i, x := range nums {
		g := map[int]int{}
		for key, cost := range f {
			// 从压缩键解码已完成段数 j 与当前段按位与 a（-1 表示空段）
			j := key / stride
			a := key%stride - 1
			if n-i < m-j {
				continue
			}
			na := a & x
			// 剪枝：按位与结果已小于目标值，后续不可能合法
			if na < andValues[j] {
				continue
			}
			// 转移一：将当前元素留在第 j 段
			nk := j*stride + na + 1
			if v, ok := g[nk]; !ok || v > cost {
				g[nk] = cost
			}
			// 转移二：按位与匹配目标，在当前位置截断并开启下一段
			if na == andValues[j] {
				t := cost + x
				if j+1 == m {
					if i == n-1 {
						done := m * stride
						if v, ok := g[done]; !ok || v > t {
							g[done] = t
						}
					}
				} else {
					nk2 := (j + 1) * stride
					if v, ok := g[nk2]; !ok || v > t {
						g[nk2] = t
					}
				}
			}
		}
		f = g
	}
	if ans, ok := f[m*stride]; ok {
		return ans
	}
	return -1
}
