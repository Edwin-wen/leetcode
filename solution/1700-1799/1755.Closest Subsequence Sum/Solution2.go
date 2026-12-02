// ============================================================================
// 1755. 最接近目标值的子序列和 - 方法二：折半枚举 + 二分查找（简洁实现）
//
// 【算法思路】
// 与方法一核心思想相同，将数组从中间拆分为左右两半，分别用 DFS 收集所有子序列和（部分语言用哈希集合去重）。
// 将右半部分子序列和排序后，枚举每个左半部分和 x，利用二分查找定位第一个 >= goal - x 的位置。
// 检查该位置及其前一个位置与目标值 goal - x 的绝对差，取所有候选中的最小值。
//
// 【图示推演】
// 以 nums = [7, -9, 15, -2], goal = -5 为例：
//   左半 [7, -9]  -> left = {0, 7, -9, -2}
//   右半 [15, -2] -> right 排序后 = [-2, 0, 13, 15]
//   x = -2 -> target = -5 - (-2) = -3 -> 二分定位 idx=0 (值 -2) -> 差值 |-3 - (-2)| = 1
//   全局最小绝对差为 1
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^(n/2))，折半枚举后排序与二分查找决定主导复杂度。
// 空间复杂度：O(2^(n/2))，用于存储两半的子序列和集合。
// ============================================================================

func minAbsDifference(nums []int, goal int) int {
	n := len(nums)
	left := []int{}
	right := []int{}
	// 折半 DFS 收集左右两半数组的所有子序列和
	dfs(nums[:n>>1], &left, 0, 0)
	dfs(nums[n>>1:], &right, 0, 0)
	sort.Ints(right)
	ans := math.MaxInt32
	for _, x := range left {
		y := goal - x
		// 二分查找有序切片 right 中首个 >= y 的下标
		l, r := 0, len(right)
		for l < r {
			mid := (l + r) >> 1
			if right[mid] >= y {
				r = mid
			} else {
				l = mid + 1
			}
		}
		// 检查 l 与 l-1 两个最接近的候选和，更新最小绝对差
		if l < len(right) {
			ans = min(ans, abs(y-right[l]))
		}
		if l > 0 {
			ans = min(ans, abs(y-right[l-1]))
		}
	}
	return ans
}

func dfs(arr []int, res *[]int, i, s int) {
	if i == len(arr) {
		*res = append(*res, s)
		return
	}
	// 递归展开不选与选择当前元素 arr[i] 的分支
	dfs(arr, res, i+1, s)
	dfs(arr, res, i+1, s+arr[i])
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}