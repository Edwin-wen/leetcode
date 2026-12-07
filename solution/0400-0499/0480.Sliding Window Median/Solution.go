// ============================================================================
// 480. 滑动窗口中位数 - 方法一：双优先队列（对顶堆） + 延迟删除
//
// 【题目描述】
// 中位数是有序序列最中间的那个数。如果序列的长度是偶数，则没有最中间的数；此时中位数是最中间的两个数的平均数。
//
// 例如：
//
// - [2,3,4]，中位数是 3
//
// - [2,3]，中位数是 (2 + 3) / 2 = 2.5
//
// 给你一个数组 nums，有一个长度为 k 的窗口从最左端滑动到最右端。窗口中有 k 个数，每次窗口向右移动 1 位。你的任务是找出每次窗口移动后得到的新窗口中元素的中位数，并输出由它们组成的数组。
//
// 示例：
//
// 给出 nums = [1,3,-1,-3,5,3,6,7]，以及 k = 3。
//
// 窗口位置 中位数
// --------------- -----
// [1 3 -1] -3 5 3 6 7 1
// 1 [3 -1 -3] 5 3 6 7 -1
// 1 3 [-1 -3 5] 3 6 7 -1
// 1 3 -1 [-3 5 3] 6 7 3
// 1 3 -1 -3 [5 3 6] 7 5
// 1 3 -1 -3 5 [3 6 7] 6
//
// 因此，返回该滑动窗口的中位数数组 [1,-1,-1,3,5,6]。
//
// 提示：
//
// - 你可以假设 k 始终有效，即：k 始终小于等于输入的非空数组的元素个数。
//
// - 与真实值误差在 10 ^ -5 以内的答案将被视作正确答案。
//
// 【算法思路】
// 使用对顶堆维护窗口元素：大根堆 small 存放较小的一半元素，小根堆 large 存放较大的一半元素，保持有效元素数量关系为 smallSize == largeSize 或 smallSize == largeSize + 1。
// 由于标准堆不支持 O(log k) 删除任意滑出窗口的值，引入哈希表 delayed 记录各数值待删除的次数，同时记录两个堆的有效元素数 smallSize 和 largeSize。
// 每当需要读取堆顶或堆间迁移元素后，调用 prune(pq) 持续弹出堆顶已在 delayed 中登记的过期元素；这样堆顶始终是有效元素，奇数窗口取 small 堆顶，偶数窗口取两堆顶均值。
//
// 【图示推演】
// 以 nums = [1, 3, -1, -3, 5], k = 3 为例：
// 初窗 [1, 3, -1]: small=[-1, 1](顶1), large=[3](顶3) -> 中位数 1
// 滑入 -3, 滑出 1: 加 -3 入 small(size=3), 删 1(delayed[1]=1, smallSize=2, 1==顶弹出清理) -> rebalance 得 small=[-3,-1](顶-1), large=[3] -> 中位数 -1
// 滑入 5, 滑出 3: 加 5 入 large, 删 3(delayed[3]=1, 3==large顶弹出) -> 顶为 -1 和 5 -> 中位数 -1。
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素最多入堆、出堆各一次，均摊每次滑动 O(log k)。
// 空间复杂度：O(n)（最坏情况下延迟删除元素尚未清理完时堆大小可达 O(n)，清理后有效规模为 O(k)）。
// ============================================================================

type MedianFinder struct {
	small                hp
	large                hp
	delayed              map[int]int
	smallSize, largeSize int
	k                    int
}

func Constructor(k int) MedianFinder {
	return MedianFinder{hp{}, hp{}, map[int]int{}, 0, 0, k}
}

func (this *MedianFinder) AddNum(num int) {
	if this.small.Len() == 0 || num <= -this.small.IntSlice[0] {
		heap.Push(&this.small, -num)
		this.smallSize++
	} else {
		heap.Push(&this.large, num)
		this.largeSize++
	}
	this.rebalance()
}

func (this *MedianFinder) FindMedian() float64 {
	if this.k&1 == 1 {
		return float64(-this.small.IntSlice[0])
	}
	return float64(-this.small.IntSlice[0]+this.large.IntSlice[0]) / 2
}

// 记录滑出窗口元素到 delayed，并扣减其所在堆的有效计数
func (this *MedianFinder) removeNum(num int) {
	this.delayed[num]++
	if num <= -this.small.IntSlice[0] {
		this.smallSize--
		if num == -this.small.IntSlice[0] {
			this.prune(&this.small)
		}
	} else {
		this.largeSize--
		if num == this.large.IntSlice[0] {
			this.prune(&this.large)
		}
	}
	this.rebalance()
}

// 清理堆顶过期元素（small 堆存负数以 Go 最小堆模拟最大堆）
func (this *MedianFinder) prune(pq *hp) {
	sign := 1
	if pq == &this.small {
		sign = -1
	}
	for pq.Len() > 0 && this.delayed[sign*pq.IntSlice[0]] > 0 {
		this.delayed[sign*pq.IntSlice[0]]--
		if this.delayed[sign*pq.IntSlice[0]] == 0 {
			delete(this.delayed, sign*pq.IntSlice[0])
		}
		heap.Pop(pq)
	}
}

// 维持 smallSize 与 largeSize 平衡并在迁移后修剪新暴露的堆顶
func (this *MedianFinder) rebalance() {
	if this.smallSize > this.largeSize+1 {
		heap.Push(&this.large, -heap.Pop(&this.small).(int))
		this.smallSize--
		this.largeSize++
		this.prune(&this.small)
	} else if this.smallSize < this.largeSize {
		heap.Push(&this.small, -heap.Pop(&this.large).(int))
		this.smallSize++
		this.largeSize--
		this.prune(&this.large)
	}
}

func medianSlidingWindow(nums []int, k int) []float64 {
	finder := Constructor(k)
	for _, num := range nums[:k] {
		finder.AddNum(num)
	}
	ans := []float64{finder.FindMedian()}
	for i := k; i < len(nums); i++ {
		finder.AddNum(nums[i])
		finder.removeNum(nums[i-k])
		ans = append(ans, finder.FindMedian())
	}
	return ans
}

type hp struct{ sort.IntSlice }

func (h hp) Less(i, j int) bool { return h.IntSlice[i] < h.IntSlice[j] }
func (h *hp) Push(v any)        { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}