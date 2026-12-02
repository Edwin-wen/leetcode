# ============================================================================
# 2031. 1 比 0 多的子数组个数 - 方法二：前缀和 + 有序列表
#
# 【算法思路】
# 同样将 0 视作 -1、1 视作 +1，问题转化为统计满足 s[i] < s[j]（i < j）的前缀和顺序对个数。
# 使用有序集合 SortedList 维护已出现的前缀和（初始含 0），每次用 bisect_left(s) 直接统计严格小于当前前缀和 s 的历史个数，再将 s 插入有序集合。
#
# 【图示推演】
# 以 nums = [0, 1, 1] 为例，前缀和依次为 0 -> -1 -> 0 -> 1：
#   s=-1: bisect_left(-1)=0, sl=[-1, 0]
#   s=0:  bisect_left(0)=1,  sl=[-1, 0, 0]
#   s=1:  bisect_left(1)=3,  sl=[-1, 0, 0, 1]  ==> ans = 4
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为数组 nums 的长度。
# 空间复杂度：O(n)。
# ============================================================================

class Solution:
    def subarraysWithMoreZerosThanOnes(self, nums: list[int]) -> int:
        sl = SortedList([0])
        mod = 10**9 + 7
        ans = s = 0
        for x in nums:
            # 将 0 视作 -1、1 视作 +1 累加前缀和 s
            s += x or -1
            # 通过 bisect_left(s) 统计严格小于 s 的历史前缀和个数
            ans += sl.bisect_left(s)
            ans %= mod
            sl.add(s)
        return ans
