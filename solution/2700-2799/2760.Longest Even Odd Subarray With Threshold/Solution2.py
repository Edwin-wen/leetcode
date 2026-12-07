# ============================================================================
# 2760. 最长奇偶子数组 - 方法二：枚举优化（分组循环）
# 【算法思路】
# 1. 满足奇偶交替且不超过 threshold 的极长合法子数组互不相交：一旦在位置 r 处中断，区间 [l, r - 1] 内部不可能存在更长的合法起点。
# 2. 因此当以 l 为起点向右扩展到第一个不合法位置 r 后，直接令 l = r 跳过已扫描区间，实现单趟线性扫描。
# 【图示推演】
# 例: nums = [3, 2, 5, 4], threshold = 5
# l=0: 3 为奇数 -> l++ 变为 1
# l=1: 2(偶) -> 5(奇) -> 4(偶) -> r=4, ans=3, 直接跳至 l=4 结束
# 最终返回 ans = 3
# 【复杂度分析】
# 时间复杂度：O(n)；空间复杂度：O(1)，其中 n 为数组长度。
# ============================================================================

class Solution:
    def longestAlternatingSubarray(self, nums: list[int], threshold: int) -> int:
        ans, l, n = 0, 0, len(nums)
        while l < n:
            # 检查左端点是否为不超过 threshold 的偶数
            if nums[l] % 2 == 0 and nums[l] <= threshold:
                r = l + 1
                # 向右延伸至第一个不满足奇偶交替或越界的位置 r
                while r < n and nums[r] % 2 != nums[r - 1] % 2 and nums[r] <= threshold:
                    r += 1
                ans = max(ans, r - l)
                # 合法段互不相交，直接将左端点跳至 r 避免重复扫描
                l = r
            else:
                l += 1
        return ans
