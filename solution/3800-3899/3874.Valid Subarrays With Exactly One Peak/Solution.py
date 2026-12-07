# ============================================================================
# 3874. 具有恰好一个峰值的有效子数组 - 方法一：枚举峰值贡献
#
# 【算法思路】
# 首先线性扫描数组，收集所有满足 nums[i] > nums[i - 1] 且 nums[i] > nums[i + 1] 的峰值下标存入列表 peaks。
# 对于第 j 个峰值 p = peaks[j]，要使子数组 [l, r] 恰好包含 p 这一个峰值且距 p 不超过 k：
# 1. 左端点 l 最小为 max(p - k, 0)，若存在前一个峰值 peaks[j - 1]，则 l 至少为 peaks[j - 1] + 1；
# 2. 右端点 r 最大为 min(p + k, n - 1)，若存在后一个峰值 peaks[j + 1]，则 r 至多为 peaks[j + 1] - 1。
# 因此以 p 为唯一峰值的合法子数组数量为 (p - leftMin + 1) * (rightMax - p + 1)，对所有峰值累加即可。
#
# 【图示推演】
# 示例: nums = [4, 3, 5, 1], k = 2
#   唯一峰值: p = 2 (nums[2] = 5)
#   leftMin = max(2 - 2, 0) = 0 -> 左端点可选 {0, 1, 2} 共 3 种
#   rightMax = min(2 + 2, 3) = 3 -> 右端点可选 {2, 3} 共 2 种
#   以 p=2 为唯一峰值的合法子数组数 = 3 * 2 = 6
#
# 【复杂度分析】
# 时间复杂度：O(n)，扫描找峰值与遍历峰值列表均为线性。
# 空间复杂度：O(n)，用于存储所有峰值下标。
# ============================================================================

class Solution:
    def validSubarrays(self, nums: list[int], k: int) -> int:
        n = len(nums)
        peaks = []
        for i in range(1, n - 1):
            # 收集所有满足峰值条件的下标
            if nums[i] > nums[i - 1] and nums[i] > nums[i + 1]:
                peaks.append(i)

        ans = 0
        for j, p in enumerate(peaks):
            left_min = max(p - k, 0)
            if j > 0:
                # 左端点不能触及前一个峰值
                left_min = max(left_min, peaks[j - 1] + 1)

            right_max = min(p + k, n - 1)
            if j < len(peaks) - 1:
                # 右端点不能触及后一个峰值
                right_max = min(right_max, peaks[j + 1] - 1)

            # 累加当前峰值作为唯一峰值时的合法子数组数
            ans += (p - left_min + 1) * (right_max - p + 1)
        return ans
