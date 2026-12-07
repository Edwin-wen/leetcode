// ============================================================================
// 3080. 执行操作标记数组中的元素 - 方法一：排序 + 模拟
//
// 【算法思路】
// 1. 预先计算数组总和 s，并用布尔数组 mark 记录每个下标是否已被标记。
// 2. 将所有 (nums[i], i) 按值升序、值相同时按下标升序排列到数组 arr 中，用单调指针 j 指向当前尚未扫描的最小元素位置。
// 3. 依次处理每个查询 [index, k]：若 index 未标记则先标记并扣减 s；再向右移动指针 j，跳过已标记元素，标记最多 k 个未标记元素并扣减 s，将当前 s 记入答案。
//
// 【图示推演】
// 以 nums = [1, 2, 2, 1, 2, 3, 1], queries = [[1,2], [3,3], [4,2]] 为例（初始 s = 12）：
// 排序 arr = [(1,0), (1,3), (1,6), (2,1), (2,2), (2,4), (3,5)]，j = 0
// 查询 [1, 2]：标记下标 1 (s=10)，指针 j 标记 (1,0),(1,3) (s=8) -> ans[0] = 8
// 查询 [3, 3]：下标 3 已标记，指针 j 跳过 (2,1) 标记 (1,6),(2,2),(2,4) (s=3) -> ans[1] = 3
// 查询 [4, 2]：下标 4 已标记，指针 j 标记 (3,5) (s=0) -> ans[2] = 0。
//
// 【复杂度分析】
// 时间复杂度：O(n log n + m)，其中 n 为 nums 长度，m 为 queries 长度，排序为 O(n log n)，指针 j 全程最多移动 n 次。
// 空间复杂度：O(n)，用于存储标记数组和排序后的二元组数组。
// ============================================================================

func unmarkedSumArray(nums []int, queries [][]int) []int64 {
	n := len(nums)
	var s int64
	for _, x := range nums {
		s += int64(x)
	}
	mark := make([]bool, n)
	arr := make([][2]int, 0, n)
	for i, x := range nums {
		arr = append(arr, [2]int{x, i})
	}
	// 按值升序、同值按下标升序排序，固定最小元素的选取顺序
	sort.Slice(arr, func(i, j int) bool {
		if arr[i][0] == arr[j][0] {
			return arr[i][1] < arr[j][1]
		}
		return arr[i][0] < arr[j][0]
	})
	ans := make([]int64, len(queries))
	j := 0
	for i, q := range queries {
		index, k := q[0], q[1]
		// 先处理查询指定的下标 index
		if !mark[index] {
			mark[index] = true
			s -= int64(nums[index])
		}
		// 用单调指针 j 依次标记最多 k 个未标记的最小元素
		for ; k > 0 && j < n; j++ {
			if !mark[arr[j][1]] {
				mark[arr[j][1]] = true
				s -= int64(arr[j][0])
				k--
			}
		}
		ans[i] = s
	}
	return ans
}