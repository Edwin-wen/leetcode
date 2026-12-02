# ============================================================================
# 416. 分割等和子集 - 方法一：动态规划（二维 0-1 背包）
#
# 【算法思路】
# 将数组分割为两个和相等的子集，等价于从数组中选出若干元素使之和恰好等于总和的一半 m = s / 2。
# 若数组总和 s 为奇数，则不可能平分，直接返回 false。
# 定义 f[i][j] 表示前 i 个数中能否选出若干数使之和恰好为 j（初值 f[0][0] = true），转移方程为 f[i][j] = f[i-1][j] || (j >= x && f[i-1][j-x])，最终返回 f[n][m]。
#
# 【图示推演】
# 以 nums = [1, 5, 11, 5] 为例（s = 22，目标 m = 11）：
#   i\j |  0  1  2  3  4  5  6  7  8  9 10 11
#   ----+------------------------------------
#   0   |  T  F  F  F  F  F  F  F  F  F  F  F
#   1(1)|  T  T  F  F  F  F  F  F  F  F  F  F
#   2(5)|  T  T  F  F  F  T  T  F  F  F  F  F
#   3(11|  T  T  F  F  F  T  T  F  F  F  F  T  <- f[3][11] = true
#
# 【复杂度分析】
# 时间复杂度：O(n * m)，n 为数组长度，m = sum(nums) / 2。
# 空间复杂度：O(n * m)，二维状态数组占用的空间。
# ============================================================================

class Solution:
    def canPartition(self, nums: list[int]) -> bool:
        m, mod = divmod(sum(nums), 2)
        # 总和不能被 2 整除时直接返回 False
        if mod:
            return False
        n = len(nums)
        f = [[False] * (m + 1) for _ in range(n + 1)]
        f[0][0] = True
        for i, x in enumerate(nums, 1):
            for j in range(m + 1):
                # 0-1 背包转移：不选当前数或选当前数凑成和 j
                f[i][j] = f[i - 1][j] or (j >= x and f[i - 1][j - x])
        return f[n][m]
