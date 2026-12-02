// clang-format off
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
// clang-format on

class MedianFinder {
public:
    MedianFinder() {
    }

    void addNum(int num) {
        // 先入大根堆 maxQ 再将其堆顶移入小根堆 minQ，保证较小半区始终 <= 较大半区
        maxQ.push(num);
        minQ.push(maxQ.top());
        maxQ.pop();

        // 若 minQ 比 maxQ 多出超过 1 个元素，将 minQ 堆顶倒回 maxQ 以维持平衡
        if (minQ.size() > maxQ.size() + 1) {
            maxQ.push(minQ.top());
            minQ.pop();
        }
    }

    double findMedian() {
        // 总数为偶数时取两堆顶平均值；为奇数时 minQ 多一个元素，直接返回其堆顶
        return minQ.size() == maxQ.size() ? (minQ.top() + maxQ.top()) / 2.0 : minQ.top();
    }

private:
    priority_queue<int> maxQ;
    priority_queue<int, vector<int>, greater<int>> minQ;
};

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder* obj = new MedianFinder();
 * obj->addNum(num);
 * double param_2 = obj->findMedian();
 */
