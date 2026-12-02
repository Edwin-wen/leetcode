// ============================================================================
// 436. 寻找右区间 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 对于每个区间 [start_i, end_i]，需要找出起点 start_j >= end_i 且 start_j 最小的区间下标 j。
// 将所有区间的 (起点, 原下标) 存入数组 arr 并按起点升序排序（保留原下标避免排序打乱索引）。
// 随后遍历每个区间，以当前终点 end_i 为目标在有序数组 arr 中二分查找第一个满足 arr[j].start >= end_i 的位置；若存在则返回 arr[j].index，否则返回 -1。
//
// 【图示推演】
// 以 intervals = [[3,4], [2,3], [1,2]] 为例：
//   带下标提取起点并排序: arr = [(1, 2), (2, 1), (3, 0)]
//   区间 0 [3,4]: 二分 >= 4 -> 越界 -> -1
//   区间 1 [2,3]: 二分 >= 3 -> (3, 0) -> 0
//   区间 2 [1,2]: 二分 >= 2 -> (2, 1) -> 1 -> 结果 [-1, 0, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，n 次二分查找耗时 O(n log n)。
// 空间复杂度：O(n)，辅助数组 arr 存放 n 个 (起点, 下标) 二元组。
// ============================================================================

func findRightInterval(intervals [][]int) (ans []int) {
	arr := make([][2]int, len(intervals))
	for i, v := range intervals {
		// 构造 [起点, 原下标] 二元组数组
		arr[i] = [2]int{v[0], i}
	}
	// 按起点升序排列
	sort.Slice(arr, func(i, j int) bool { return arr[i][0] < arr[j][0] })
	for _, e := range intervals {
		// 使用 sort.Search 二分查找首个起点 >= e[1] 的下标
		j := sort.Search(len(arr), func(i int) bool { return arr[i][0] >= e[1] })
		if j < len(arr) {
			ans = append(ans, arr[j][1])
		} else {
			ans = append(ans, -1)
		}
	}
	return
}