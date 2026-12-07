# ============================================================================
# 2865. 美丽塔 I - 方法二：动态规划 + 单调栈
#
# 【题目描述】
# 给定一个包含 n 个整数的数组 heights 表示 n 座连续的塔中砖块的数量。你的任务是移除一些砖块来形成一个 山脉状 的塔排列。在这种布置中，塔高度先是非递减，有一个或多个连续塔达到最大峰值，然后非递增排列。
#
# 返回满足山脉状塔排列的方案中，高度和的最大值 。
#
# 示例 1：
#
# 输入：maxHeights = [5,3,4,1,1]
# 输出：13
# 解释：我们移除一些砖块来形成 heights = [5,3,3,1,1]，峰值位于下标 0。
#
# 示例 2：
#
# 输入：maxHeights = [6,5,3,9,2,7]
# 输出：22
# 解释：我们移除一些砖块来形成 heights = [3,3,3,9,2,2]，峰值位于下标 3。
#
# 示例 3：
#
# 输入：maxHeights = [3,2,5,5,2,3]
# 输出：18
# 解释：我们移除一些砖块来形成 heights = [2,2,5,5,2,2]，峰值位于下标 2 或 3。
#
# 提示：
#
# - 1 <= n == heights.length <= 10^3
#
# - 1 <= heights[i] <= 10^9
#
# 【算法思路】
# 定义 f[i] 为前 i + 1 座塔以第 i 座为峰顶的最大高度和，g[i] 为后 n - i 座塔以第 i 座为峰顶的最大高度和。
# 用单调递增栈预处理每个位置左侧首个 <= maxHeights[i] 的下标 left[i]，以及右侧首个 < maxHeights[i] 的下标 right[i]。
# 转移：f[i] = maxHeights[i] * (i - left[i]) + f[left[i]]（若 left[i] == -1 则后项为 0）；g[i] 同理对称计算。
# 最终枚举峰顶 i，答案为 max(f[i] + g[i] - maxHeights[i])（峰顶被算了两次需减去一次）。
#
# 【图示推演】
# 以 maxHeights = [5, 3, 4, 1, 1] 为例：
#   left  = [-1, -1, 1, -1, 3] -> f = [5, 6, 10, 4, 5]
#   right = [ 1,  3, 3,  5, 5] -> g = [13, 8, 6, 2, 1]
#   f[i] + g[i] - maxHeights[i] = [13, 11, 12, 5, 5] => 最大值 13
#
# 【复杂度分析】
# 时间复杂度：O(n)，单调栈与 DP 均为线性扫描。
# 空间复杂度：O(n)，用于存储 left、right、f、g 与单调栈。
# ============================================================================

class Solution:
    def maximumSumOfHeights(self, maxHeights: list[int]) -> int:
        n = len(maxHeights)
        stk = []
        left = [-1] * n
        for i, x in enumerate(maxHeights):
            # 单调栈求左侧首个 <= x 的位置 left[i]
            while stk and maxHeights[stk[-1]] > x:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        right = [n] * n
        for i in range(n - 1, -1, -1):
            x = maxHeights[i]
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
                # 区间 (j, i] 统一压平为 x，并衔接 f[j]
                f[i] = x * (i - j) + (f[j] if j != -1 else 0)
        g = [0] * n
        for i in range(n - 1, -1, -1):
            if i < n - 1 and maxHeights[i] >= maxHeights[i + 1]:
                g[i] = g[i + 1] + maxHeights[i]
            else:
                j = right[i]
                g[i] = maxHeights[i] * (j - i) + (g[j] if j != n else 0)
        # 拼接左右两侧高度和，减去重复计算的峰顶
        return max(a + b - c for a, b, c in zip(f, g, maxHeights))
