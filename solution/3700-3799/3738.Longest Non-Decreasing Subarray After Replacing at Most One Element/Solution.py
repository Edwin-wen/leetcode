# ============================================================================
# 3738. 替换至多一个元素后最长非递减子数组 - 方法一：前后缀分解 + 枚举
#
# 【算法思路】
# 预处理两个数组：left[i] 表示以 i 结尾的最长非递减子数组长度，right[i] 表示以 i 开头的最长非递减子数组长度。
# 枚举被替换的位置 i，记其左侧非递减长度为 a = left[i-1]，右侧非递减长度为 b = right[i+1]：
# 1. 若 i 处于边界，或 nums[i-1] <= nums[i+1]，可将 nums[i] 改为 [nums[i-1], nums[i+1]] 内的值，连接左右两段，长度为 a + b + 1；
# 2. 否则左右无法同时衔接，只能将 nums[i] 接到较长的一侧，长度为 max(a, b) + 1。
#
# 【图示推演】
# 以 nums = [1, 2, 3, 1, 2] 为例：
# left  = [1, 2, 3, 1, 2]
# right = [3, 2, 1, 2, 1]
# 枚举 i = 3 (nums[3]=1)：nums[2]=3 > nums[4]=2 无法同时连接，
# 取 max(left[2]+1, right[4]+1) = max(4, 2) = 4 -> 最终返回 4。
#
# 【复杂度分析】
# 时间复杂度：O(n)，三次线性遍历分别计算 left、right 与枚举替换位置。
# 空间复杂度：O(n)，用于存储前后缀长度数组 left 和 right。
# ============================================================================

class Solution:
    def longestSubarray(self, nums: list[int]) -> int:
        n = len(nums)
        left = [1] * n
        right = [1] * n
        for i in range(1, n):
            if nums[i] >= nums[i - 1]:
                # 正向递推以 i 结尾的最长非递减长度
                left[i] = left[i - 1] + 1
        for i in range(n - 2, -1, -1):
            if nums[i] <= nums[i + 1]:
                # 反向递推以 i 开头的最长非递减长度
                right[i] = right[i + 1] + 1
        ans = max(left)
        for i in range(n):
            a = 0 if i - 1 < 0 else left[i - 1]
            b = 0 if i + 1 >= n else right[i + 1]
            # 若 nums[i-1] > nums[i+1] 则只能接单侧，否则连接左右两段
            if i - 1 >= 0 and i + 1 < n and nums[i - 1] > nums[i + 1]:
                ans = max(ans, a + 1, b + 1)
            else:
                ans = max(ans, a + b + 1)
        return ans
