# ============================================================================
# 2866. 美丽塔 II - 方法一：动态规划 + 单调栈
#
# 【算法思路】
# 枚举每座塔 i 作为山脉峰顶，左侧需单调非递减、右侧需单调非递增。
# 用单调栈预处理 left[i]（左侧首个严格小于或小于等于 maxHeights[i] 的下标）和 right[i]（右侧首个小于等于 maxHeights[i] 的下标）。
# 动态规划定义 f[i] 为前 i+1 座塔以 i 为峰顶的最大高度和，g[i] 为后 n-i 座塔以 i 为峰顶的最大高度和，答案为 max(f[i] + g[i] - maxHeights[i])。
#
# 【图示推演】
# 示例：maxHeights = [5, 3, 4, 1, 1]
# left  = [-1, -1,  1, -1,  3]   right = [1, 3, 3, 4, 5]
# f[0]=5, f[1]=3*2=6, f[2]=6+4=10, f[3]=1*4=4, f[4]=4+1=5
# g[4]=1, g[3]=2, g[2]=4+2=6, g[1]=3*2+2=8, g[0]=5+8=13
# f[i]+g[i]-h[i] = [13, 11, 12, 5, 5] => 最大值 13
#
# 【复杂度分析】
# - 时间复杂度 O(n)，每个元素最多入栈出栈一次，DP 线性扫描。
# - 空间复杂度 O(n)，用于存储单调栈、左右边界及 DP 数组。
# ============================================================================

class Solution:
    def maximumSumOfHeights(self, maxHeights: list[int]) -> int:
        n = len(maxHeights)
        stk = []
        left = [-1] * n
        for i, x in enumerate(maxHeights):
            # 维护单调递增栈，找左侧第一个小于等于 x 的位置
            while stk and maxHeights[stk[-1]] > x:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        right = [n] * n
        for i in range(n - 1, -1, -1):
            x = maxHeights[i]
            # 从右向左维护单调递增栈，找右侧第一个小于 x 的位置
            while stk and maxHeights[stk[-1]] >= x:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)
        f = [0] * n
        for i, x in enumerate(maxHeights):
            if i and x >= maxHeights[i - 1]:
                f[i] = f[i - 1] + x
            else:
                j = left[i]
                # (j, i] 区间均取高度 x，衔接 f[j]
                f[i] = x * (i - j) + (f[j] if j != -1 else 0)
        g = [0] * n
        for i in range(n - 1, -1, -1):
            if i < n - 1 and maxHeights[i] >= maxHeights[i + 1]:
                g[i] = g[i + 1] + maxHeights[i]
            else:
                j = right[i]
                # [i, j) 区间均取高度 x，衔接 g[j]
                g[i] = maxHeights[i] * (j - i) + (g[j] if j != n else 0)
        # 枚举峰顶 i，合并左右和并扣除重复的峰顶高度
        return max(a + b - c for a, b, c in zip(f, g, maxHeights))
