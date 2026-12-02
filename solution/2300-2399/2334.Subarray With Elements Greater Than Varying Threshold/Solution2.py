# ============================================================================
# 2334. 元素值大于变化阈值的子数组 - 方法二：单调栈
# 【算法思路】
# 使用单调递增栈分别预处理每个位置 i 左侧第一个严格小于 nums[i] 的下标 left[i]（默认 -1）和右侧第一个严格小于 nums[i] 的下标 right[i]（默认 n）。
# 则以 nums[i] 为最小值的最长连续子数组长度为 k = right[i] - left[i] - 1。
# 遍历每个位置 i，若 nums[i] > threshold / k，则直接返回 k；若均不满足则返回 -1。
# 【图示推演】
# nums = [1, 3, 4, 3, 1], threshold = 6
# left  = [-1, 0, 1, 0, -1]
# right = [ 5, 4, 3, 4,  5]
# i=1(v=3): k = 4 - 0 - 1 = 3, 3 > 6 / 3 = 2 => 返回 3
# 【复杂度分析】
# 时间复杂度：O(n)，每个元素入栈出栈各一次。
# 空间复杂度：O(n)，left、right 数组与单调栈各占 O(n) 空间。
# ============================================================================

class Solution:
    def validSubarraySize(self, nums: list[int], threshold: int) -> int:
        n = len(nums)
        left = [-1] * n
        right = [n] * n
        stk = []
        for i, v in enumerate(nums):
            # 单调栈预处理左侧第一个更小元素下标
            while stk and nums[stk[-1]] >= v:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            # 倒序单调栈预处理右侧第一个更小元素下标
            while stk and nums[stk[-1]] >= nums[i]:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)
        for i, v in enumerate(nums):
            k = right[i] - left[i] - 1
            # 检查以 v 为最小值的最长子数组长度 k 是否合法
            if v > threshold // k:
                return k
        return -1
