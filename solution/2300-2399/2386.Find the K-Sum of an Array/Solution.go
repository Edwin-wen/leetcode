// ============================================================================
// 2386. 找出数组的第 K 大和 - 方法一：优先队列（小根堆）
// 【算法思路】
// 最大子序列和 mx 为所有正数之和；任意子序列和都等价于从 mx 中减去若干正数或加上若干负数（即减去若干绝对值），从而转化为求绝对值数组的第 k 小子序列和。
// 将绝对值升序排序后，用小根堆按非降序生成子序列和：初始压入 (0, 0)，每次弹出 (s, i) 后扩展两个后继状态——直接加上 nums[i]，或用 nums[i] 替换 nums[i-1]，弹出 k-1 次后堆顶即第 k 小的减去量。
// 【图示推演】
// 以 nums = [2, 4, -2], k = 5 为例：
//   mx = 2 + 4 = 6，绝对值排序得 [2, 2, 4]
//   小根堆弹出前 4 小的减去量：
//     1. (0, 0) -> 推入 (2, 1)
//     2. (2, 1) -> 推入 (4, 2), (2, 2)
//     3. (2, 2) -> 推入 (6, 3), (4, 3)
//     4. (4, 2) -> 推入 (8, 3), (6, 3)
//   此时堆顶为 4，第 5 大和 = mx - 4 = 6 - 4 = 2
// 【复杂度分析】
// 时间复杂度：O(n log n + k log k)，排序耗时 O(n log n)，堆操作执行 O(k) 次。
// 空间复杂度：O(k)（不计排序栈空间 O(log n)），堆中最多存储 O(k) 个状态。
// ============================================================================

func kSum(nums []int, k int) int64 {
	mx := 0
	for i, x := range nums {
		if x > 0 {
			// 正数计入最大和 mx，负数转为正数参与绝对值排序
			mx += x
		} else {
			nums[i] *= -1
		}
	}
	sort.Ints(nums)
	h := &hp{{0, 0}}
	for k > 1 {
		k--
		p := heap.Pop(h).(pair)
		if p.i < len(nums) {
			// 扩展状态一：直接选入 nums[p.i]
			heap.Push(h, pair{p.sum + nums[p.i], p.i + 1})
			if p.i > 0 {
				// 扩展状态二：不选 nums[p.i-1] 而改选 nums[p.i]
				heap.Push(h, pair{p.sum + nums[p.i] - nums[p.i-1], p.i + 1})
			}
		}
	}
	// 最大和减去第 k 小的子序列绝对值和即为答案
	return int64(mx) - int64((*h)[0].sum)
}

type pair struct{ sum, i int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].sum < h[j].sum }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }