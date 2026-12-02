// ============================================================================
// 2593. 标记所有元素后数组的分数 - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 1. 将所有元素以二元组 (nums[i], i) 放入小根堆，按值升序、值相等按下标升序弹出，并用布尔数组 vis 记录元素是否已被标记。
// 2. 每次弹出堆顶最小未标记元素 (x, i)，将 x 累加到总分 ans，同时标记位置 i 及其左右相邻位置 i-1、i+1。
// 3. 随后惰性清理堆顶：若堆顶元素已被标记则不断弹出，直到堆顶未标记或堆为空。
//
// 【图示推演】
// 示例: nums = [2, 1, 3, 4, 5, 2]
// 小根堆按 (值, 下标) 排序: (1,1), (2,0), (2,5), (3,2), (4,3), (5,4)
// 弹出 (1,1): ans=1，标记 0,1,2；清理已标记的 (2,0)
// 弹出 (2,5): ans=3，标记 4,5；清理已标记的 (3,2)
// 弹出 (4,3): ans=7，标记 2,3,4；清理 (5,4) 结束，返回 7
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)。
// ============================================================================

func findScore(nums []int) (ans int64) {
	h := hp{}
	for i, x := range nums {
		// 将 (值, 下标) 压入小根堆
		heap.Push(&h, pair{x, i})
	}
	n := len(nums)
	vis := make([]bool, n)
	for len(h) > 0 {
		p := heap.Pop(&h).(pair)
		x, i := p.x, p.i
		ans += int64(x)
		vis[i] = true
		// 同时标记左右相邻的合法下标
		for _, j := range []int{i - 1, i + 1} {
			if j >= 0 && j < n {
				vis[j] = true
			}
		}
		// 惰性清理堆顶已被标记的元素
		for len(h) > 0 && vis[h[0].i] {
			heap.Pop(&h)
		}
	}
	return
}

type pair struct{ x, i int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].x < h[j].x || (h[i].x == h[j].x && h[i].i < h[j].i) }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }