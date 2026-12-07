// clang-format off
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