# ============================================================================
# 2040. 两个有序数组的第 K 小乘积 - 方法一：二分查找
# 【算法思路】
# 乘积总数可达 m*n，不能直接枚举。由于「乘积 <= p 的个数」随 p 单调不减，可在值域 [-M, M] 上二分答案 p，找到最小的使 count(p) >= k 的 p。
# 计算 count(p) 时枚举 nums1 中的每个元素 x：若 x > 0，x*nums2[j] 单调递增，二分找首个 > p 的位置；若 x < 0，单调递减，二分找首个 <= p 的位置；若 x == 0，当 p >= 0 时贡献 n。
# 【图示推演】
# 示例：nums1 = [-4, -2, 0, 3], nums2 = [2, 4], k = 6
# 最大绝对值乘积 M = 4 * 4 = 16，值域二分 [-16, 16]：
#   mid = 0：x=-4 贡献 2，x=-2 贡献 2，x=0 贡献 2，x=3 贡献 0 -> count(0) = 6 >= 6，收缩右边界 r = 0
#   mid = -1：x=-4 贡献 2，x=-2 贡献 2，x=0 贡献 0，x=3 贡献 0 -> count(-1) = 4 < 6，收缩左边界 l = 0
# 最终 l == r == 0，第 6 小乘积为 0。
# 【复杂度分析】
# 时间复杂度：O(m log n log M)，其中 m、n 为两数组长度，M 为最大可能乘积绝对值。
# 空间复杂度：O(1)。
# ============================================================================

class Solution:
    def kthSmallestProduct(self, nums1: list[int], nums2: list[int], k: int) -> int:
        def count(p: int) -> int:
            cnt = 0
            n = len(nums2)
            for x in nums1:
                if x > 0:
                    # x > 0 时等价于 nums2[j] <= p / x，用 bisect_right 统计个数
                    cnt += bisect_right(nums2, p / x)
                elif x < 0:
                    # x < 0 时不等式反向为 nums2[j] >= p / x，用 bisect_left 统计后缀个数
                    cnt += n - bisect_left(nums2, p / x)
                else:
                    cnt += n * int(p >= 0)
            return cnt

        mx = max(abs(nums1[0]), abs(nums1[-1])) * max(abs(nums2[0]), abs(nums2[-1]))
        # 在值域 [-mx, mx] 上二分查找首个使 count(p) >= k 的乘积
        return bisect_left(range(-mx, mx + 1), k, key=count) - mx
