// ============================================================================
// 2530. 执行 K 次操作后的最大分数 - 方法一：贪心 + 大根堆
// 【算法思路】
// 每次操作都应贪心地选择当前数组中的最大值 v，将 v 累加到总分 ans 中，并将其替换为 ceil(v / 3) = (v + 2) / 3 放回集合。
// 使用大根堆（优先队列）维护数组元素，重复执行 k 次「弹出最大值 -> 累加得分 -> 压入 ceil(v / 3)」即可。
// 【图示推演】
// 以 nums = [1, 10, 3, 3, 3], k = 3 为例：
//   第 1 步：弹出 10 -> ans=10 -> 压入 ceil(10/3)=4 -> 堆 [4, 3, 3, 3, 1]
//   第 2 步：弹出 4  -> ans=14 -> 压入 ceil(4/3)=2  -> 堆 [3, 3, 3, 2, 1]
//   第 3 步：弹出 3  -> ans=17 -> 压入 ceil(3/3)=1  -> 返回 17。
// 【复杂度分析】
// 时间复杂度：O(n + k log n)，建堆 O(n)，k 次堆调整 O(k log n)；空间复杂度：O(n) 或 O(1)（原地建堆）。
// ============================================================================

func maxKelements(nums []int, k int) (ans int64) {
	h := hp{nums}
	// 原地初始化大根堆
	heap.Init(&h)
	for ; k > 0; k-- {
		ans += int64(h.IntSlice[0])
		// 将堆顶替换为 ceil(v / 3) 并通过 heap.Fix 恢复堆性质
		h.IntSlice[0] = (h.IntSlice[0] + 2) / 3
		heap.Fix(&h, 0)
	}
	return
}

type hp struct{ sort.IntSlice }

// 自定义 Less 实现大根堆比较逻辑
func (h hp) Less(i, j int) bool { return h.IntSlice[i] > h.IntSlice[j] }
func (hp) Push(any)             {}
func (hp) Pop() (_ any)         { return }
