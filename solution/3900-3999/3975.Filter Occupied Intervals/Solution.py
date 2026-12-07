# ============================================================================
# 3975. 筛选忙碌区间 - 方法一：区间合并
# 【算法思路】
# 先将所有忙碌区间按左端点升序排序，再合并重叠或相接的区间（由于区间包含整数端点，当 last[1] + 1 >= cur[0] 时即可合并），得到互不重叠且按升序排列的忙碌区间集合 busy。
# 随后遍历 busy 中的每个区间 [s, e]，从中移除空闲区间 [freeStart, freeEnd]：若无交集则完整保留；若有交集，则分别保留左侧剩余部分 [s, freeStart - 1]（当 s < freeStart）和右侧剩余部分 [freeEnd + 1, e]（当 e > freeEnd）。
# 【图示推演】
# 示例：occupiedIntervals = [[2,6],[4,8],[10,10],[10,12],[14,16]], free = [7, 11]
# 1. 排序并合并重叠/相接区间：
#    [2,6] + [4,8] -> [2,8]；[10,10] + [10,12] -> [10,12]；[14,16] 独立
#    得到 busy = [[2,8], [10,12], [14,16]]
# 2. 移除空闲区间 [7, 11]：
#    [2,8]   左侧保留 [2,6]，右侧无剩余 -> [2,6]
#    [10,12] 左侧无剩余，右侧保留 [12,12] -> [12,12]
#    [14,16] 与 [7,11] 无交集 -> [14,16]
# 最终返回 [[2,6], [12,12], [14,16]]。
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组 occupiedIntervals 的长度。
# ============================================================================

class Solution:
    def filterOccupiedIntervals(
        self, occupiedIntervals: list[list[int]], freeStart: int, freeEnd: int
    ) -> list[list[int]]:
        # 按左端点升序排序忙碌区间
        occupiedIntervals.sort(key=lambda x: x[0])
        busy = [occupiedIntervals[0]]
        for interval in occupiedIntervals[1:]:
            # 若与上一区间不重叠也不相接，则新增忙碌区间
            if busy[-1][1] + 1 < interval[0]:
                busy.append(interval)
            else:
                # 否则合并区间，更新右端点最大值
                busy[-1][1] = max(busy[-1][1], interval[1])
        ans = []
        for interval in busy:
            # 与空闲区间无交集时直接保留
            if interval[1] < freeStart or freeEnd < interval[0]:
                ans.append(interval)
            else:
                # 保留落在 freeStart 左侧的忙碌段
                if interval[0] < freeStart:
                    ans.append([interval[0], freeStart - 1])
                # 保留落在 freeEnd 右侧的忙碌段
                if interval[1] > freeEnd:
                    ans.append([freeEnd + 1, interval[1]])
        return ans
