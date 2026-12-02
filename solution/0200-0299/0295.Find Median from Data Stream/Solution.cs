// ============================================================================
// 295. 数据流的中位数 - 方法一：大小根堆（对顶堆）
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

public class MedianFinder {
    private PriorityQueue<int, int> minQ = new PriorityQueue<int, int>();
    private PriorityQueue<int, int> maxQ = new PriorityQueue<int, int>(Comparer<int>.Create((a, b) => b.CompareTo(a)));

    public MedianFinder() {

    }

    public void AddNum(int num) {
        // 先入大根堆再弹出最大值送入小根堆，维护两堆值域有序划分
        maxQ.Enqueue(num, num);
        minQ.Enqueue(maxQ.Peek(), maxQ.Dequeue());
        // 保持小根堆元素数至多比大根堆多 1
        if (minQ.Count > maxQ.Count + 1) {
            maxQ.Enqueue(minQ.Peek(), minQ.Dequeue());
        }
    }

    public double FindMedian() {
        // 元素总数偶数取两堆顶均值，奇数取小根堆顶
        return minQ.Count == maxQ.Count ? (minQ.Peek() + maxQ.Peek()) / 2.0 : minQ.Peek();
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.AddNum(num);
 * double param_2 = obj.FindMedian();
 */
