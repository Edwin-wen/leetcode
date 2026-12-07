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

var MedianFinder = function () {
    this.minQ = new MinPriorityQueue();
    this.maxQ = new MaxPriorityQueue();
};

/**
 * @param {number} num
 * @return {void}
 */
MedianFinder.prototype.addNum = function (num) {
    // 先入大顶堆并把其堆顶转入小顶堆，保证两堆值域分界正确
    this.maxQ.enqueue(num);
    this.minQ.enqueue(this.maxQ.dequeue());
    // 小顶堆尺寸超出大顶堆超过 1 时，向大顶堆回退一个元素
    if (this.minQ.size() - this.maxQ.size() > 1) {
        this.maxQ.enqueue(this.minQ.dequeue());
    }
};

/**
 * @return {number}
 */
MedianFinder.prototype.findMedian = function () {
    // 两堆相等时取均值，否则取小顶堆堆顶
    if (this.minQ.size() === this.maxQ.size()) {
        return (this.minQ.front() + this.maxQ.front()) / 2;
    }
    return this.minQ.front();
};

/**
 * Your MedianFinder object will be instantiated and called as such:
 * var obj = new MedianFinder()
 * obj.addNum(num)
 * var param_2 = obj.findMedian()
 */
