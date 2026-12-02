# ============================================================================
# 1770. 执行乘法运算的最大分数 - 方法一：记忆化搜索
#
# 【算法思路】
# 每步只能从 nums 头部或尾部取一个元素与 multipliers[k] 相乘。设已从头部取了 i 个、从尾部取了 j 个，则当前步数 k = i + j。
# 定义 dfs(i, j) 表示在已取前 i 个和后 j 个的局面下，剩余操作能获得的最大分数。
# 转移为取头部 nums[i] 或取尾部 nums[n - 1 - j] 两种选择的最大值，配合二维数组 f 记忆化避免重复计算。
#
# 【图示推演】
# 以 nums = [1, 2, 3], multipliers = [3, 2, 1] 为例 (n=3, m=3)：
#   dfs(0,0), k=0: max(1*3 + dfs(1,0), 3*3 + dfs(0,1))
#   dfs(0,1), k=1: max(1*2 + dfs(1,1), 2*2 + dfs(0,2)) = 4 + 1 = 5
#   dfs(0,2), k=2: max(1*1 + 0, 1*1 + 0) = 1
#   故 dfs(0,0) = 9 + 5 = 14
#
# 【复杂度分析】
# 时间复杂度：O(m^2)，状态 (i, j) 满足 i + j < m，共 O(m^2) 个状态，每状态转移 O(1)。
# 空间复杂度：O(m^2)，用于记忆化表与递归调用栈。
# ============================================================================

class Solution:
    def maximumScore(self, nums: list[int], multipliers: list[int]) -> int:
        @cache
        def f(i, j, k):
            # 边界条件：已完成 m 次乘法操作返回 0
            if k >= m or i >= n or j < 0:
                return 0
            # 分别尝试选取左端 nums[i] 或右端 nums[j] 并取最大得分
            a = f(i + 1, j, k + 1) + nums[i] * multipliers[k]
            b = f(i, j - 1, k + 1) + nums[j] * multipliers[k]
            return max(a, b)

        n = len(nums)
        m = len(multipliers)
        return f(0, n - 1, 0)
