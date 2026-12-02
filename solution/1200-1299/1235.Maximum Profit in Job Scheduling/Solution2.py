# ============================================================================
# 1235. 规划兼职工作 - 方法二：动态规划 + 二分查找
#
# 【算法思路】
# 将所有兼职工作按结束时间升序排序，定义 dp[i] 表示前 i 份工作中能获得的最大报酬，初始 dp[0] = 0。
# 遍历第 i 份工作（0-based）：若不做，最大报酬为 dp[i]；若做，在前面已排序的工作中二分查找结束时间 <= startTime[i] 的工作数量 j（即首个 endTime > startTime[i] 的下标），最大报酬为 dp[j] + profit[i]。
# 状态转移方程为 dp[i + 1] = max(dp[i], dp[j] + profit[i])，最终返回 dp[n]。
#
# 【图示推演】
# 按结束时间排序: jobs = [(1,3,50), (2,4,10), (3,5,40), (3,6,70)]
# i=0 (1,3,50): j=0 -> dp[1] = max(0, dp[0]+50) = 50
# i=1 (2,4,10): j=0 -> dp[2] = max(50, dp[0]+10) = 50
# i=2 (3,5,40): j=1 -> dp[3] = max(50, dp[1]+40) = 90
# i=3 (3,6,70): j=1 -> dp[4] = max(90, dp[1]+70) = 120
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序与每次状态的二分查找均为 O(n log n)。
# 空间复杂度：O(n)，用于存储排序后的工作数组与 dp 数组。
# ============================================================================

class Solution:
    def jobScheduling(
        self, startTime: list[int], endTime: list[int], profit: list[int]
    ) -> int:
        # 按结束时间升序排序所有兼职工作
        jobs = sorted(zip(endTime, startTime, profit))
        n = len(profit)
        dp = [0] * (n + 1)
        for i, (_, s, p) in enumerate(jobs):
            # 二分查找结束时间 <= 当前开始时间的工作个数 j
            j = bisect_right(jobs, s, hi=i, key=lambda x: x[0])
            # 更新前 i+1 份工作的最大报酬
            dp[i + 1] = max(dp[i], dp[j] + p)
        return dp[n]
