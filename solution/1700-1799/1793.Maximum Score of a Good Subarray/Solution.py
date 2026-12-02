# ============================================================================
# 1793. 好子数组的最大分数 - 方法一：单调栈
#
# 【算法思路】
# 枚举每个元素 nums[i] 作为子数组的最小值，利用单调递增栈分别求出其左侧第一个更小元素位置 left[i] 与右侧第一个更小（或小于等于）元素位置 right[i]。
# 则 nums[i] 作为最小值能向左右延伸的最大开区间为 (left[i], right[i])，对应长度为 right[i] - left[i] - 1。
# 若该区间包含下标 k（即 left[i] + 1 <= k <= right[i] - 1），则用 nums[i] * (right[i] - left[i] - 1) 更新最大分数。
#
# 【图示推演】
# 以 nums = [1, 4, 3, 7, 4, 5], k = 3 为例：
#   单调栈求得 i=2 (值 3)：left[2]=0, right[2]=6 -> 控制区间 [1, 5]
#   检查 1 <= k=3 <= 5 合法 -> 分数 = 3 * (6 - 0 - 1) = 15
#   i=3 (值 7)：控制区间 [3, 3] -> 分数 7 * 1 = 7；最终最大分数为 15
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个元素最多入栈出栈各一次。
# 空间复杂度：O(n)，用于存储 left、right 数组及单调栈。
# ============================================================================

class Solution:
    def maximumScore(self, nums: list[int], k: int) -> int:
        n = len(nums)
        left = [-1] * n
        right = [n] * n
        stk = []
        for i, v in enumerate(nums):
            # 单调递增栈求左侧第一个严格更小位置 left[i]
            while stk and nums[stk[-1]] >= v:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            v = nums[i]
            # 反向单调栈求右侧第一个更小位置 right[i]
            while stk and nums[stk[-1]] > v:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)
        ans = 0
        for i, v in enumerate(nums):
            # 当控制区间包含 k 时更新最大好子数组分数
            if left[i] + 1 <= k <= right[i] - 1:
                ans = max(ans, v * (right[i] - left[i] - 1))
        return ans
