# ============================================================================
# 2866. 美丽塔 II - 方法一：动态规划 + 单调栈
#
# 【题目描述】
# 给你一个长度为 n 下标从 0 开始的整数数组 maxHeights 。
#
# 你的任务是在坐标轴上建 n 座塔。第 i 座塔的下标为 i ，高度为 heights[i] 。
#
# 如果以下条件满足，我们称这些塔是 美丽 的：
#
# - 1 <= heights[i] <= maxHeights[i]
#
# - heights 是一个 山脉 数组。
#
# 如果存在下标 i 满足以下条件，那么我们称数组 heights 是一个 山脉 数组：
#
# - 对于所有 0 < j <= i ，都有 heights[j - 1] <= heights[j]
#
# - 对于所有 i <= k < n - 1 ，都有 heights[k + 1] <= heights[k]
#
# 请你返回满足 美丽塔 要求的方案中，高度和的最大值 。
#
# 示例 1：
#
# 输入：maxHeights = [5,3,4,1,1]
# 输出：13
# 解释：和最大的美丽塔方案为 heights = [5,3,3,1,1] ，这是一个美丽塔方案，因为：
# - 1 <= heights[i] <= maxHeights[i]
# - heights 是个山脉数组，峰值在 i = 0 处。
# 13 是所有美丽塔方案中的最大高度和。
#
# 示例 2：
#
# 输入：maxHeights = [6,5,3,9,2,7]
# 输出：22
# 解释： 和最大的美丽塔方案为 heights = [3,3,3,9,2,2] ，这是一个美丽塔方案，因为：
# - 1 <= heights[i] <= maxHeights[i]
# - heights 是个山脉数组，峰值在 i = 3 处。
# 22 是所有美丽塔方案中的最大高度和。
#
# 示例 3：
#
# 输入：maxHeights = [3,2,5,5,2,3]
# 输出：18
# 解释：和最大的美丽塔方案为 heights = [2,2,5,5,2,2] ，这是一个美丽塔方案，因为：
# - 1 <= heights[i] <= maxHeights[i]
# - heights 是个山脉数组，最大值在 i = 2 处。
# 注意，在这个方案中，i = 3 也是一个峰值。
# 18 是所有美丽塔方案中的最大高度和。
#
# 提示：
#
# - 1 <= n == maxHeights.length <= 10^5
#
# - 1 <= maxHeights[i] <= 10^9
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
