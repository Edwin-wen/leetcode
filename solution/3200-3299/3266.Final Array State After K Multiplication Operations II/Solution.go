// ============================================================================
// 3266. K 次乘运算后的最终数组 II - 方法一：优先队列（小根堆）+ 模拟
// 【题目描述】
// 给你一个整数数组 nums ，一个整数 k 和一个整数 multiplier 。
//
// 你需要对 nums 执行 k 次操作，每次操作中：
//
// - 找到 nums 中的 最小 值 x ，如果存在多个最小值，选择最 前面 的一个。
//
// - 将 x 替换为 x * multiplier 。
//
// k 次操作以后，你需要将 nums 中每一个数值对 10^9 + 7 取余。
//
// 请你返回执行完 k 次乘运算以及取余运算之后，最终的 nums 数组。
//
// 示例 1：
//
// 输入：nums = [2,1,3,5,6], k = 5, multiplier = 2
//
// 输出：[8,4,6,5,6]
//
// 解释：
//
// | 操作 |
// | 结果 |
//
// | 1 次操作后 |
// | [2, 2, 3, 5, 6] |
//
// | 2 次操作后 |
// | [4, 2, 3, 5, 6] |
//
// | 3 次操作后 |
// | [4, 4, 3, 5, 6] |
//
// | 4 次操作后 |
// | [4, 4, 6, 5, 6] |
//
// | 5 次操作后 |
// | [8, 4, 6, 5, 6] |
//
// | 取余操作后 |
// | [8, 4, 6, 5, 6] |
//
// 示例 2：
//
// 输入：nums = [100000,2000], k = 2, multiplier = 1000000
//
// 输出：[999999307,999999993]
//
// 解释：
//
// | 操作 |
// | 结果 |
//
// | 1 次操作后 |
// | [100000, 2000000000] |
//
// | 2 次操作后 |
// | [100000000000, 2000000000] |
//
// | 取余操作后 |
// | [999999307, 999999993] |
//
// 提示：
//
// - 1 <= nums.length <= 10^4
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= k <= 10^9
//
// - 1 <= multiplier <= 10^6
//
// 【算法思路】
// 特判 multiplier == 1 时直接返回原数组。否则设 m = max(nums)，先用小根堆模拟操作直到 k 耗尽或堆顶元素 >= m（此阶段所有值不超过 m * multiplier <= 10^15，不溢出 64 位整数）。
// 当所有元素均 >= m 后，每次将最小元素乘以 multiplier 都会使其成为新的最大元素，因此剩余 k 次操作将严格按当前有序顺序循环分配：前 k % n 个最小元素各乘 k / n + 1 次，其余各乘 k / n 次，使用快速幂取模即可。
// 【图示推演】
// 以 nums = [2, 1, 3], k = 5, multiplier = 2 为例，m = 3：
// 阶段一（模拟至全 >= 3）：1->2 (k=4), 2->4 (k=3), 2->4 (k=2)，此时堆有序为 [(3,2), (4,0), (4,1)]
// 阶段二（剩余 k=2, n=3）：k//n = 0, k%n = 2
// 前 2 个元素 (3,2) 与 (4,0) 各多乘 1 次得 6 与 8，第 3 个 (4,1) 乘 0 次得 4。
// 【复杂度分析】
// 时间复杂度 O(n log n log M + n log k)，空间复杂度 O(n)，其中 M = max(nums)。
// ============================================================================

func getFinalState(nums []int, k int, multiplier int) []int {
	// 特判 multiplier == 1 避免下方模拟循环无法终止
	if multiplier == 1 {
		return nums
	}
	n := len(nums)
	pq := make(hp, n)
	for i, x := range nums {
		pq[i] = pair{x, i}
	}
	heap.Init(&pq)
	m := slices.Max(nums)
	// 模拟阶段：将小于原最大值 m 的最小元素不断乘以 multiplier
	for ; k > 0 && pq[0].x < m; k-- {
		x := pq[0]
		heap.Pop(&pq)
		x.x *= multiplier
		heap.Push(&pq, x)
	}
	const mod int = 1e9 + 7

	for i := range nums {
		p := heap.Pop(&pq).(pair)
		x, j := p.x, p.i
		power := k / n
		if i < k%n {
			power++
		}
		// 剩余 k 次操作按堆序均分，结合快速幂计算取模后的最终值
		nums[j] = (x % mod) * qpow(multiplier, power, mod) % mod
	}
	return nums
}

func qpow(a, n, mod int) int {
	ans := 1 % mod
	a = a % mod
	for n > 0 {
		if n&1 == 1 {
			ans = (ans * a) % mod
		}
		a = (a * a) % mod
		n >>= 1
	}
	return int(ans)
}

type pair struct{ x, i int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].x < h[j].x || h[i].x == h[j].x && h[i].i < h[j].i }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(x any)        { *h = append(*h, x.(pair)) }
func (h *hp) Pop() (x any)      { a := *h; x = a[len(a)-1]; *h = a[:len(a)-1]; return x }
