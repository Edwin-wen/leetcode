# ============================================================================
# 1191. K 次串联后最大子数组之和 - 方法一：前缀和 + 分类讨论
# 【题目描述】
# 给定一个整数数组 arr 和一个整数 k ，通过重复 k 次来修改数组。
#
# 例如，如果 arr = [1, 2] ， k = 3 ，那么修改后的数组将是 [1, 2, 1, 2, 1, 2] 。
#
# 返回修改后的数组中的最大的子数组之和。注意，子数组长度可以是 0，在这种情况下它的总和也是 0。
#
# 由于 结果可能会很大，需要返回结果对 10^9 + 7 取 模。
#
# 示例 1：
#
# 输入：arr = [1,2], k = 3
# 输出：9
#
# 示例 2：
#
# 输入：arr = [1,-2,1], k = 5
# 输出：2
#
# 示例 3：
#
# 输入：arr = [-1,-2], k = 7
# 输出：0
#
# 提示：
#
# - 1 <= arr.length <= 10^5
#
# - 1 <= k <= 10^5
#
# - -10^4 <= arr[i] <= 10^4
#
# 【算法思路】
# 1. 遍历单份数组 arr，同步维护总和 s、最大前缀和 mxPre、最小前缀和 miPre 以及单份内的最大子数组和 mxSub = max(s - miPre)。
# 2. 若 k == 1，直接返回 mxSub；若 k >= 2，横跨两份的最大子数组和为 mxSuf + mxPre（其中最大后缀和 mxSuf = s - miPre）；若总和 s > 0，还可在中间夹入 (k - 2) 个整段，取最大值后对 10^9 + 7 取模。
# 【图示推演】
# arr = [1, -2, 1], k = 5
# 单份扫描: s = 0, mxPre = 1, miPre = -1, mxSub = 1
# 最大后缀: mxSuf = s - miPre = 0 - (-1) = 1
# k >= 2 跨两段: mxSuf + mxPre = 1 + 1 = 2; s = 0 不加中间段 -> 答案 2
# 【复杂度分析】
# 时间复杂度：O(n)，仅遍历一次 arr；空间复杂度：O(1)。
# ============================================================================

class Solution:
    def kConcatenationMaxSum(self, arr: list[int], k: int) -> int:
        s = mx_pre = mi_pre = mx_sub = 0
        for x in arr:
            s += x
            mx_pre = max(mx_pre, s)
            mi_pre = min(mi_pre, s)
            # 通过前缀和与最小前缀和之差维护单份最大子数组和
            mx_sub = max(mx_sub, s - mi_pre)
        ans = mx_sub
        mod = 10**9 + 7
        if k == 1:
            return ans % mod
        # 最大后缀和等于总和减去最小前缀和
        mx_suf = s - mi_pre
        ans = max(ans, mx_pre + mx_suf)
        if s > 0:
            # 整段和为正时，中间累加 k - 2 个整段
            ans = max(ans, (k - 2) * s + mx_pre + mx_suf)
        return ans % mod
