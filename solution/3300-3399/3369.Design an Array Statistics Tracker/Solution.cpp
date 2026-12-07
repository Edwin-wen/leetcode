// clang-format off
// ============================================================================
// 3369. 设计数组统计跟踪器 - 方法一：队列 + 哈希表 + 有序结构
// 【算法思路】
// 使用先进先出队列 q 维护元素添加顺序以支持 O(1) 删除最早元素，同时用总和 s 支持 O(1) 计算均值，用哈希表 cnt 统计每个数的出现频次。
// 用有序结构维护所有元素以支持 O(1) 或 O(log n) 查询中位数（偶数个时取较大者），再用按 (-频次, 数值) 排序的有序集合维护众数，每次频次变化时先删旧二元组再插新二元组。
// 【图示推演】
// 操作序列: add(4), add(4), add(2), add(3)
// 队列 q: [4, 4, 2, 3], 总和 s=13 -> getMean() = 13 / 4 = 3
// 有序元素: [2, 3, 4, 4] -> getMedian() 取索引 4/2=2 -> 4
// 频次有序集: [(-2, 4), (-1, 2), (-1, 3)] -> getMode() = 4
// removeFirst() 移除 4 -> 频次集变为 [(-1, 2), (-1, 3), (-1, 4)] -> getMode() = 2
// 【复杂度分析】
// 时间复杂度：addNumber / removeFirstAddedNumber 为 O(log n)，getMean / getMedian / getMode 为 O(1)。空间复杂度：O(n)。
//
// 【语言实现说明】
// 本 C++ 实现用对顶堆（大顶堆 small + 小顶堆 large）配合延迟删除哈希表 delayed 维护中位数，用 std::set<pair<int,int>> 按 (-频次, 数值) 维护众数。
// ============================================================================
// clang-format on

class MedianFinder {
public:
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

    // 延迟删除：记录待删计数，若恰好在堆顶则立即清理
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

    int findMedian() {
        return smallSize == largeSize ? large.top() : small.top();
    }

private:
    priority_queue<int> small;
    priority_queue<int, vector<int>, greater<int>> large;
    unordered_map<int, int> delayed;
    int smallSize = 0;
    int largeSize = 0;

    template <typename T>
    // 循环弹出堆顶已被标记延迟删除的元素
    void prune(T& pq) {
        while (!pq.empty() && delayed[pq.top()]) {
            if (--delayed[pq.top()] == 0) {
                delayed.erase(pq.top());
            }
            pq.pop();
        }
    }

    // 维持 smallSize == largeSize 或 largeSize + 1 的堆平衡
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

class StatisticsTracker {
private:
    queue<int> q;
    long long s = 0;
    unordered_map<int, int> cnt;
    MedianFinder medianFinder;
    set<pair<int, int>> ts;

public:
    StatisticsTracker() {}

    void addNumber(int number) {
        q.push(number);
        s += number;
        // 更新频次前先从有序集合移除旧 (-频次, 数值) 记录，更新后再插入
        ts.erase({-cnt[number], number});
        cnt[number]++;
        medianFinder.addNum(number);
        ts.insert({-cnt[number], number});
    }

    void removeFirstAddedNumber() {
        int number = q.front();
        q.pop();
        s -= number;
        ts.erase({-cnt[number], number});
        cnt[number]--;
        if (cnt[number] > 0) {
            ts.insert({-cnt[number], number});
        }
        medianFinder.removeNum(number);
    }

    int getMean() {
        return static_cast<int>(s / q.size());
    }

    int getMedian() {
        return medianFinder.findMedian();
    }

    int getMode() {
        return ts.begin()->second;
    }
};
