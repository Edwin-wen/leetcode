// ============================================================================
// 295. 数据流的中位数 - 方法一：大小根堆（对顶堆）
//
// 【题目描述】
// 中位数是有序整数列表中的中间值。如果列表的大小是偶数，则没有中间值，中位数是两个中间值的平均值。
//
// - 例如 arr = [2,3,4] 的中位数是 3 。
//
// - 例如 arr = [2,3] 的中位数是 (2 + 3) / 2 = 2.5 。
//
// 实现 MedianFinder 类:
//
// -
//
// MedianFinder() 初始化 MedianFinder 对象。
//
// -
//
// void addNum(int num) 将数据流中的整数 num 添加到数据结构中。
//
// -
//
// double findMedian() 返回到目前为止所有元素的中位数。与实际答案相差 10^-5 以内的答案将被接受。
//
// 示例 1：
//
// 输入
// ["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
// [[], [1], [2], [], [3], []]
// 输出
// [null, null, null, 1.5, null, 2.0]
//
// 解释
// MedianFinder medianFinder = new MedianFinder();
// medianFinder.addNum(1); // arr = [1]
// medianFinder.addNum(2); // arr = [1, 2]
// medianFinder.findMedian(); // 返回 1.5 ((1 + 2) / 2)
// medianFinder.addNum(3); // arr[1, 2, 3]
// medianFinder.findMedian(); // return 2.0
//
// 提示:
//
// - -10^5 <= num <= 10^5
//
// - 在调用 findMedian 之前，数据结构中至少有一个元素
//
// - 最多 5 * 10^4 次调用 addNum 和 findMedian
//
// 【算法思路】
// 为了在动态插入数据时快速求中位数，将已读入的有序数据流平均拆分成两半：
// - 大根堆 maxQ 保存较小的一半元素，堆顶为左半部分最大值；
// - 小根堆 minQ 保存较大的一半元素，堆顶为右半部分最小值。
// 维护两堆大小关系：始终使 minQ 的元素个数等于 maxQ，或比 maxQ 多 1（部分实现如 Swift 版令 maxQ 比 minQ 至多多 1）。
// 插入新数 num 时，先放入 maxQ 筛选出最大者再转移至 minQ，确保 maxQ 所有元素 <= minQ 所有元素；若 minQ 元素过多则再倒回一个堆顶至 maxQ。
// 查询中位数时，两堆等长则取两堆顶均值，否则取元素较多一侧的堆顶即可。
//
// 【图示推演】
// 示例：依次插入 1, 2, 3（约定 minQ.size >= maxQ.size 且差值 <= 1）
// addNum(1): maxQ=[1] -> 转移至 minQ -> maxQ=[], minQ=[1]  -> findMedian() = 1.0
// addNum(2): maxQ=[2] -> 转移2至minQ -> minQ=[1,2] 过多 -> 弹1回maxQ -> maxQ=[1], minQ=[2]
//            findMedian() = (1 + 2) / 2 = 1.5
// addNum(3): maxQ=[3,1] -> 弹3至minQ -> maxQ=[1], minQ=[2,3] -> findMedian() = 2.0
//
// 【复杂度分析】
// - 时间复杂度：addNum 为 O(log n)，findMedian 为 O(1)，其中 n 为当前数据流元素总数。
// - 空间复杂度：O(n)，两个优先队列合计存储所有已插入元素。
// ============================================================================

type MedianFinder struct {
	minq hp
	maxq hp
}

func Constructor() MedianFinder {
	return MedianFinder{hp{}, hp{}}
}

func (this *MedianFinder) AddNum(num int) {
	minq, maxq := &this.minq, &this.maxq
	// Go 标准库仅提供小根堆，maxq 存入相反数 -num 以模拟大根堆
	heap.Push(maxq, -num)
	heap.Push(minq, -heap.Pop(maxq).(int))
	// 若小根堆比大根堆多超过 1 个元素，将小根堆顶取负后移回大根堆
	if minq.Len()-maxq.Len() > 1 {
		heap.Push(maxq, -heap.Pop(minq).(int))
	}
}

func (this *MedianFinder) FindMedian() float64 {
	minq, maxq := this.minq, this.maxq
	if minq.Len() == maxq.Len() {
		// maxq 中存储的是相反数，故两堆顶相加需写成 minq[0] - maxq[0]
		return float64(minq.IntSlice[0]-maxq.IntSlice[0]) / 2
	}
	return float64(minq.IntSlice[0])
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

/**
 * Your MedianFinder object will be instantiated and called as such:
 * obj := Constructor();
 * obj.AddNum(num);
 * param_2 := obj.FindMedian();
 */
