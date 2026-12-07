// ============================================================================
// 2611. 老鼠和奶酪 - 方法一：贪心 + 排序
// 【算法思路】
// 先假设全部奶酪都由第二只老鼠吃掉，再从中选出 k 块改由第一只老鼠吃掉。
// 第 i 块奶酪改分给第一只老鼠时，总得分的增量为 reward1[i] - reward2[i]。
// 为使总得分最大，将所有下标按 reward1[i] - reward2[i] 降序排序，前 k 个取 reward1，其余取 reward2 即可。
// 【图示推演】
// reward1 = [1, 1, 3, 4], reward2 = [4, 4, 1, 1], k = 2：
//   差值 diff = [-3, -3, 2, 3]
//   按差值降序排列下标 idx = [3, 2, 0, 1]
//   前 k=2 块由老鼠 1 吃: 4 + 3 = 7；其余由老鼠 2 吃: 4 + 4 = 8 -> 总分 15
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为奶酪数量。
// 空间复杂度：O(n)，用于存储下标数组及排序栈空间。
// ============================================================================

func miceAndCheese(reward1 []int, reward2 []int, k int) (ans int) {
	n := len(reward1)
	idx := make([]int, n)
	for i := range idx {
		idx[i] = i
	}
	// 按 reward1[i] - reward2[i] 从大到小对下标排序
	sort.Slice(idx, func(i, j int) bool {
		i, j = idx[i], idx[j]
		return reward1[j]-reward2[j] < reward1[i]-reward2[i]
	})
	for i := 0; i < k; i++ {
		// 前 k 块由第一只老鼠吃掉
		ans += reward1[idx[i]]
	}
	for i := k; i < n; i++ {
		// 剩余奶酪由第二只老鼠吃掉
		ans += reward2[idx[i]]
	}
	return
}