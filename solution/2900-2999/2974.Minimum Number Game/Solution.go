// ============================================================================
// 2974. 最小数字游戏 - 方法一：模拟 + 优先队列（小根堆）
//
// 【算法思路】
// 将所有元素加入小根堆 pq；每轮游戏连续弹出堆顶两个最小元素 a（Alice 移除）和 b（Bob 移除）。
// 按规则 Bob 先将 b 加入结果数组，Alice 再将 a 加入结果数组，重复直至堆为空。
//
// 【图示推演】
// 以 nums = [5, 4, 2, 3] 为例：
//   建小根堆：[2, 3, 4, 5]
//   第 1 轮：弹出 a=2, b=3 -> 依次追加 3, 2 -> arr = [3, 2]
//   第 2 轮：弹出 a=4, b=5 -> 依次追加 5, 4 -> arr = [3, 2, 5, 4]
//   返回 [3, 2, 5, 4]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，建堆与 n 次弹出操作共耗时 O(n log n)。
// 空间复杂度：O(n)，小根堆存储全部元素。
// ============================================================================

func numberGame(nums []int) (ans []int) {
	pq := &hp{nums}
	// 原地初始化小根堆
	heap.Init(pq)
	for pq.Len() > 0 {
		// 每轮依次弹出 Alice 的最小值 a 与 Bob 的次小值 b
		a := heap.Pop(pq).(int)
		b := heap.Pop(pq).(int)
		// 按 Bob 先、Alice 后的顺序追加到结果切片
		ans = append(ans, b)
		ans = append(ans, a)
	}
	return
}

type hp struct{ sort.IntSlice }

func (h *hp) Less(i, j int) bool { return h.IntSlice[i] < h.IntSlice[j] }
func (h *hp) Pop() interface{} {
	old := h.IntSlice
	n := len(old)
	x := old[n-1]
	h.IntSlice = old[0 : n-1]
	return x
}
func (h *hp) Push(x interface{}) {
	h.IntSlice = append(h.IntSlice, x.(int))
}