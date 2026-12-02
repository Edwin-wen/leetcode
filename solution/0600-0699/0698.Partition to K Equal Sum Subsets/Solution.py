# ============================================================================
# 698. 划分为k个相等的子集 - 方法一：DFS + 剪枝
#
# 【算法思路】
# 若所有元素之和不能被 k 整除，则必然无法划分，直接返回 false；否则每个子集的目标和为 s = sum(nums) / k。
# 构造长度为 k 的桶和数组 cur[0..k-1] 记录每个子集当前已填入的数字之和。先将 nums 按降序排列，大数字优先放置，能更早触发超界剪枝。
# 递归分配第 i 个数字时枚举目标桶 j：若 cur[j] == cur[j - 1]，说明第 j 个桶与前一个桶当前状态完全对称，跳过以避免重复搜索；将 nums[i] 试放入桶 j，若 cur[j] <= s 则继续递归，失败则回溯减去 nums[i]。
#
# 【图示推演】
# 示例：nums = [4, 3, 2, 3, 5, 2, 1], k = 4 -> 总和 20, s = 5
# 降序排列：[5, 4, 3, 3, 2, 2, 1]
#   放 5 -> cur=[5, 0, 0, 0]
#   放 4 -> j=0 超 5；j=1 可放 -> cur=[5, 4, 0, 0]（跳过相同 0 桶）
#   放 3 -> j=2 可放 -> cur=[5, 4, 3, 0]
#   放 3 -> j=3 可放 -> cur=[5, 4, 3, 3]
#   放 2, 2, 1 依次补满 -> cur=[5, 5, 5, 5] -> 返回 true
#
# 【复杂度分析】
# - 时间复杂度：O(k^n)，受对称性剪枝与降序超界剪枝优化，实际远小于最坏指数级，其中 n <= 16。
# - 空间复杂度：O(n + k)，桶数组 cur 占 O(k)，递归调用栈深度为 O(n)。
# ============================================================================

class Solution:
    def canPartitionKSubsets(self, nums: list[int], k: int) -> bool:
        def dfs(i: int) -> bool:
            if i == len(nums):
                return True
            for j in range(k):
                # 对称性剪枝：与前一个桶容量相同时跳过当前选择
                if j and cur[j] == cur[j - 1]:
                    continue
                cur[j] += nums[i]
                # 试放入桶 j，不超过目标和 s 则递归分配下一个数
                if cur[j] <= s and dfs(i + 1):
                    return True
                cur[j] -= nums[i]
            return False

        # 计算每组目标和 s，若不能整除则直接返回 False
        s, mod = divmod(sum(nums), k)
        if mod:
            return False
        cur = [0] * k
        # 降序排列使大数优先占据桶空间，加速剪枝
        nums.sort(reverse=True)
        return dfs(0)
