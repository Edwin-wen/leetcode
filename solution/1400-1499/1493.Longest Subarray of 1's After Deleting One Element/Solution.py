# ============================================================================
# 1493. 删掉一个元素以后全为 1 的最长子数组 - 方法一：枚举
# 【算法思路】
# 题目要求必须恰好删除一个元素，删除下标 i 后得到的连续 1 长度等于其左侧连续 1 个数与右侧连续 1 个数之和。
# 预处理前缀数组 left[i]（以 nums[i-1] 结尾的连续 1 长度）和后缀数组 right[i]（以 nums[i] 开头的连续 1 长度），枚举删除位置 i 取 left[i] + right[i+1] 的最大值。
# 【图示推演】
# nums  = [1, 1, 0, 1]
# left  = [0, 1, 2, 0, 1]
# right = [2, 1, 0, 1, 0]
# 删除 i=2: left[2] + right[3] = 2 + 1 = 3 (最大)
# 【复杂度分析】
# 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组长度。
# ============================================================================

class Solution:
    def longestSubarray(self, nums: list[int]) -> int:
        n = len(nums)
        left = [0] * (n + 1)
        right = [0] * (n + 1)
        for i, x in enumerate(nums, 1):
            if x:
                # 预处理左侧连续 1 的长度
                left[i] = left[i - 1] + 1
        for i in range(n - 1, -1, -1):
            if nums[i]:
                right[i] = right[i + 1] + 1
        # 枚举每个删除位置，取左右连续 1 之和的最大值
        return max(left[i] + right[i + 1] for i in range(n))
