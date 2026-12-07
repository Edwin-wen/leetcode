# ============================================================================
# 3219. 切蛋糕的最小总开销 II - 方法一：贪心 + 双指针
# 【算法思路】
# 与「切蛋糕 I」策略完全相同，但数据规模扩大至 m, n <= 10^5，总开销可能超过 32 位整数范围，需使用 64 位整数累加。
# 将 horizontalCut 与 verticalCut 降序排列，双指针每次贪心选择当前开销更大的切割线：横切乘以当前竖直块数 v 并令 h++，纵切乘以当前水平块数 h 并令 v++。
# 【图示推演】
# 以 m=3, n=2, H=[3,1], V=[5]（已降序）为例，初始 h=1, v=1：
# 1) 选 V[0]=5 纵切：ans += 5*1 = 5, v=2
# 2) 选 H[0]=3 横切：ans += 3*2 = 11, h=2
# 3) 选 H[1]=1 横切：ans += 1*2 = 13, h=3，最终总开销 13。
# 【复杂度分析】
# 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。
# ============================================================================

class Solution:
    def minimumCost(
        self, m: int, n: int, horizontalCut: list[int], verticalCut: list[int]
    ) -> int:
        # 降序排列两个开销数组以便贪心选取
        horizontalCut.sort(reverse=True)
        verticalCut.sort(reverse=True)
        ans = i = j = 0
        h = v = 1
        while i < m - 1 or j < n - 1:
            # 每次选择当前开销更大的切割线
            if j == n - 1 or (i < m - 1 and horizontalCut[i] > verticalCut[j]):
                # 横切费用乘以当前竖直块数 v 并更新 h
                ans += horizontalCut[i] * v
                h, i = h + 1, i + 1
            else:
                ans += verticalCut[j] * h
                v, j = v + 1, j + 1
        return ans
