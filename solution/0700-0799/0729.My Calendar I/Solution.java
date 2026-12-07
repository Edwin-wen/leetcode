// clang-format off
// ============================================================================
// 729. 我的日程安排表 I - 方法一：有序集合（红黑树 / 有序映射）
//
// 【题目描述】
// 实现一个 MyCalendar 类来存放你的日程安排。如果要添加的日程安排不会造成 重复预订 ，则可以存储这个新的日程安排。
//
// 当两个日程安排有一些时间上的交叉时（例如两个日程安排都在同一时间内），就会产生 重复预订 。
//
// 日程可以用一对整数 startTime 和 endTime 表示，这里的时间是半开区间，即 [startTime, endTime), 实数 x 的范围为， startTime <= x < endTime 。
//
// 实现 MyCalendar 类：
//
// - MyCalendar() 初始化日历对象。
//
// - boolean book(int startTime, int endTime) 如果可以将日程安排成功添加到日历中而不会导致重复预订，返回 true 。否则，返回 false 并且不要将该日程安排添加到日历中。
//
// 示例：
//
// 输入：
// ["MyCalendar", "book", "book", "book"]
// [[], [10, 20], [15, 25], [20, 30]]
// 输出：
// [null, true, false, true]
//
// 解释：
// MyCalendar myCalendar = new MyCalendar();
// myCalendar.book(10, 20); // return True
// myCalendar.book(15, 25); // return False ，这个日程安排不能添加到日历中，因为时间 15 已经被另一个日程安排预订了。
// myCalendar.book(20, 30); // return True ，这个日程安排可以添加到日历中，因为第一个日程安排预订的每个时间都小于 20 ，且不包含时间 20 。
//
// 提示：
//
// - 0 <= start < end <= 10^9
//
// - 每个测试用例，调用 book 方法的次数最多不超过 1000 次。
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
    private final TreeMap<Integer, Integer> tm = new TreeMap<>();

    public MyCalendar() {
    }

    public boolean book(int startTime, int endTime) {
        // 在 TreeMap 中查找键严格大于 startTime 的最小条目
        var e = tm.ceilingEntry(startTime + 1);
        // 若该区间的 start < endTime，说明存在重叠时间段
        if (e != null && e.getValue() < endTime) {
            return false;
        }
        // 未冲突则登记新区间 (endTime -> startTime)
        tm.put(endTime, startTime);
        return true;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */
