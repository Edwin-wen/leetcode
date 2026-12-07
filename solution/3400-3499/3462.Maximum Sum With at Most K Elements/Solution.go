// ============================================================================
// 3462. 提取至多 K 个元素的最大总和 - 方法一：贪心 + 优先队列（小根堆）
// 【题目描述】
// 给你一个大小为 n x m 的二维矩阵 grid ，以及一个长度为 n 的整数数组 limits ，和一个整数 k 。你的目标是从矩阵 grid 中提取出 至多 k 个元素，并计算这些元素的最大总和，提取时需满足以下限制：
//
// -
//
// 从 grid 的第 i 行提取的元素数量不超过 limits[i] 。
//
// 返回最大总和。
//
// 示例 1：
//
// 输入：grid = [[1,2],[3,4]], limits = [1,2], k = 2
//
// 输出：7
//
// 解释：
//
// - 从第 2 行提取至多 2 个元素，取出 4 和 3 。
//
// - 至多提取 2 个元素时的最大总和 4 + 3 = 7 。
//
// 示例 2：
//
// 输入：grid = [[5,3,7],[8,2,6]], limits = [2,2], k = 3
//
// 输出：21
//
// 解释：
//
// - 从第 1 行提取至多 2 个元素，取出 7 。
//
// - 从第 2 行提取至多 2 个元素，取出 8 和 6 。
//
// - 至多提取 3 个元素时的最大总和 7 + 8 + 6 = 21 。
//
// 提示：
//
// - n == grid.length == limits.length
//
// - m == grid[i].length
//
// - 1 <= n, m <= 500
//
// - 0 <= grid[i][j] <= 10^5
//
// - 0 <= limits[i] <= m
//
// - 0 <= k <= min(n * m, sum(limits))
//
// 【算法思路】
// 1. 每行至多取 limits[i] 个元素，且总和要求最大，因此每行只需保留排序后最大的 limits[i] 个数作为候选。
// 2. 使用大小为 k 的小根堆维护全局最大的至多 k 个候选元素，超过 k 个时弹出堆顶最小值，最后累加堆中所有元素。
// 【图示推演】
// 以 grid = [[5,3,7],[8,2,6]], limits = [2,2], k = 3 为例：
//   第 0 行排序 [3,5,7]，取最大 2 个（7, 5）入小根堆 -> pq = [5, 7]
//   第 1 行排序 [2,6,8]，取 8 入堆 -> pq = [5, 7, 8]
//   再取 6 入堆 -> pq = [5, 6, 7, 8]，超出 k=3 弹出 5 -> pq = [6, 7, 8]
//   堆内元素之和：6 + 7 + 8 = 21
// 【复杂度分析】
// 时间复杂度：O(nm(log m + log k))，其中 n、m 为矩阵行列数；空间复杂度：O(k)。
// ============================================================================

type MinHeap []int

func (h MinHeap) Len() int           { return len(h) }
func (h MinHeap) Less(i, j int) bool { return h[i] < h[j] }
func (h MinHeap) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *MinHeap) Push(x interface{}) {
	*h = append(*h, x.(int))
}
func (h *MinHeap) Pop() interface{} {
	old := *h
	n := len(old)
	x := old[n-1]
	*h = old[0 : n-1]
	return x
}

func maxSum(grid [][]int, limits []int, k int) int64 {
	// 小根堆维护当前全局最大的至多 k 个元素
	pq := &MinHeap{}
	heap.Init(pq)
	n := len(grid)

	for i := 0; i < n; i++ {
		nums := make([]int, len(grid[i]))
		copy(nums, grid[i])
		limit := limits[i]
		// 对当前行升序排序，便于从末尾取最大的 limit 个数
		sort.Ints(nums)

		for j := 0; j < limit; j++ {
			heap.Push(pq, nums[len(nums)-j-1])
			if pq.Len() > k {
				// 堆大小超过 k 时弹出当前最小值
				heap.Pop(pq)
			}
		}
	}

	var ans int64 = 0
	for pq.Len() > 0 {
		// 累加小根堆中保留的最大元素之和
		ans += int64(heap.Pop(pq).(int))
	}

	return ans
}
