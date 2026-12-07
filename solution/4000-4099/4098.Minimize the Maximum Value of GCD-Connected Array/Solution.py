# ============================================================================
# 4098. 最小化 GCD 连通数组的最大值 - 方法一：数学 + 贪心
# 【算法思路】
# 若 value == 1 则无解。否则求出 value 的最小质因子 p：由于相邻两项严格递增且 gcd > 1，与 value 相邻的项与 value 之差至少为 p，其余相邻项之差至少为 2。
# 因为 value 与其最小质因子 p 同奇偶，所以 value ± p 必为偶数，此后每次增减 2 均可保持为偶数且 gcd >= 2。检查左侧能否保证 nums[0] > 0，若可行则返回右侧最小末尾值。
# 【图示推演】
# 以 n = 4, index = 2, value = 8 为例：最小质因子 p = 2
# 向左紧贴构造：nums[1] = 8 - 2 = 6, nums[0] = 6 - 2 = 4 > 0 (合法)
# 向右紧贴构造：nums[3] = 8 + 2 = 10 -> 最小最大值为 10
# 【复杂度分析】
# 时间复杂度：O(sqrt(value))，用于试除法求 value 的最小质因子。
# 空间复杂度：O(1)，仅使用常数级额外变量。
# ============================================================================

class Solution:
    def minimumMaxValue(self, n: int, index: int, value: int) -> int:
        if value == 1:
            return -1
        p = value
        # 试除法求 value 的最小质因子 p
        for x in range(2, isqrt(value) + 1):
            if value % x == 0:
                p = x
                break
        # 检查左侧能否保持所有元素严格大于 0
        if value - p - (index - 1) * 2 <= 0:
            return -1
        if index == n - 1:
            return value
        return value + p + (n - 2 - index) * 2
