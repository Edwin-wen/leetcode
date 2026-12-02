# ============================================================================
# 1465. 切割后面积最大的蛋糕 - 方法一：排序
# 【算法思路】
# 水平切口与竖直切口将蛋糕划分成独立网格，最大块的面积必然等于最大相邻水平间距与最大相邻竖直间距的乘积。
# 分别对水平和竖直切口排序，并补齐边界 0 与 h、w（或单独比较首尾边界差），求得两个方向的最大间隔后相乘并对 10^9 + 7 取模。
# 【图示推演】
# h = 5, w = 4, horizontalCuts = [1, 2, 4], verticalCuts = [1, 3]
# 水平补边界排序: [0, 1, 2, 4, 5] -> 相邻差 [1, 1, 2, 1] -> 最大高 x = 2
# 竖直补边界排序: [0, 1, 3, 4]    -> 相邻差 [1, 2, 1]    -> 最大宽 y = 2
# 最大面积 = (2 * 2) % (10^9 + 7) = 4
# 【复杂度分析】
# 时间复杂度：O(m log m + n log n)，空间复杂度：O(log m + log n)，其中 m、n 为两数组长度。
# ============================================================================

class Solution:
    def maxArea(
        self, h: int, w: int, horizontalCuts: list[int], verticalCuts: list[int]
    ) -> int:
        # 补入边界 0 和 h 以便统一用 pairwise 计算相邻间距
        horizontalCuts.extend([0, h])
        verticalCuts.extend([0, w])
        horizontalCuts.sort()
        verticalCuts.sort()
        # 计算水平方向相邻切口的最大间隔
        x = max(b - a for a, b in pairwise(horizontalCuts))
        y = max(b - a for a, b in pairwise(verticalCuts))
        return (x * y) % (10**9 + 7)
