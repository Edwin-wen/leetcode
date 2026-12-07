// ============================================================================
// 3781. 二进制交换后的最大分数 - 方法一：优先队列（大根堆）
// 【算法思路】
// 每次操作允许将 '1' 与左侧相邻的 '0' 交换，即任意 '1' 都可以向左移动若干步，但不能向右移动。
// 因此，每个位于下标 i 的 '1' 最终可以匹配下标 0..i 中尚未被其他 '1' 选走的任意一个 nums[j]。
// 从左到右遍历数组，依次将 nums[i] 压入大根堆；每遇到 s[i] == '1'，贪心弹出当前堆顶最大值累加到答案中。
// 【图示推演】
// 以 nums = [2, 1, 5, 2, 3], s = 「01010」 为例：
// i=0('0'): 堆=[2]
// i=1('1'): 堆=[2,1] -> 弹出最大 2，ans=2，堆=[1]
// i=2('0'): 堆=[5,1]
// i=3('1'): 堆=[5,2,1] -> 弹出最大 5，ans=7，堆=[2,1]
// i=4('0'): 堆=[3,2,1] -> 最终答案 7
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个元素最多入堆、出堆各一次，其中 n 为数组长度。
// 空间复杂度：O(n)，大根堆最多存储 n 个元素。
// ============================================================================

func maximumScore(nums []int, s string) int64 {
	var ans int64
	// 初始化大根堆维护当前可选数值
	pq := &hp{}
	heap.Init(pq)
	for i, x := range nums {
		// 将当前元素加入大根堆
		pq.push(x)
		if s[i] == '1' {
			// 遇到 '1' 时弹出堆顶最大值累加到答案
			ans += int64(pq.pop())
		}
	}
	return ans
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
func (h *hp) push(v int) { heap.Push(h, v) }
func (h *hp) pop() int   { return heap.Pop(h).(int) }
