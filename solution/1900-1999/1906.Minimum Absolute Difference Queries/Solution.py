# ============================================================================
# 1906. 查询差绝对值的最小值 - 方法一：值域前缀和
#
# 【算法思路】
# 注意到元素值域非常小（1 <= nums[i] <= 100），可以预处理二维前缀和 preSum[i][v]，表示 nums 前 i 个元素中数值 v 出现的次数。
# 回答查询 [left, right] 时，按值域 j = 1..100 从小到大遍历：若 preSum[right + 1][j] > preSum[left][j]，说明数值 j 在该子数组中至少出现一次。
# 记录上一个出现的数值 last，相邻两个出现值的差 j - last 的最小值即为答案；若区间内不同值少于 2 个则返回 -1。
#
# 【图示推演】
# 示例: nums = [1, 3, 4, 8], query = [0, 3]
# 扫描 j=1..100，在 [0,3] 中出现过的值依次为: 1, 3, 4, 8
# 相邻差值: 3-1=2, 4-3=1, 8-4=4 -> 最小差绝对值 = 1
#
# 【复杂度分析】
# - 时间复杂度：O((m + q) * C)，其中 m 为 nums 长度，q 为查询数，C = 100 为值域大小。
# - 空间复杂度：O(m * C)，用于存储值域前缀和数组。
# ============================================================================

class Solution:
    def minDifference(self, nums: list[int], queries: list[list[int]]) -> list[int]:
        m, n = len(nums), len(queries)
        pre_sum = [[0] * 101 for _ in range(m + 1)]
        for i in range(1, m + 1):
            for j in range(1, 101):
                t = 1 if nums[i - 1] == j else 0
                # 预处理每个数值 1..100 的前缀出现次数
                pre_sum[i][j] = pre_sum[i - 1][j] + t

        ans = []
        for i in range(n):
            left, right = queries[i][0], queries[i][1] + 1
            t = inf
            last = -1
            for j in range(1, 101):
                # 判断数值 j 在查询区间内是否至少出现一次
                if pre_sum[right][j] - pre_sum[left][j] > 0:
                    if last != -1:
                        # 更新相邻两个出现值的最小差值
                        t = min(t, j - last)
                    last = j
            if t == inf:
                t = -1
            ans.append(t)
        return ans
