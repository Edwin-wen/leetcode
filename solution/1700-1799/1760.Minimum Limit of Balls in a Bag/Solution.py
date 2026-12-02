# ============================================================================
# 1760. 袋子里最少数目的球 - 方法一：二分查找
#
# 【算法思路】
# 目标是最小化单个袋子里球数的最大值（开销）。开销上限 mid 越大，所需拆分操作次数越少，具备单调性，可二分答案。
# 对于一个装有 x 个球的袋子，要使拆分后每袋不超过 mid 个球，至少需要 floor((x - 1) / mid) 次操作。
# 在区间 [1, max(nums)] 上二分枚举 mid，若总操作次数 <= maxOperations 则收缩右边界，否则增大左边界。
#
# 【图示推演】
# 以 nums = [9], maxOperations = 2 为例，搜索区间 [1, 9]：
#   mid = 5 -> 操作数 (9-1)/5 = 1 <= 2 -> 可行，r = 5
#   mid = 3 -> 操作数 (9-1)/3 = 2 <= 2 -> 可行，r = 3
#   mid = 2 -> 操作数 (9-1)/2 = 4 >  2 -> 不可行，l = 3
#   l == r == 3 -> 返回最小开销 3
#
# 【复杂度分析】
# 时间复杂度：O(n log M)，其中 n 为数组长度，M = max(nums)。
# 空间复杂度：O(1)，仅使用常数级额外空间。
# ============================================================================

class Solution:
    def minimumSize(self, nums: list[int], maxOperations: int) -> int:
        def check(mx: int) -> bool:
            # 判定上限 mx 下所需总拆分次数是否不超过 maxOperations
            return sum((x - 1) // mx for x in nums) <= maxOperations

        return bisect_left(range(1, max(nums) + 1), True, key=check) + 1
