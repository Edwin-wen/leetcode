# ============================================================================
# 3748. 统计稳定子数组的数目 - 方法一：分段计数
#
# 【算法思路】
# 无逆序对的子数组即非降序子数组。将 nums 按 nums[r] > nums[r + 1] 切分为若干极大非降序段，
# 用 seg 记录每段的左端点，用前缀和数组 s 记录前若干个完整段内的稳定子数组总数（长 k 的段贡献 k*(k+1)/2）。
# 对查询 [left, right]，二分定位首个起点 > left 的段下标 i，以及包含 right 的段下标 j：
# 1. 若 i > j，说明 [left, right] 完整落在同一段内，直接返回 k*(k+1)/2；
# 2. 否则拆分为左残段（长 a = seg[i] - left）、中间完整段（s[j] - s[i]）和右残段（长 b = right - seg[j] + 1）三部分求和。
#
# 【图示推演】
# 以 nums = [3, 1, 2], query = [0, 2] 为例：
# 非降序段：[3]（起点 0，贡献 1）与 [1, 2]（起点 1，贡献 3）。
# seg = [0, 1], s = [0, 1, 4]。
# 查询 [0, 2]: i = upper_bound(seg, 0) = 1, j = upper_bound(seg, 2) - 1 = 1。
# i <= j: 左残段 a = seg[1] - 0 = 1（贡献 1），中间 s[1] - s[1] = 0，右残段 b = 2 - seg[1] + 1 = 2（贡献 3）-> 总计 4。
#
# 【复杂度分析】
# 时间复杂度：O(n + q log n)，预处理分段 O(n)，每次查询二分定位 O(log n)。
# 空间复杂度：O(n)，用于存储段起点数组 seg 与前缀和数组 s。
# ============================================================================

class Solution:
    def countStableSubarrays(
        self, nums: list[int], queries: list[list[int]]
    ) -> list[int]:
        s = [0]
        l, n = 0, len(nums)
        seg = []
        for r, x in enumerate(nums):
            # 在下降处切分非降序段并维护段内子数组总数前缀和
            if r == n - 1 or x > nums[r + 1]:
                seg.append(l)
                k = r - l + 1
                s.append(s[-1] + (1 + k) * k // 2)
                l = r + 1
        ans = []
        for l, r in queries:
            # 二分定位查询区间涉及的分段范围 [i, j]
            i = bisect_right(seg, l)
            j = bisect_right(seg, r) - 1
            if i > j:
                k = r - l + 1
                ans.append((1 + k) * k // 2)
            else:
                a = seg[i] - l
                b = r - seg[j] + 1
                # 跨段时累加左残段、中间完整段与右残段答案
                ans.append((1 + a) * a // 2 + s[j] - s[i] + (1 + b) * b // 2)
        return ans
