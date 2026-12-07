# ============================================================================
# 4068. 考虑空闲时间的会议最大收益 - 方法一：排序 + 二分 + 动态规划
# 【算法思路】
# 将会议按结束时间升序排序，设 f[i] 为最后选择第 i 场会议时的最大总收益。若前一场选满足 end_j <= start_i 的会议 j，则 f[i] = revenue_i + start_i + max(f[j] - end_j)。
# 维护前缀最大值 preMax[k] = max_{j < k}(f[j] - end_j)。处理第 i 场会议时，二分查找首个结束时间大于 start_i 的位置 j，若存在合法前驱则累加 preMax[j] + start_i，并用 f[i] - end_i 更新 preMax[i + 1]。
# 【图示推演】
# 示例: meetings = [[2, 5, 4], [6, 8, 3]] (已按 end 排序)
# i=0 [2,5,4]: 无合法前驱 -> val = 4, ans = 4, preMax[1] = 4 - 5 = -1
# i=1 [6,8,3]: start=6 >= end_0=5, 二分得 j=1 -> val = 3 + preMax[1] + 6 = 8
# ans = max(4, 8) = 8 (收益 4+3=7 加上空闲 6-5=1) -> 返回 8
# 【复杂度分析】
# 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为会议数量。
# ============================================================================

class Solution:
    def maxEarnings(self, meetings: list[list[int]]) -> int:
        n = len(meetings)
        # 按会议结束时间升序排序
        meetings.sort(key=lambda x: x[1])

        pre_max = [-inf] * (n + 1)
        ans = 0

        for i, (start, end, revenue) in enumerate(meetings):
            val = revenue
            if start >= meetings[0][1]:
                # 二分定位首个结束时间大于 start 的位置 j，取出最优前驱 pre_max[j]
                j = bisect_right(meetings, start, hi=i, key=lambda x: x[1])
                val += pre_max[j] + start

            ans = max(ans, val)
            # 用当前会议的 val - end 更新前缀最大值数组
            pre_max[i + 1] = max(pre_max[i], val - end)

        return ans
