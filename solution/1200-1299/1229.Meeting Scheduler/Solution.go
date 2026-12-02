// ============================================================================
// 1229. 安排会议日程 - 方法一：排序 + 双指针
//
// 【算法思路】
// 将两人的空闲区间分别按开始时间升序排序，使用双指针 i、j 同步扫描两个有序区间列表。
// 当前两段区间的交集为 [max(start1, start2), min(end1, end2)]；若交集长度 >= duration，由于区间按时间递增，该交集起点即为最早可行会议起点，直接返回 [start, start + duration]。
// 否则结束时间较早的区间不可能再与对方后续区间产生更长的有效交集，将对应指针右移一位，继续比较直到找到答案或任一列表遍历结束。
//
// 【图示推演】
// slots1 = [[10,50],[60,120],[140,210]], slots2 = [[0,15],[60,70]], duration = 8
// i=0 [10,50], j=0 [0,15]  -> 交集 [10,15], 长度 5 < 8, end2(15) < end1(50) -> j++
// i=0 [10,50], j=1 [60,70] -> 交集 [60,50], 长度 -10 < 8, end1(50) < end2(70) -> i++
// i=1 [60,120], j=1 [60,70]-> 交集 [60,70], 长度 10 >= 8 -> 返回 [60, 68]
//
// 【复杂度分析】
// 时间复杂度：O(m log m + n log n)，排序开销占主导，双指针扫描为 O(m + n)。
// 空间复杂度：O(log m + log n)，为排序所需的递归栈空间。
// ============================================================================

func minAvailableDuration(slots1 [][]int, slots2 [][]int, duration int) []int {
	// 按区间起始时间对两人的空闲时间表升序排序
	sort.Slice(slots1, func(i, j int) bool { return slots1[i][0] < slots1[j][0] })
	sort.Slice(slots2, func(i, j int) bool { return slots2[i][0] < slots2[j][0] })
	i, j, m, n := 0, 0, len(slots1), len(slots2)
	for i < m && j < n {
		// 求当前两个区间的交集起点与终点
		start := max(slots1[i][0], slots2[j][0])
		end := min(slots1[i][1], slots2[j][1])
		// 若交集长度不少于 duration，直接返回最早时间段
		if end-start >= duration {
			return []int{start, start + duration}
		}
		// 结束较早的区间无法再与后续区间形成更早有效交集，移动对应指针
		if slots1[i][1] < slots2[j][1] {
			i++
		} else {
			j++
		}
	}
	return []int{}
}