// ============================================================================
// 3362. 零数组变换 III - 方法一：贪心 + 差分数组 + 优先队列
//
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums 和一个二维数组 queries ，其中 queries[i] = [l_i, r_i] 。
//
// 每一个 queries[i] 表示对于 nums 的以下操作：
//
// - 将 nums 中下标在范围 [l_i, r_i] 之间的每一个元素 最多 减少 1 。
//
// - 坐标范围内每一个元素减少的值相互 独立 。
//
// 零数组 指的是一个数组里所有元素都等于 0 。
//
// 请你返回 最多 可以从 queries 中删除多少个元素，使得 queries 中剩下的元素仍然能将 nums 变为一个 零数组 。如果无法将 nums 变为一个 零数组 ，返回 -1 。
//
// 示例 1：
//
// 输入：nums = [2,0,2], queries = [[0,2],[0,2],[1,1]]
//
// 输出：1
//
// 解释：
//
// 删除 queries[2] 后，nums 仍然可以变为零数组。
//
// - 对于 queries[0] ，将 nums[0] 和 nums[2] 减少 1 ，将 nums[1] 减少 0 。
//
// - 对于 queries[1] ，将 nums[0] 和 nums[2] 减少 1 ，将 nums[1] 减少 0 。
//
// 示例 2：
//
// 输入：nums = [1,1,1,1], queries = [[1,3],[0,2],[1,3],[1,2]]
//
// 输出：2
//
// 解释：
//
// 可以删除 queries[2] 和 queries[3] 。
//
// 示例 3：
//
// 输入：nums = [1,2,3,4], queries = [[0,3]]
//
// 输出：-1
//
// 解释：
//
// nums 无法通过 queries 变成零数组。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 0 <= nums[i] <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - queries[i].length == 2
//
// - 0 <= l_i <= r_i < nums.length
//
// 【算法思路】
// 要使删除的查询数量最多，等价于选择最少的查询使每个下标 i 被覆盖至少 nums[i] 次。
// 将 queries 按左端点升序排序，从左到右扫描数组下标 i，用差分数组 d 动态维护当前已选区间的覆盖次数 s。
// 每到位置 i，先把所有左端点 <= i 的候选区间右端点加入大根堆；当覆盖次数 s < nums[i] 时，贪心弹出右端点最大且 >= i 的区间（对后续覆盖贡献最大），并在 d[end+1] 处记录差分回退。
// 若无法满足 s >= nums[i] 则返回 -1；全部满足后，堆中剩余的未使用查询数即为最大可删除数。
//
// 【图示推演】
// 示例：nums = [2, 0, 2], queries = [[0,2], [0,2], [1,1]]
// i = 0：入堆 [0,2], [0,2] -> 堆={2, 2}；需覆盖 2 次，弹出两个 2，s=2，d[3]-=2
// i = 1：s += d[1] 仍为 2；入堆 [1,1] -> 堆={1}；s=2 >= nums[1]=0，无需弹出
// i = 2：s += d[2] 仍为 2；s=2 >= nums[2]=2，无需弹出
// 遍历结束，堆中剩余 1 个区间 [1,1]，返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n + q log q)，其中 n 为 nums 长度，q 为 queries 长度，排序与堆操作均为 O(q log q)。
// 空间复杂度：O(n + q)，用于差分数组与优先队列。
// ============================================================================

func maxRemoval(nums []int, queries [][]int) int {
	// 按查询区间左端点升序排序
	sort.Slice(queries, func(i, j int) bool {
		return queries[i][0] < queries[j][0]
	})

	var h hp
	heap.Init(&h)

	n := len(nums)
	d := make([]int, n+1)
	s, j := 0, 0

	for i := 0; i < n; i++ {
		// 累加差分数组，得到当前下标 i 已被覆盖的次数
		s += d[i]
		// 将所有左端点 <= i 的查询右端点加入大根堆
		for j < len(queries) && queries[j][0] <= i {
			heap.Push(&h, queries[j][1])
			j++
		}
		// 覆盖不足时贪心选取右端点最远的可用区间，并在 end+1 处做差分回退
		for s < nums[i] && h.Len() > 0 && h.IntSlice[0] >= i {
			s++
			end := heap.Pop(&h).(int)
			if end+1 < len(d) {
				d[end+1]--
			}
		}
		// 若仍无法满足 nums[i] 的覆盖需求，返回 -1
		if s < nums[i] {
			return -1
		}
	}

	// 堆中剩余元素个数即为最多可删除的查询数
	return h.Len()
}

type hp struct{ sort.IntSlice }

func (h hp) Less(i, j int) bool { return h.IntSlice[i] > h.IntSlice[j] }
func (h *hp) Push(v any)        { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}
