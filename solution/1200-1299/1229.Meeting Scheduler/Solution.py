# ============================================================================
# 1229. 安排会议日程 - 方法一：排序 + 双指针
#
# 【算法思路】
# 将两人的空闲区间分别按开始时间升序排序，使用双指针 i、j 同步扫描两个有序区间列表。
# 当前两段区间的交集为 [max(start1, start2), min(end1, end2)]；若交集长度 >= duration，由于区间按时间递增，该交集起点即为最早可行会议起点，直接返回 [start, start + duration]。
# 否则结束时间较早的区间不可能再与对方后续区间产生更长的有效交集，将对应指针右移一位，继续比较直到找到答案或任一列表遍历结束。
#
# 【图示推演】
# slots1 = [[10,50],[60,120],[140,210]], slots2 = [[0,15],[60,70]], duration = 8
# i=0 [10,50], j=0 [0,15]  -> 交集 [10,15], 长度 5 < 8, end2(15) < end1(50) -> j++
# i=0 [10,50], j=1 [60,70] -> 交集 [60,50], 长度 -10 < 8, end1(50) < end2(70) -> i++
# i=1 [60,120], j=1 [60,70]-> 交集 [60,70], 长度 10 >= 8 -> 返回 [60, 68]
#
# 【复杂度分析】
# 时间复杂度：O(m log m + n log n)，排序开销占主导，双指针扫描为 O(m + n)。
# 空间复杂度：O(log m + log n)，为排序所需的递归栈空间。
# ============================================================================

class Solution:
    def minAvailableDuration(
        self, slots1: list[list[int]], slots2: list[list[int]], duration: int
    ) -> list[int]:
        # 按区间起点升序排序两个空闲时间列表
        slots1.sort()
        slots2.sort()
        m, n = len(slots1), len(slots2)
        i = j = 0
        while i < m and j < n:
            # 计算当前两段区间的交集起止时间
            start = max(slots1[i][0], slots2[j][0])
            end = min(slots1[i][1], slots2[j][1])
            # 交集长度达到 duration，直接返回最早会议区间
            if end - start >= duration:
                return [start, start + duration]
            # 右移结束时间较早的区间指针
            if slots1[i][1] < slots2[j][1]:
                i += 1
            else:
                j += 1
        return []
