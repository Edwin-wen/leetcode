# ============================================================================
# 724. 寻找数组的中心下标 - 方法一：前缀和
#
# 【算法思路】
# 设数组所有元素总和为 total，遍历下标 i 时维护左侧元素和 left 与右侧元素和 right。
# 初始令 left = 0、right = total；每经过元素 x，先从 right 中减去 x，再判断 left == right。
# 若相等则当前下标 i 即为最靠左的中心下标；否则将 x 累加到 left 中继续向右扫描。
#
# 【图示推演】
# nums = [1, 7, 3, 6, 5, 6], total = 28
# i=0: x=1 -> right=27, left=0   (0 != 27) -> left=1
# i=1: x=7 -> right=20, left=1   (1 != 20) -> left=8
# i=2: x=3 -> right=17, left=8   (8 != 17) -> left=11
# i=3: x=6 -> right=11, left=11  (11 == 11) -> 返回中心下标 3
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组 nums 的长度。
# ============================================================================

class Solution:
    def pivotIndex(self, nums: list[int]) -> int:
        # left 记录当前位置左侧元素和，right 初始为数组总和
        left, right = 0, sum(nums)
        for i, x in enumerate(nums):
            # 先从 right 扣除当前元素 x，得到严格右侧和
            right -= x
            # 若左右和相等则直接返回最左中心下标 i
            if left == right:
                return i
            # 否则将 x 计入左侧和 left
            left += x
        return -1
