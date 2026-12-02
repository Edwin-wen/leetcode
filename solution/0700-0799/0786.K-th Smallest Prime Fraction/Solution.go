// ============================================================================
// 786. 第 K 个最小的质数分数 - 方法一：多路归并（小根堆）
// 【算法思路】
// 固定分母 arr[j] 时，随着分子下标 i 增大，分数 arr[i]/arr[j] 严格递增，因此全体真分数可看作 n-1 条有序递增链。
// 使用小根堆维护每条链当前的最小分数，初始将所有 (0, j) 入堆；每次弹出堆顶最小分数，并将同一分母的下一个分数 (i+1, j)（若 i+1 < j）入堆。
// 重复弹出 k-1 次后，堆顶即为第 k 小的质数分数。比较分数时用交叉相乘避免浮点精度问题（Python 直接比较浮点比值）。
// 【图示推演】
// 以 arr = [1, 2, 3, 5], k = 3 为例，3 条有序链：
//   链 j=1: 1/2
//   链 j=2: 1/3 -> 2/3
//   链 j=3: 1/5 -> 2/5 -> 3/5
//   初态堆: [1/5, 1/3, 1/2]
//   第 1 次弹出 1/5，推入 2/5 -> 堆: [1/3, 2/5, 1/2]
//   第 2 次弹出 1/3，推入 2/3 -> 堆: [2/5, 1/2, 2/3]
//   弹出 k-1=2 次后堆顶为 2/5，返回 [2, 5]。
// 【复杂度分析】
// 时间复杂度：O((n + k) log n)，建堆 O(n) 或 O(n log n)，执行 k-1 次堆弹出与入堆操作。
// 空间复杂度：O(n)，小根堆最多同时保存 n-1 个分数元素。
// ============================================================================

type frac struct{ x, y, i, j int }
type hp []frac

func (a hp) Len() int           { return len(a) }
func (a hp) Swap(i, j int)      { a[i], a[j] = a[j], a[i] }
// 交叉相乘实现小根堆比较器，避免浮点误差
func (a hp) Less(i, j int) bool { return a[i].x*a[j].y < a[j].x*a[i].y }
func (a *hp) Push(x any)        { *a = append(*a, x.(frac)) }
func (a *hp) Pop() any          { l := len(*a); tmp := (*a)[l-1]; *a = (*a)[:l-1]; return tmp }

func kthSmallestPrimeFraction(arr []int, k int) []int {
	n := len(arr)
	h := make(hp, 0, n-1)
	for i := 1; i < n; i++ {
		// 初始化每条有序链的最小分数 1/arr[i] 并建堆
		h = append(h, frac{1, arr[i], 0, i})
	}
	heap.Init(&h)
	for i := 1; i < k; i++ {
		f := heap.Pop(&h).(frac)
		if f.i+1 < f.j {
			// 弹出堆顶后若同分母仍有更大分子，则推入下一项
			heap.Push(&h, frac{arr[f.i+1], arr[f.j], f.i + 1, f.j})
		}
	}
	return []int{h[0].x, h[0].y}
}