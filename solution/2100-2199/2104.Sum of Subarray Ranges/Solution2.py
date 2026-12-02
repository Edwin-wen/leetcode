# ============================================================================
# 2104. 子数组范围和 - 方法二：单调栈（贡献法）
#
# 【算法思路】
# 1. 所有子数组的范围和 = 所有子数组的最大值之和 - 所有子数组的最小值之和。将数组所有元素取相反数后，原数组最小值之和的相反数即为取反数组的最大值之和，因此只需实现一次求「所有子数组最大值之和」的函数 f(nums)，答案为 f(nums) + f(-nums)。
# 2. 在 f(nums) 中，用单调递减栈求每个元素 nums[i] 左侧第一个严格大于它的位置 left[i]（为防重复计数，一侧严格大于、另一侧大于等于），以及右侧第一个大于等于它的位置 right[i]。
# 3. nums[i] 作为最大值的子数组共有 (i - left[i]) * (right[i] - i) 个，累加其贡献即可。
#
# 【图示推演】
# nums = [1, 2, 3]:
#   最大值贡献 f([1,2,3]):
#     1: (0-(-1))*(1-0)*1 = 1;  2: (1-(-1))*(2-1)*2 = 4;  3: (2-(-1))*(3-2)*3 = 9 -> mx = 14
#   最小值贡献 f([-1,-2,-3]):
#     -1: 3*(-1) = -3; -2: 2*(-2) = -4; -3: 1*(-3) = -3 -> mi = -10
#   答案 = mx + mi = 14 + (-10) = 4
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个元素入栈、出栈各一次。
# 空间复杂度：O(n)，用于存储单调栈与左右边界数组。
# ============================================================================

class Solution:
    def subArrayRanges(self, nums: list[int]) -> int:
        def f(nums):
            stk = []
            n = len(nums)
            left = [-1] * n
            right = [n] * n
            for i, v in enumerate(nums):
                # 单调栈求左侧第一个严格大于 v 的位置
                while stk and nums[stk[-1]] <= v:
                    stk.pop()
                if stk:
                    left[i] = stk[-1]
                stk.append(i)
            stk = []
            for i in range(n - 1, -1, -1):
                # 单调栈求右侧第一个大于等于 nums[i] 的位置
                while stk and nums[stk[-1]] < nums[i]:
                    stk.pop()
                if stk:
                    right[i] = stk[-1]
                stk.append(i)
            # 贡献法汇总每个元素作为最大值的总和
            return sum((i - left[i]) * (right[i] - i) * v for i, v in enumerate(nums))

        mx = f(nums)
        # 对取反数组调用 f 得到最小值之和的相反数
        mi = f([-v for v in nums])
        return mx + mi
