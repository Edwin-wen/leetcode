// ============================================================================
// 2766. 重新放置石块 - 方法一：哈希集合
// 【算法思路】
// 1. 题目只关心每个位置是否至少有一块石块，不关心数量，因此用哈希集合 pos 记录当前所有有石块的坐标。
// 2. 依次遍历每步操作 (moveFrom[i], moveTo[i])：从 pos 中移除 moveFrom[i]，再插入 moveTo[i]（即使两者相同也正确）。
// 3. 所有操作完成后，将 pos 中的剩余坐标排序并返回。
// 【图示推演】
// 例: nums = [1, 6, 7, 8], moveFrom = [1, 7, 2], moveTo = [2, 9, 5]
// 初始 pos = {1, 6, 7, 8}
// 1->2: {2, 6, 7, 8}  |  7->9: {2, 6, 8, 9}  |  2->5: {5, 6, 8, 9}
// 排序返回 [5, 6, 8, 9]
// 【复杂度分析】
// 时间复杂度：O(n log n + m)；空间复杂度：O(n)，其中 n 为 nums 长度，m 为操作次数。
// ============================================================================

func relocateMarbles(nums []int, moveFrom []int, moveTo []int) (ans []int) {
	// 用哈希表记录当前存在石块的位置
	pos := map[int]bool{}
	for _, x := range nums {
		pos[x] = true
	}
	for i, f := range moveFrom {
		t := moveTo[i]
		// 清空起点位置并将终点位置标记为有石块
		pos[f] = false
		pos[t] = true
	}
	for x, ok := range pos {
		if ok {
			ans = append(ans, x)
		}
	}
	// 将最终有石块的位置按升序排序
	sort.Ints(ans)
	return
}