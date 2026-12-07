// clang-format off
// ============================================================================
// 759. 员工空闲时间 - 方法一：区间合并
// 【题目描述】
// 给定员工的 schedule 列表，表示每个员工的工作时间。
//
// 每个员工都有一个非重叠的时间段 Intervals 列表，这些时间段已经排好序。
//
// 返回表示 所有 员工的 共同，正数长度的空闲时间 的有限时间段的列表，同样需要排好序。
//
// 示例 1：
//
// 输入：schedule = [[[1,2],[5,6]],[[1,3]],[[4,10]]]
// 输出：[[3,4]]
// 解释：
// 共有 3 个员工，并且所有共同的
// 空间时间段是 [-inf, 1], [3, 4], [10, inf]。
// 我们去除所有包含 inf 的时间段，因为它们不是有限的时间段。
//
// 示例 2：
//
// 输入：schedule = [[[1,3],[6,7]],[[2,4]],[[2,5],[9,12]]]
// 输出：[[5,6],[7,9]]
//
// （尽管我们用 [x, y] 的形式表示 Intervals ，内部的对象是 Intervals 而不是列表或数组。例如，schedule[0][0].start = 1, schedule[0][0].end = 2，并且 schedule[0][0][0] 是未定义的）
//
// 而且，答案中不包含 [5, 5] ，因为长度为 0。
//
// 注：
//
// - schedule 和 schedule[i] 为长度范围在 [1, 50]的列表。
//
// - 0 <= schedule[i].start < schedule[i].end <= 10^8。
//
// 注：输入类型于 2019 年 4 月 15 日 改变。请重置为默认代码的定义以获取新方法。
//
// 【算法思路】
// 所有员工共同的空闲时间，恰好是「全体员工忙碌时间并集」之间的空隙。因此无需关心区间属于哪位员工，直接将 schedule 摊平为一个一维区间列表。
// 将所有忙碌区间按起点升序（起点相同时按终点升序）排序，然后线性扫描合并所有重叠或相接的区间。最后遍历合并后的不相交区间列表，相邻两段之间的 [a.end, b.start] 即为所有员工共同的正长度空闲时间。
// 【图示推演】
// 以 schedule = [[[1,2],[5,6]], [[1,3]], [[4,10]]] 为例：
//   1. 摊平并排序：[1,2], [1,3], [4,10], [5,6]
//   2. 区间合并  ：[1,2] 与 [1,3] 合并为 [1,3]；[4,10] 与 [5,6] 合并为 [4,10]
//   3. 提取空隙  ：[1,3] 与 [4,10] 之间得到共同空闲时间 [3, 4]。
// 【复杂度分析】
// 时间复杂度：O(N log N)，其中 N 为所有员工的工作时间区间总数，瓶颈在于排序。
// 空间复杂度：O(N)，用于存储摊平后的区间列表与合并结果。
// ============================================================================
// clang-format on

/*
// Definition for an Interval.
class Interval {
public:
    int start;
    int end;

    Interval() {}

    Interval(int _start, int _end) {
        start = _start;
        end = _end;
    }
};
*/

class Solution {
public:
    vector<Interval> employeeFreeTime(vector<vector<Interval>> schedule) {
        vector<Interval> intervals;
        // 将所有员工的忙碌区间摊平到同一列表中
        for (auto& e : schedule) {
            intervals.insert(intervals.end(), e.begin(), e.end());
        }

        // 按区间左端点升序、右端点升序排序
        sort(intervals.begin(), intervals.end(), [](const Interval& a, const Interval& b) {
            if (a.start == b.start) return a.end < b.end;
            return a.start < b.start;
        });

        vector<Interval> merged;
        merged.push_back(intervals[0]);
        for (int i = 1; i < intervals.size(); ++i) {
            auto& last = merged.back();
            auto& cur = intervals[i];
            // 与上一段无重叠则开启新段，否则扩展右端点
            if (last.end < cur.start) {
                merged.push_back(cur);
            } else {
                last.end = max(last.end, cur.end);
            }
        }

        vector<Interval> ans;
        for (int i = 1; i < merged.size(); ++i) {
            auto& a = merged[i - 1];
            auto& b = merged[i];
            // 相邻合并段之间的空隙即全体共同空闲时间
            ans.emplace_back(a.end, b.start);
        }

        return ans;
    }
};
