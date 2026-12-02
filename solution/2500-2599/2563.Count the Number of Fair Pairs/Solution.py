# ============================================================================
# 2563. 统计公平数对的数目 - 方法一：排序 + 二分查找
#
# 【算法思路】
# 数对 (i, j) 的和 nums[i] + nums[j] 与元素原始位置无关，只要求选出两个不同下标组成无序对，
# 因此可以先将 nums 升序排序而不改变公平数对总数。
# 枚举较小下标 i（对应值 x = nums[i]），在右侧区间 [i+1, n-1] 中寻找满足
# lower - x <= nums[j] <= upper - x 的元素个数：通过两次 lower_bound 二分查找
# 分别定位第一个 >= lower - x 的下标 j 与第一个 >= upper - x + 1 的下标 k，累加 k - j。
#
# 【图示推演】
# 以 nums = [0, 1, 7, 4, 4, 5], lower = 3, upper = 6 为例：
#   排序后 nums = [0, 1, 4, 4, 5, 7]
#   i=0 (x=0): 右侧找 [3, 6] -> [4, 4, 5] 共 3 个
#   i=1 (x=1): 右侧找 [2, 5] -> [4, 4, 5] 共 3 个
#   i>=2: 最小两数和 4+4=8 > 6 -> 0 个，总计 3 + 3 = 6。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为数组长度，排序 O(n log n)，每个元素两次二分 O(log n)。
# 空间复杂度：O(log n)，排序所需的递归栈空间。
# ============================================================================

class Solution:
    def countFairPairs(self, nums: list[int], lower: int, upper: int) -> int:
        nums.sort()
        ans = 0
        for i, x in enumerate(nums):
            # 在右侧区间 [i+1, n) 内二分查找满足和范围的左右边界
            j = bisect_left(nums, lower - x, lo=i + 1)
            k = bisect_left(nums, upper - x + 1, lo=i + 1)
            # 累加当前 nums[i] 可配对的合法元素数量 k - j
            ans += k - j
        return ans
