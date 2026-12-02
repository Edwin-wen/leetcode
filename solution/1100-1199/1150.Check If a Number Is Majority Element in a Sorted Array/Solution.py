# ============================================================================
# 1150. 检查一个数是否在数组中占绝大多数 - 方法一：二分查找
# 【算法思路】
# 数组 nums 非递减有序，target 若存在则必然占据一段连续区间 [left, right)。
# 通过两次二分查找分别定位第一个 ≥ target 的下标 left 与第一个 > target 的下标 right，若区间长度 right - left > n / 2 则占绝大多数。
# 【图示推演】
# 以 nums = [2, 4, 5, 5, 5, 5, 5, 6, 6], target = 5, n = 9 为例：
#   下标:  0  1  2  3  4  5  6  7  8
#   数值: [2, 4, 5, 5, 5, 5, 5, 6, 6]
#               ▲              ▲
#             left=2        right=7
#   出现次数 = 7 - 2 = 5 > 9 / 2 (4) -> 返回 true。
# 【复杂度分析】
# 时间复杂度：O(log n)，执行两次二分查找；空间复杂度：O(1)。
# ============================================================================

class Solution:
    def isMajorityElement(self, nums: list[int], target: int) -> bool:
        # 二分查找 target 出现的左边界
        left = bisect_left(nums, target)
        # 二分查找 target 出现的右边界（不含）
        right = bisect_right(nums, target)
        # 判断出现次数是否超过数组长度的一半
        return right - left > len(nums) // 2
