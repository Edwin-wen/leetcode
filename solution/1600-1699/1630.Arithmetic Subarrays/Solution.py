# ============================================================================
# 1630. 等差子数组 - 方法一：数学性质 + 哈希集合
# 【算法思路】
# 长度为 n 的子数组 nums[l..r] 若能重排为等差数列，其最小值 a1 必为首项、最大值 an 必为末项，且 (an - a1) 必须能被 (n - 1) 整除，公差 d = (an - a1) / (n - 1)。
# 将子数组元素存入哈希集合 s，先检验整除条件，再依次验证 a1 + (i - 1) * d（i = 1..n-1）是否均在集合 s 中；全部存在则返回 true，否则返回 false。
# 【图示推演】
# 以 nums = [4, 6, 5, 9, 3, 7], 查询 [2, 5]（子数组 [5, 9, 3, 7]）为例：
# n = 4, a1 = 3, an = 9, s = {3, 5, 7, 9}
# (9 - 3) % (4 - 1) == 0 -> 公差 d = 6 / 3 = 2
# 依次检查 3, 5, 7 均在 s 中 -> 返回 true
# 【复杂度分析】
# 时间复杂度：O(nm)，共 m 次查询，每次查询线性扫描子数组并哈希校验。
# 空间复杂度：O(n)，哈希集合存储当前子数组元素。
# ============================================================================

class Solution:
    def checkArithmeticSubarrays(
        self, nums: list[int], l: list[int], r: list[int]
    ) -> list[bool]:
        def check(nums, l, r):
            n = r - l + 1
            s = set(nums[l : l + n])
            a1, an = min(nums[l : l + n]), max(nums[l : l + n])
            # 用 divmod 同时求公差 d 与余数 mod
            d, mod = divmod(an - a1, n - 1)
            # 余数为 0 且等差数列各项均在集合中时返回 True
            return mod == 0 and all((a1 + (i - 1) * d) in s for i in range(1, n))

        return [check(nums, left, right) for left, right in zip(l, r)]
