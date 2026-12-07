# ============================================================================
# 3250. 单调数组对的数目 I - 方法一：动态规划 + 前缀和优化
# 【算法思路】
# 定义 f[i][j] 表示前 i + 1 个位置构成单调数组对且 arr1[i] = j 的方案数。由 arr1[i-1] <= arr1[i] 和 arr2[i-1] >= arr2[i]，可得上一位取值 j' 需满足 0 <= j' <= min(j, j + nums[i-1] - nums[i])。
# 每层转移前先对上一行 f[i-1] 计算前缀和数组 g，即可在 O(1) 时间内通过 f[i][j] = g[k] 完成状态转移，最终累加最后一行所有合法 j 的方案数。
# 【图示推演】
# 示例: nums = [2, 3, 2]
# i=0: f[0] = [1, 1, 1, 0]
# i=1: g = [1, 2, 3, 3]; nums[0]-nums[1] = -1 -> k = min(j, j-1) = j-1
#   f[1] = [0, g[0]=1, g[1]=2, g[2]=3] = [0, 1, 2, 3]
# i=2: g = [0, 1, 3, 6]; nums[1]-nums[2] = 1 -> k = min(j, j+1) = j
#   f[2][0..2] = [0, 1, 3] -> 总和 = 4
# 【复杂度分析】
# 时间复杂度 O(nm)，空间复杂度 O(nm)，其中 n 为数组长度，m = max(nums)。
# ============================================================================

class Solution:
    def countOfPairs(self, nums: list[int]) -> int:
        mod = 10**9 + 7
        n, m = len(nums), max(nums)
        f = [[0] * (m + 1) for _ in range(n)]
        for j in range(nums[0] + 1):
            f[0][j] = 1
        for i in range(1, n):
            # 计算上一行 DP 状态的前缀和 s，优化转移为 O(1)
            s = list(accumulate(f[i - 1]))
            for j in range(nums[i] + 1):
                # 由 arr1 非递减与 arr2 非递增共同确定上一位上界 k
                k = min(j, j + nums[i - 1] - nums[i])
                if k >= 0:
                    f[i][j] = s[k] % mod
        return sum(f[-1][: nums[-1] + 1]) % mod
