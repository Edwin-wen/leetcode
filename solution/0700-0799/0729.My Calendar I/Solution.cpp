// clang-format off
// ============================================================================
// 729. 我的日程安排表 I - 方法一：有序集合（红黑树 / 有序映射）
//
// 【算法思路】
// 利用有序映射存储互不重叠的半开区间 [startTime, endTime)，以结束时间 endTime 为键、开始时间 startTime 为值。
// 由于所有已预订区间互不相交且按 endTime 递增排列，新区间 [start, end) 若与已有区间重叠，必与「第一个满足 existing_end > start 的区间」重叠。
// 因此查询严格大于 startTime 的最小键（即 lower_bound(startTime + 1) 或 higher(startTime)）；若存在且其对应的 start < endTime，则发生冲突返回 false；否则插入并返回 true。
//
// 【图示推演】
// 初始有序映射 m (end -> start): {}
// 1. book(10, 20): 查找 end > 10 无结果 -> 插入 {20: 10}, 返回 true
// 2. book(15, 25): 查找 end > 15 得 [10, 20), 因 10 < 25 存在交集 [15, 20) -> 返回 false
// 3. book(20, 30): 查找 end > 20 无结果（半开区间允许端点 20 相接）-> 插入 {30: 20}, 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(n log n)（单次 book 为 O(log n)），空间复杂度 O(n)，其中 n 为成功预订的日程数量。
// ============================================================================
// clang-format on

class MyCalendar {
public:
    MyCalendar() {
    }

    bool book(int startTime, int endTime) {
        // 查找第一个结束时间严格大于 startTime 的日程
        auto e = m.lower_bound(startTime + 1);
        // 若该日程的开始时间早于新日程结束时间，则两半开区间相交
        if (e != m.end() && e->second < endTime) {
            return false;
        }
        // 无冲突则以 endTime 为键、startTime 为值写入有序映射
        m[endTime] = startTime;
        return true;
    }

private:
    map<int, int> m;
};

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar* obj = new MyCalendar();
 * bool param_1 = obj->book(startTime,endTime);
 */
