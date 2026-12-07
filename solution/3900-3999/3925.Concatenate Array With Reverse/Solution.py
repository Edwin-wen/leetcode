# ============================================================================
# 3925. 连接逆序数组 - 方法一：模拟
# 【算法思路】
# 创建长度为 2n 的结果数组 ans。
# 一次遍历下标 i（0 <= i < n），同时将 nums[i] 填入前半段 ans[i]，并将对称位置元素 nums[n - i - 1] 填入后半段 ans[i + n]。
# 【图示推演】
# 以 nums = [1, 2, 3] (n = 3) 为例：
# i=0: ans[0] = nums[0] = 1, ans[3] = nums[2] = 3
# i=1: ans[1] = nums[1] = 2, ans[4] = nums[1] = 2
# i=2: ans[2] = nums[2] = 3, ans[5] = nums[0] = 1
# 最终 ans = [1, 2, 3, 3, 2, 1]
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为数组长度，单次线性遍历。
# 空间复杂度：O(1)，不计返回数组 ans 仅使用常数额外空间。
# ============================================================================

class Solution:
    def concatWithReverse(self, nums: list[int]) -> list[int]:
        n = len(nums)
        ans = [0] * (2 * n)
        for i, x in enumerate(nums):
            # 前半段按原顺序复制 nums[i]
            ans[i] = x
            # 后半段按逆序填入对称位置元素 nums[n - i - 1]
            ans[i + n] = nums[n - i - 1]
        return ans
