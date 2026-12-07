# ============================================================================
# 3218. 切蛋糕的最小总开销 I - 方法一：贪心 + 双指针
# 【算法思路】
# 每次横切需要切穿当前所有的竖直分段（共 v 块），开销为 horizontalCut[i] * v，并使水平分段数 h 加一；每次纵切需要切穿当前所有的水平分段（共 h 块），开销为 verticalCut[j] * h，并使 v 加一。
# 越晚切所乘的块数越多，因此按贪心策略应当优先切单价更高的切割线：将两数组降序排列后用双指针每次选择当前更大的开销进行切割。
# 【图示推演】
# 以 m=3, n=2, H=[3,1], V=[5]（已降序）为例，初始 h=1, v=1：
# 1) V[0]=5 > H[0]=3 -> 纵切：ans += 5*1 = 5, v=2
# 2) H[0]=3 -> 横切：ans += 3*2 = 11, h=2
# 3) H[1]=1 -> 横切：ans += 1*2 = 13, h=3，返回 13。
# 【复杂度分析】
# 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。
# ============================================================================

class Solution:
    def minimumCost(
        self, m: int, n: int, horizontalCut: list[int], verticalCut: list[int]
    ) -> int:
        # 降序排列横切与纵切费用数组
        horizontalCut.sort(reverse=True)
        verticalCut.sort(reverse=True)
        ans = i = j = 0
        h = v = 1
        while i < m - 1 or j < n - 1:
            # 每次贪心选择当前开销更大的切割线
            if j == n - 1 or (i < m - 1 and horizontalCut[i] > verticalCut[j]):
                # 累加横切总开销 horizontalCut[i] * v 并更新 h
                ans += horizontalCut[i] * v
                h, i = h + 1, i + 1
            else:
                ans += verticalCut[j] * h
                v, j = v + 1, j + 1
        return ans
