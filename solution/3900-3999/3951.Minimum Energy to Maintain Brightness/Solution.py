# ============================================================================
# 3951. 维持亮度的最小总能量 - 方法一：区间合并
#
# 【算法思路】
# 每个开启的灯泡最多照亮自身及左右相邻共 3 个位置，因此每个需要照明的单位时间至少要开启 ceil(brightness / 3) = (brightness + 2) / 3 个灯泡。
# 由于重叠时间区间只需满足一次照明要求，先将 intervals 按左端点排序并合并重叠区间，再将每个合并后区间覆盖的单位时间长度 (end - start + 1) 乘以单时刻最小能量并累加。
#
# 【图示推演】
# 示例：brightness = 5, intervals = [[6, 12]]
# 单时刻最少开启灯泡数：ceil(5 / 3) = (5 + 2) / 3 = 2
# 合并后区间：[6, 12]，覆盖时间点数 m = 12 - 6 + 1 = 7
# 总最小能量 = 2 * 7 = 14
#
# 【复杂度分析】
# 时间复杂度：O(m log m)，其中 m 为区间数组 intervals 的长度，主要耗时在排序。
# 空间复杂度：O(m)，用于存储合并后的区间列表。
# ============================================================================

class Solution:
    def minEnergy(self, n: int, brightness: int, intervals: list[list[int]]) -> int:
        # 排序并合并所有重叠的时间区间
        intervals.sort()
        merged = [intervals[0]]
        for x in intervals[1:]:
            if merged[-1][1] < x[0]:
                merged.append(x)
            else:
                merged[-1][1] = max(merged[-1][1], x[1])
        ans = 0
        for start, end in merged:
            m = end - start + 1
            # 按每单位时间 (brightness + 2) // 3 的最小能耗累加
            ans += (brightness + 2) // 3 * m
        return ans
