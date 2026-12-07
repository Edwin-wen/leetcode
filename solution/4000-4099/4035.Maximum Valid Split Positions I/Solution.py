# ============================================================================
# 4035. 最多有效分割位置 I - 方法一：枚举删除位置 + 前后缀 GCD
# 【算法思路】
# 数组长度 n <= 1000，直接枚举被移除元素的下标 del（del = -1 表示不移除），构造剩余数组 arr 并计算得分取最大值。
# 对给定数组 arr，预处理前缀最大公约数 pre[i] 与后缀最大公约数 suf[i]，统计满足 pre[i] == suf[i + 1] 的分割位置数量即可。
# 【图示推演】
# 示例 nums = [10, 30, 15, 10]：
#   枚举 del = 2（移除 15），得 arr = [10, 30, 10]
#   pre = [10, 10, 10]，suf = [10, 10, 10]
#   i=0: pre[0]=10 == suf[1]=10；i=1: pre[1]=10 == suf[2]=10 -> 得分 2
#   取所有删除方案的最大得分，返回 2
# 【复杂度分析】
# 时间复杂度：O(n^2 log M)，枚举 O(n) 种删除方案，每次前后缀 GCD 耗时 O(n log M)。
# 空间复杂度：O(n)，用于存储剩余数组及前后缀 GCD 数组。
# ============================================================================

class Solution:
    def maxValidSplits(self, nums: list[int]) -> int:
        def calc(arr: list[int]) -> int:
            m = len(arr)
            # 利用 accumulate 预处理前后缀 GCD 并统计相等分割点
            pre = list(accumulate(arr, gcd))
            suf = list(accumulate(arr[::-1], gcd))[::-1]
            return sum(pre[i] == suf[i + 1] for i in range(m - 1))

        ans = calc(nums)
        # 枚举移除每个位置后的数组，与不移除的结果取最大值
        for i in range(len(nums)):
            ans = max(ans, calc(nums[:i] + nums[i + 1 :]))
        return ans
