// ============================================================================
// 3275. 第 K 近障碍物查询 - 方法一：优先队列（大根堆）
// 【算法思路】
// 障碍物逐个加入，每次需要查询当前所有障碍物中离原点第 k 近的曼哈顿距离。
// 使用容量上限为 k 的大根堆维护当前最小的 k 个距离：每加入一个新距离，若堆大小超过 k 则弹出堆顶最大值；当堆大小恰好为 k 时，堆顶即为第 k 近的距离，否则返回 -1。
// 【图示推演】
// 示例: queries = [[1,2],[3,4],[2,3],[-3,0]], k = 2
// i=0 (1,2)  d=3  -> 堆:[3]       (size<2) -> ans=-1
// i=1 (3,4)  d=7  -> 堆:[7,3]     (size=2) -> ans=7
// i=2 (2,3)  d=5  -> 堆:[7,5,3]弹出7 -> [5,3] -> ans=5
// i=3 (-3,0) d=3  -> 堆:[5,3,3]弹出5 -> [3,3] -> ans=3
// 【复杂度分析】
// 时间复杂度 O(n log k)，空间复杂度 O(k)，其中 n 为查询次数。
// ============================================================================

func resultsArray(queries [][]int, k int) (ans []int) {
	// 自定义大根堆，维护当前最小的 k 个曼哈顿距离
	pq := &hp{}
	for _, q := range queries {
		// 计算当前障碍物到原点的曼哈顿距离
		x := abs(q[0]) + abs(q[1])
		pq.push(x)
		// 堆大小超过 k 时弹出堆顶最大值
		if pq.Len() > k {
			pq.pop()
		}
		// 堆大小达到 k 时取堆顶作为第 k 近距离
		if pq.Len() == k {
			ans = append(ans, pq.IntSlice[0])
		} else {
			ans = append(ans, -1)
		}
	}
	return
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}

type hp struct{ sort.IntSlice }

// 反向比较使堆成为大根堆
func (h hp) Less(i, j int) bool { return h.IntSlice[i] > h.IntSlice[j] }
func (h *hp) Push(v any)        { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}
func (h *hp) push(v int) { heap.Push(h, v) }
func (h *hp) pop() int   { return heap.Pop(h).(int) }
