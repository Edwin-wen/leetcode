# ============================================================================
# 3618. 根据质数下标分割数组 - 方法一：埃氏筛 + 模拟
#
# 【算法思路】
# 利用埃拉托斯特尼筛法预处理 [0, 10^5 + 10) 范围内所有下标的质数标记 primes。
# 遍历数组 nums：若下标 i 为质数，则 nums[i] 归入 A 组（对差值贡献 +nums[i]）；否则归入 B 组（对差值贡献 -nums[i]）。
# 最终返回累加差值的绝对值 |sum(A) - sum(B)|。
#
# 【图示推演】
# 以 nums = [-1, 5, 7, 0] 为例：
# i=0 (非质): ans = 0 - (-1) = 1
# i=1 (非质): ans = 1 - 5 = -4
# i=2 (质数): ans = -4 + 7 = 3
# i=3 (质数): ans = 3 + 0 = 3 -> |ans| = 3
#
# 【复杂度分析】
# 预处理时间复杂度 O(M log log M)，单次查询时间复杂度 O(n)，空间复杂度 O(M)，其中 M = 10^5 + 10。
# ============================================================================

m = 10**5 + 10
primes = [True] * m
primes[0] = primes[1] = False
# 埃氏筛预处理 [0, m) 范围内的质数标记表
for i in range(2, m):
    if primes[i]:
        for j in range(i + i, m, i):
            primes[j] = False


class Solution:
    def splitArray(self, nums: list[int]) -> int:
        # 质数下标取正、非质数下标取负求和后取绝对值
        return abs(sum(x if primes[i] else -x for i, x in enumerate(nums)))
