# ============================================================================
# 759. 员工空闲时间 - 方法一：区间合并
# 【算法思路】
# 所有员工共同的空闲时间，恰好是「全体员工忙碌时间并集」之间的空隙。因此无需关心区间属于哪位员工，直接将 schedule 摊平为一个一维区间列表。
# 将所有忙碌区间按起点升序（起点相同时按终点升序）排序，然后线性扫描合并所有重叠或相接的区间。最后遍历合并后的不相交区间列表，相邻两段之间的 [a.end, b.start] 即为所有员工共同的正长度空闲时间。
# 【图示推演】
# 以 schedule = [[[1,2],[5,6]], [[1,3]], [[4,10]]] 为例：
#   1. 摊平并排序：[1,2], [1,3], [4,10], [5,6]
#   2. 区间合并  ：[1,2] 与 [1,3] 合并为 [1,3]；[4,10] 与 [5,6] 合并为 [4,10]
#   3. 提取空隙  ：[1,3] 与 [4,10] 之间得到共同空闲时间 [3, 4]。
# 【复杂度分析】
# 时间复杂度：O(N log N)，其中 N 为所有员工的工作时间区间总数，瓶颈在于排序。
# 空间复杂度：O(N)，用于存储摊平后的区间列表与合并结果。
# ============================================================================

"""
# Definition for an Interval.
class Interval:
    def __init__(self, start: int = None, end: int = None):
        self.start = start
        self.end = end
"""


class Solution:
    def employeeFreeTime(self, schedule: "[[Interval]]") -> "[Interval]":
        intervals = []
        for e in schedule:
            intervals.extend(e)
        # 将全部忙碌区间按起点和终点升序排列
        intervals.sort(key=lambda x: (x.start, x.end))
        merged = [intervals[0]]
        for x in intervals[1:]:
            # 不重叠则追加新段，否则合并更新右端点
            if merged[-1].end < x.start:
                merged.append(x)
            else:
                merged[-1].end = max(merged[-1].end, x.end)
        ans = []
        # 相邻两忙碌段之间的间隔即共同空闲时间
        for a, b in pairwise(merged):
            ans.append(Interval(a.end, b.start))
        return ans
