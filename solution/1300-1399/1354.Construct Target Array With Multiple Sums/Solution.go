// ============================================================================
// 1354. 多次求和构造目标数组 - 方法一：逆向构造 + 优先队列（大根堆）
// 【算法思路】
// 正向构造难以确定替换位置，改为从 target 逆向还原：每一步当前最大值 mx 必是上一步全数组之和。
// 用大根堆维护当前数组并维护总和 s，其余元素和为 t = s - mx。若 t < 1 或 mx - t < 1 则无解；否则用取模加速连续相减，将 mx 还原为 mx % t（若为 0 则取 t），直到堆顶为 1。
// 【图示推演】
// target = [9, 3, 5], s = 17
// mx=9, t=8 -> 9 % 8 = 1 -> 堆=[5, 3, 1], s=9
// mx=5, t=4 -> 5 % 4 = 1 -> 堆=[3, 1, 1], s=5
// mx=3, t=2 -> 3 % 2 = 1 -> 堆=[1, 1, 1], 堆顶为 1 返回 true
// 【复杂度分析】
// 时间复杂度：O(n + log(max(target)) * log n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================

func isPossible(target []int) bool {
	pq := &hp{target}
	s := 0
	for _, x := range target {
		s += x
	}
	heap.Init(pq)
	for target[0] > 1 {
		mx := target[0]
		// 计算除堆顶最大值外其余元素之和
		t := s - mx
		// 不满足还原条件时直接返回 false
		if t < 1 || mx-t < 1 {
			return false
		}
		x := mx % t
		if x == 0 {
			x = t
		}
		target[0] = x
		// 原地修改堆顶并用 heap.Fix 调整大根堆
		heap.Fix(pq, 0)
		s = s - mx + x
	}
	return true
}

type hp struct{ sort.IntSlice }

func (h hp) Less(i, j int) bool { return h.IntSlice[i] > h.IntSlice[j] }
func (hp) Pop() (_ any)         { return }
func (hp) Push(any)             {}