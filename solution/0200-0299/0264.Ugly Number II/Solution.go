// ============================================================================
// 264. 丑数 II - 方法一：最小堆 + 哈希去重
//
// 【算法思路】
// 任何丑数乘以 2、3 或 5 仍为丑数，且所有大于 1 的丑数都可以由更小的丑数乘以 2、3、5 生成。
// 利用最小堆维护待扩展的候选丑数（初始放入 1），配合哈希集合去重以防止同一丑数多次入堆（如 2*3 与 3*2）。
// 循环弹出堆顶 n 次：每次弹出的最小值 ans 即为当前顺序的下一个丑数，并将其 2*ans、3*ans、5*ans（若未访问过）压入堆中；第 n 次弹出的元素即为答案。
//
// 【图示推演】
// 以 n = 5 为例（初始堆=[1], vis={1}）：
//   第 1 次弹出 1 -> 入堆 2, 3, 5 -> 堆=[2, 3, 5]
//   第 2 次弹出 2 -> 入堆 4, 6, 10 -> 堆=[3, 4, 5, 6, 10]
//   第 3 次弹出 3 -> 6 已在 vis，入堆 9, 15 -> 堆=[4, 5, 6, 9, 10, 15]
//   第 4 次弹出 4 -> 入堆 8, 12, 20；第 5 次弹出 5 => 返回 5
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，共执行 n 次弹出与至多 3n 次入堆，每次堆操作 O(log n)。
// 空间复杂度：O(n)，最小堆与去重集合最多存储 O(n) 个元素。
// ============================================================================

func nthUglyNumber(n int) int {
	h := IntHeap([]int{1})
	heap.Init(&h)
	ans := 1
	vis := map[int]bool{1: true}
	for n > 0 {
		// 每次弹出当前堆中最小丑数
		ans = heap.Pop(&h).(int)
		for _, v := range []int{2, 3, 5} {
			nxt := ans * v
			// 若新派生的丑数尚未出现过，则标记并压入最小堆
			if !vis[nxt] {
				vis[nxt] = true
				heap.Push(&h, nxt)
			}
		}
		n--
	}
	return ans
}

type IntHeap []int

func (h IntHeap) Len() int           { return len(h) }
// 实现小根堆比较器 Less
func (h IntHeap) Less(i, j int) bool { return h[i] < h[j] }
func (h IntHeap) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *IntHeap) Push(x any) {
	*h = append(*h, x.(int))
}
func (h *IntHeap) Pop() any {
	old := *h
	n := len(old)
	x := old[n-1]
	*h = old[0 : n-1]
	return x
}