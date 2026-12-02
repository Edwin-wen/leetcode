# ============================================================================
# 1950. 所有子数组最小值中的最大值 - 方法一：单调栈 + 后缀最大值传播
#
# 【算法思路】
# 用单调递增栈分别求出每个元素 nums[i] 左侧第一个严格小于它的下标 left[i]（默认 -1）和右侧第一个严格小于它的下标 right[i]（默认 n）。
# 则 nums[i] 作为最小值所能覆盖的最长子数组长度为 m = right[i] - left[i] - 1，因此可用 nums[i] 更新 ans[m - 1]。
# 由于长度为 k + 1 的子数组最小值候选同样可以作为长度 k 的候选，最后从右向左做后缀最大值 ans[i] = max(ans[i], ans[i + 1]) 即可填满所有查询答案。
#
# 【图示推演】
# 以 nums = [0, 1, 2, 4] 为例：
#   left = [-1, 0, 1, 2], right = [4, 4, 4, 4]
#   各元素最大覆盖长度 m：0→4(ans[3]=0), 1→3(ans[2]=1), 2→2(ans[1]=2), 4→1(ans[0]=4)
#   倒序传播后缀最大值 → 最终 ans = [4, 2, 1, 0]。
#
# 【复杂度分析】
# 时间复杂度：O(n)，两次单调栈遍历、一次长度映射与一次倒序传播均为线性时间。
# 空间复杂度：O(n)，用于存储 left、right 数组及单调栈。
# ============================================================================

class Solution:
    def findMaximums(self, nums: list[int]) -> list[int]:
        n = len(nums)
        left = [-1] * n
        right = [n] * n
        stk = []
        for i, x in enumerate(nums):
            # 单调递增栈求左侧第一个严格更小元素的位置 left[i]
            while stk and nums[stk[-1]] >= x:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            # 单调递增栈求右侧第一个严格更小元素的位置 right[i]
            while stk and nums[stk[-1]] >= nums[i]:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)
        ans = [0] * n
        for i in range(n):
            m = right[i] - left[i] - 1
            # 用 nums[i] 更新其最大支配区间长度 m 对应的答案
            ans[m - 1] = max(ans[m - 1], nums[i])
        for i in range(n - 2, -1, -1):
            # 倒序传播后缀最大值，填补并更新较短窗口的最优值
            ans[i] = max(ans[i], ans[i + 1])
        return ans
