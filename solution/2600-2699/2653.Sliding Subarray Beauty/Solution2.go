// ============================================================================
// 2653. 滑动子数组的美丽值 - 方法二：双优先队列（大小根堆） + 延迟删除
// 【算法思路】
// 只将窗口中的负数放入对偶堆 MedianFinder 中：大根堆 small 维护当前最小的至多 x 个负数，小根堆 large 维护其余负数。
// 借助延迟删除哈希表 delayed 与逻辑大小 smallSize/largeSize 处理滑出窗口的负数，并通过 prune 惰性清理堆顶已删除元素，通过 rebalance 维持 smallSize == min(总负数个数, x)。
// 每次查询时，若 smallSize == x 则 small 堆顶即为第 x 小的负数，否则返回 0。
// 【图示推演】
// nums = [1, -1, -3, -2, 3], k = 3, x = 2：
//   初始窗口 [1, -1, -3]: 仅插入负数 -> small=[-1, -3], large=[] -> smallSize=2 -> top=-1
//   滑入 -2 滑出 1: 插入 -2 -> small=[-2, -3], large=[-1] -> top=-2
//   滑入 3 滑出 -1: 标记 delayed[-1]=1 并清理 -> small=[-2, -3] -> top=-2
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素至多入堆出堆常数次。
// 空间复杂度：O(k)，双堆与延迟删除表最多保存窗口内元素。
// ============================================================================

type MedianFinder struct {
	small                hp
	large                hp
	delayed              map[int]int
	smallSize, largeSize int
	x                    int
}

func Constructor(x int) MedianFinder {
	return MedianFinder{hp{}, hp{}, map[int]int{}, 0, 0, x}
}

func (this *MedianFinder) AddNum(num int) {
	// small 存相反数模拟大根堆，维护最小的 x 个负数
	if this.smallSize < this.x || num <= -this.small.IntSlice[0] {
		heap.Push(&this.small, -num)
		this.smallSize++
	} else {
		heap.Push(&this.large, num)
		this.largeSize++
	}
	this.rebalance()
}

func (this *MedianFinder) Find() int {
	if this.smallSize == this.x {
		return -this.small.IntSlice[0]
	}
	return 0
}

func (this *MedianFinder) RemoveNum(num int) {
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

func (this *MedianFinder) prune(pq *hp) {
	sign := 1
	if pq == &this.small {
		sign = -1
	}
	// 惰性弹出堆顶处于延迟删除表中的元素
	for pq.Len() > 0 && this.delayed[sign*pq.IntSlice[0]] > 0 {
		this.delayed[sign*pq.IntSlice[0]]--
		if this.delayed[sign*pq.IntSlice[0]] == 0 {
			delete(this.delayed, sign*pq.IntSlice[0])
		}
		heap.Pop(pq)
	}
}

func (this *MedianFinder) rebalance() {
	// 重平衡两堆元素数量，确保 smallSize 维持在 x
	if this.smallSize > this.x {
		heap.Push(&this.large, -heap.Pop(&this.small).(int))
		this.smallSize--
		this.largeSize++
		this.prune(&this.small)
	} else if this.smallSize < this.x && this.largeSize > 0 {
		heap.Push(&this.small, -heap.Pop(&this.large).(int))
		this.smallSize++
		this.largeSize--
		this.prune(&this.large)
	}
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

func getSubarrayBeauty(nums []int, k int, x int) []int {
	finder := Constructor(x)
	for _, num := range nums[:k] {
		if num < 0 {
			finder.AddNum(num)
		}
	}
	ans := []int{finder.Find()}
	for i := k; i < len(nums); i++ {
		if nums[i] < 0 {
			finder.AddNum(nums[i])
		}
		if nums[i-k] < 0 {
			finder.RemoveNum(nums[i-k])
		}
		ans = append(ans, finder.Find())
	}
	return ans
}