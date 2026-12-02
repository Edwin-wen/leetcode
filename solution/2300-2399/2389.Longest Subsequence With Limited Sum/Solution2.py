# ============================================================================
# 2389. 和有限的最长子序列 - 方法二：排序 + 离线查询 + 双指针
# 【算法思路】
# 将 nums 升序排序，同时将查询下标数组 idx 按 queries[i] 升序排列，实现离线查询。
# 维护已选元素和 s 与个数 j，按查询上限从小到大遍历 idx，单调向右累加 nums[j] 直到 s + nums[j] > queries[i]，记录 ans[i] = j。
# 【图示推演】
# 以 nums = [4, 5, 2, 1], queries = [10, 3, 21] 为例：
#   nums 排序得 [1, 2, 4, 5]，idx 按 queries 排序得 [1(q=3), 0(q=10), 2(q=21)]
#   处理 q=3 : j 推进到 2 (s=3)  -> ans[1] = 2
#   处理 q=10: j 推进到 3 (s=7)  -> ans[0] = 3
#   处理 q=21: j 推进到 4 (s=12) -> ans[2] = 4
# 【复杂度分析】
# 时间复杂度：O(n log n + m log m)，排序 nums 与查询下标，双指针扫描为 O(n + m)。
# 空间复杂度：O(m)，用于存储查询下标数组 idx。
# ============================================================================

class Solution:
    def answerQueries(self, nums: list[int], queries: list[int]) -> list[int]:
        nums.sort()
        m = len(queries)
        ans = [0] * m
        # 离线按查询上限对下标排序
        idx = sorted(range(m), key=lambda i: queries[i])
        s = j = 0
        for i in idx:
            # 双指针单调右移，尽可能多地累加最小元素
            while j < len(nums) and s + nums[j] <= queries[i]:
                s += nums[j]
                j += 1
            ans[i] = j
        return ans
