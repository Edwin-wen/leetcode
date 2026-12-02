# ============================================================================
# 1498. 满足条件的子序列数目 - 方法一：排序 + 二分查找
# 【算法思路】
# 子序列是否合法仅取决于其最小值与最大值之和，因此排序不改变满足条件的子序列数目。
# 预处理 2 的幂次数组 f。排序后枚举最小值 nums[i]（需满足 2 * nums[i] <= target），二分找到满足 nums[j] <= target - nums[i] 的最大下标 j，区间 (i, j] 中每个元素可选可不选，共贡献 2^(j - i) 个子序列。
# 【图示推演】
# nums = [3, 5, 6, 7], target = 9
# i=0(3): 需 <= 6 -> 最大 j=2(6), 贡献 2^(2-0) = 4 ([3],[3,5],[3,6],[3,5,6])
# i=1(5): 5 * 2 = 10 > 9 -> 提前终止循环
# 总计返回 4
# 【复杂度分析】
# 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组长度。
# ============================================================================

class Solution:
    def numSubseq(self, nums: list[int], target: int) -> int:
        mod = 10**9 + 7
        nums.sort()
        n = len(nums)
        f = [1] + [0] * n
        for i in range(1, n + 1):
            # 预处理 2^i mod (10^9 + 7)
            f[i] = f[i - 1] * 2 % mod
        ans = 0
        for i, x in enumerate(nums):
            if x * 2 > target:
                break
            # 二分找出满足 nums[j] <= target - x 的最大下标 j
            j = bisect_right(nums, target - x, i + 1) - 1
            ans = (ans + f[j - i]) % mod
        return ans
