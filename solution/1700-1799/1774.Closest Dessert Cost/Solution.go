// ============================================================================
// 1774. 最接近目标价格的甜点成本 - 方法一：枚举子集和 + 排序 + 二分查找
//
// 【算法思路】
// 每种配料最多选 2 份，等价于有两份完全相同的配料数组，每份各自选 0 或 1 份。
// 先通过 DFS 枚举单份配料数组的所有子集和存入 arr 并排序（共 2^m 个）。
// 再枚举基料价格 x 与第一份配料子集和 y，在有序 arr 中二分查找最接近 target - x - y 的第二份配料和，检查相邻两个候选并按「差值更小、同差值成本更低」更新答案。
//
// 【图示推演】
// 以 baseCosts = [1, 7], toppingCosts = [3, 4], target = 10 为例：
//   单份配料子集和排序：arr = [0, 3, 4, 7]
//   枚举 x=7, y=0 -> 目标差值 10-7-0=3 -> 二分命中 arr[1]=3 -> 总成本 7+0+3=10, 差值 0
//   全局最优成本为 10
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^m * m)，其中 n 为基料数，m 为配料种数。
// 空间复杂度：O(2^m)，用于存储单份配料的所有子集和。
// ============================================================================

func closestCost(baseCosts []int, toppingCosts []int, target int) int {
	arr := []int{}
	var dfs func(int, int)
	dfs = func(i, t int) {
		if i >= len(toppingCosts) {
			arr = append(arr, t)
			return
		}
		// DFS 收集单份配料数组的所有子集和
		dfs(i+1, t)
		dfs(i+1, t+toppingCosts[i])
	}
	dfs(0, 0)
	sort.Ints(arr)
	const inf = 1 << 30
	ans, d := inf, inf
	for _, x := range baseCosts {
		for _, y := range arr {
			// 二分查找最接近 target - x - y 的配料子集和下标
			i := sort.SearchInts(arr, target-x-y)
			for j := i - 1; j < i+1; j++ {
				if j >= 0 && j < len(arr) {
					t := abs(x + y + arr[j] - target)
					// 检查 i-1 与 i 两个相邻候选，按差值更小且同差值成本更低更新答案
					if d > t || (d == t && ans > x+y+arr[j]) {
						d = t
						ans = x + y + arr[j]
					}
				}
			}
		}
	}
	return ans
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}
