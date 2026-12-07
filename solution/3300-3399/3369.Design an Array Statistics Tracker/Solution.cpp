// clang-format off
// ============================================================================
// 3369. 设计数组统计跟踪器 - 方法一：队列 + 哈希表 + 有序结构
// 【题目描述】
// 设计一个数据结构来跟踪它其中的值，并回答一些有关其平均值、中位数和众数的询问。
//
// 实现 StatisticsTracker 类。
//
// - StatisticsTracker()：用空数组初始化 StatisticsTracker 对象。
//
// - void addNumber(int number)：将 number 添加到数据结构中。
//
// - void removeFirstAddedNumber()：从数据结构删除最早添加的数字。
//
// - int getMean()：返回数据结构中数字向下取整的 平均值。
//
// - int getMedian()：返回数据结构中数字的 中位数。
//
// - int getMode()：返回数据结构中数字的 众数。如果有多个众数，返回最小的那个。
//
// 注意：
//
// - 数组的 平均值 是所有值的和除以数组中值的数量。
//
// - 数组的 中位数 是在非递减顺序排序后数组的中间元素。如果中位数有两个选择，则取两个值中较大的一个。
//
// - 数组的 众数 是数组中出现次数最多的元素。
//
// 示例 1：
//
// 输入：
//
// ["StatisticsTracker", "addNumber", "addNumber", "addNumber", "addNumber", "getMean", "getMedian", "getMode", "removeFirstAddedNumber", "getMode"]
//
// [[], [4], [4], [2], [3], [], [], [], [], []]
//
// 输出：
//
// [null, null, null, null, null, 3, 4, 4, null, 2]
//
// 解释：
//
// StatisticsTracker statisticsTracker = new StatisticsTracker();
//
// statisticsTracker.addNumber(4); // 现在数据结构中有 [4]
//
// statisticsTracker.addNumber(4); // 现在数据结构中有 [4, 4]
//
// statisticsTracker.addNumber(2); // 现在数据结构中有 [4, 4, 2]
//
// statisticsTracker.addNumber(3); // 现在数据结构中有 [4, 4, 2, 3]
//
// statisticsTracker.getMean(); // return 3
//
// statisticsTracker.getMedian(); // return 4
//
// statisticsTracker.getMode(); // return 4
//
// statisticsTracker.removeFirstAddedNumber(); // 现在数据结构中有 [4, 2, 3]
//
// statisticsTracker.getMode(); // return 2
//
// 示例 2：
//
// 输入：
//
// ["StatisticsTracker", "addNumber", "addNumber", "getMean", "removeFirstAddedNumber", "addNumber", "addNumber", "removeFirstAddedNumber", "getMedian", "addNumber", "getMode"]
//
// [[], [9], [5], [], [], [5], [6], [], [], [8], []]
//
// 输出：
//
// [null, null, null, 7, null, null, null, null, 6, null, 5]
//
// 解释：
//
// StatisticsTracker statisticsTracker = new StatisticsTracker();
//
// statisticsTracker.addNumber(9); // 现在数据结构中有 [9]
//
// statisticsTracker.addNumber(5); // 现在数据结构中有 [9, 5]
//
// statisticsTracker.getMean(); // return 7
//
// statisticsTracker.removeFirstAddedNumber(); // 现在数据结构中有 [5]
//
// statisticsTracker.addNumber(5); // 现在数据结构中有 [5, 5]
//
// statisticsTracker.addNumber(6); // 现在数据结构中有 [5, 5, 6]
//
// statisticsTracker.removeFirstAddedNumber(); // 现在数据结构中有 [5, 6]
//
// statisticsTracker.getMedian(); // return 6
//
// statisticsTracker.addNumber(8); // 现在数据结构中有 [5, 6, 8]
//
// statisticsTracker.getMode(); // return 5
//
// 提示：
//
// - 1 <= number <= 10^9
//
// - addNumber，removeFirstAddedNumber，getMean，getMedian 和 getMode 的总调用次数最多为 10^5。
//
// - removeFirstAddedNumber，getMean，getMedian 和 getMode 只会在数据结构中至少有一个元素时被调用。
//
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
