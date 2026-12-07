# ============================================================================
# 795. 区间子数组个数 - 方法二：单调栈 + 贡献法
# 【题目描述】
# 给你一个整数数组 nums 和两个整数：left 及 right 。找出 nums 中连续、非空且其中最大元素在范围 [left, right] 内的子数组，并返回满足条件的子数组的个数。
#
# 生成的测试用例保证结果符合 32-bit 整数范围。
#
# 示例 1：
#
# 输入：nums = [2,1,4,3], left = 2, right = 3
# 输出：3
# 解释：满足条件的三个子数组：[2], [2, 1], [3]
#
# 示例 2：
#
# 输入：nums = [2,9,2,5,6], left = 2, right = 8
# 输出：7
#
# 提示：
#
# - 1 <= nums.length <= 10^5
#
# - 0 <= nums[i] <= 10^9
#
# - 0 <= left <= right <= 10^9
#
# 【算法思路】
# 枚举每个元素 nums[i] 作为子数组最大值的贡献：用单调递减栈分别求出左侧第一个严格大于 nums[i] 的下标 l[i]，以及右侧第一个大于等于 nums[i] 的下标 r[i]。
# 左右边界一侧严格、一侧非严格，确保含有相同最大值的子数组只被最左侧的最大值统计一次，不重不漏。
# 当 left <= nums[i] <= right 时，以 nums[i] 为最大值的子数组共有 (i - l[i]) * (r[i] - i) 个，全部累加即为答案。
# 【图示推演】
# 以 nums = [2, 1, 4, 3], left = 2, right = 3 为例：
#   l = [-1, 0, -1, 2], r = [2, 2, 4, 4]
#   i=0 (v=2 在 [2,3]): (0 - (-1)) * (2 - 0) = 2  ([2], [2,1])
#   i=3 (v=3 在 [2,3]): (3 - 2) * (4 - 3) = 1     ([3])
#   总计 2 + 1 = 3。
# 【复杂度分析】
# 时间复杂度：O(n)，每个元素最多入栈出栈各两次。
# 空间复杂度：O(n)，用于存储左右边界数组 l、r 和单调栈。
# ============================================================================

class Solution:
    def numSubarrayBoundedMax(self, nums: list[int], left: int, right: int) -> int:
        n = len(nums)
        l, r = [-1] * n, [n] * n
        stk = []
        for i, v in enumerate(nums):
            # 单调栈求左侧第一个严格大于 v 的下标 l[i]
            while stk and nums[stk[-1]] <= v:
                stk.pop()
            if stk:
                l[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            # 单调栈求右侧第一个大于等于 nums[i] 的下标 r[i]
            while stk and nums[stk[-1]] < nums[i]:
                stk.pop()
            if stk:
                r[i] = stk[-1]
            stk.append(i)
        return sum(
            # 对落在 [left, right] 内的元素累加其贡献 (i - l[i]) * (r[i] - i)
            (i - l[i]) * (r[i] - i) for i, v in enumerate(nums) if left <= v <= right
        )
