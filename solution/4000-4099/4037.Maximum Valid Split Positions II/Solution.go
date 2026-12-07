// ============================================================================
// 4037. 最多有效分割位置 II - 方法一：前后缀 GCD + 枚举候选删除位置
// 【算法思路】
// 前缀 GCD 序列单调递减且每次变化至少减半，因此前缀与后缀 GCD 各自至多变化 O(log M) 次。
// 若下标 i 处前缀 GCD 与后缀 GCD 均未发生变化，则删除 nums[i] 不改变其余前后缀 GCD，反而使分割点减少，得分不会增加。
// 因此仅需正向、反向各扫描一次标记 GCD 发生变化的候选下标（至多 O(log M) 个），对这些候选下标分别删除后 O(n) 计分并与不删除取最大值。
// 【图示推演】
// 示例 nums = [10, 30, 15, 10]：
//   正向 GCD: [10, 10, 5, 5] -> 变化下标 pos1 = {0, 2}
//   反向 GCD: [10, 5, 5, 5]  -> 对应原下标 pos2 = {3, 2}
//   候选删除下标仅 {0, 2, 3}；删除下标 2 (15) 得 [10, 30, 10]，有效分割 2 个
//   与不删除得分 1 比较，返回最大值 2
// 【复杂度分析】
// 时间复杂度：O(n log^2 M)，至多 O(log M) 个候选位置，每次计分 O(n log M)。
// 空间复杂度：O(n)，用于存储标记数组与前后缀 GCD 数组。
// ============================================================================

func maxValidSplits(nums []int) int {
	n := len(nums)

	// 分别标记正向和反向 GCD 序列发生变化的候选下标
	pos1 := mark(nums)

	rev := make([]int, n)
	for i := 0; i < n; i++ {
		rev[i] = nums[n-1-i]
	}
	pos2 := mark(rev)

	ans := calc(nums)

	for i := 0; i < n; i++ {
		// 只对至少一侧 GCD 发生变化的下标尝试删除并重新计分
		if pos1[i] || pos2[n-1-i] {
			arr := make([]int, 0, n-1)
			for j := 0; j < n; j++ {
				if i != j {
					arr = append(arr, nums[j])
				}
			}
			ans = max(ans, calc(arr))
		}
	}

	return ans
}

func mark(nums []int) []bool {
	n := len(nums)
	pos := make([]bool, n)

	pos[0] = true
	g := nums[0]

	for i := 1; i < n; i++ {
		// 当前元素使累积 GCD 变小时标记为候选位置
		ng := gcd(g, nums[i])
		pos[i] = ng != g
		g = ng
	}

	return pos
}

func calc(arr []int) int {
	n := len(arr)
	pre := make([]int, n)
	suf := make([]int, n)

	pre[0] = arr[0]
	for i := 1; i < n; i++ {
		pre[i] = gcd(pre[i-1], arr[i])
	}

	suf[n-1] = arr[n-1]
	for i := n - 2; i >= 0; i-- {
		suf[i] = gcd(suf[i+1], arr[i])
	}

	ans := 0
	for i := 0; i+1 < n; i++ {
		if pre[i] == suf[i+1] {
			ans++
		}
	}

	return ans
}

func gcd(a, b int) int {
	for b != 0 {
		a, b = b, a%b
	}
	return a
}
