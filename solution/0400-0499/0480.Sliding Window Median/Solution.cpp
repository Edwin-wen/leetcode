// clang-format off
// ============================================================================
// 480. 滑动窗口中位数 - 方法一：双优先队列（对顶堆） + 延迟删除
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
// clang-format on

class MedianFinder {
public:
    MedianFinder(int k) {
        this->k = k;
    }

    void addNum(int num) {
        if (small.empty() || num <= small.top()) {
            small.push(num);
            ++smallSize;
        } else {
            large.push(num);
            ++largeSize;
        }
        reblance();
    }

    // 延迟删除：记录待删计数，扣除对应堆有效大小，若恰在堆顶则立即清理
    void removeNum(int num) {
        ++delayed[num];
        if (num <= small.top()) {
            --smallSize;
            if (num == small.top()) {
                prune(small);
            }
        } else {
            --largeSize;
            if (num == large.top()) {
                prune(large);
            }
        }
        reblance();
    }

    double findMedian() {
        return k & 1 ? small.top() : ((double) small.top() + large.top()) / 2.0;
    }

private:
    priority_queue<int> small;
    priority_queue<int, vector<int>, greater<int>> large;
    unordered_map<int, int> delayed;
    int smallSize = 0;
    int largeSize = 0;
    int k;

    template <typename T>
    // 持续弹出堆顶所有已被标记为延迟删除的过期元素
    void prune(T& pq) {
        while (!pq.empty() && delayed[pq.top()]) {
            if (--delayed[pq.top()] == 0) {
                delayed.erase(pq.top());
            }
            pq.pop();
        }
    }

    // 平衡两堆有效大小，使 small 始终等于 large 或比 large 多 1 个元素
    void reblance() {
        if (smallSize > largeSize + 1) {
            large.push(small.top());
            small.pop();
            --smallSize;
            ++largeSize;
            prune(small);
        } else if (smallSize < largeSize) {
            small.push(large.top());
            large.pop();
            ++smallSize;
            --largeSize;
            prune(large);
        }
    }
};

class Solution {
public:
    vector<double> medianSlidingWindow(vector<int>& nums, int k) {
        MedianFinder finder(k);
        for (int i = 0; i < k; ++i) {
            finder.addNum(nums[i]);
        }
        vector<double> ans = {finder.findMedian()};
        for (int i = k; i < nums.size(); ++i) {
            finder.addNum(nums[i]);
            finder.removeNum(nums[i - k]);
            ans.push_back(finder.findMedian());
        }
        return ans;
    }
};