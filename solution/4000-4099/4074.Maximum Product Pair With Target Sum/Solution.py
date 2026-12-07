# ============================================================================
# 4074. 和为目标值的最大乘积对 - 方法一：哈希表
# 【算法思路】
# 遍历数组时，对于当前元素 x = nums[i]，其唯一配对补数为 y = target - x。因有效对要求 nums[i] > nums[j]，故 x == y 的情况可直接跳过。
# 用哈希表 pos 记录每个值最近一次出现的下标。当 x != y、y 已出现且乘积 x * y 大于当前最大值 mx 时，更新 mx 并将较大值对应的下标放在首位。扫描结束若无合法对则返回 [-1, -1]。
# 【图示推演】
# 示例: nums = [1, 2, 3, 4], target = 5
# i=0(x=1, y=4): 4未见, pos[1]=0 | i=1(x=2, y=3): 3未见, pos[2]=1
# i=2(x=3, y=2): 2在pos[2]=1, 3*2=6 > -inf -> mx=6, ans=[2, 1], pos[3]=2
# i=3(x=4, y=1): 1在pos[1]=0, 4*1=4 <= 6 (不更新) -> 返回 [2, 1]
# 【复杂度分析】
# 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
# ============================================================================

from math import inf


class Solution:
    def maxProductPair(self, nums: list[int], target: int) -> list[int]:
        # 哈希表记录已遍历数值对应的下标
        pos = {}
        mx = -inf
        ans = [-1, -1]
        for i, x in enumerate(nums):
            y = target - x
            # 若补数 y 已出现、x != y 且乘积更大，则更新最优答案
            if x != y and x * y > mx and y in pos:
                j = pos[y]
                mx = x * y
                # 将较大值对应的下标放在第一位
                ans = [i, j] if x > y else [j, i]
            pos[x] = i
        return ans
