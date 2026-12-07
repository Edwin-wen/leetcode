# ============================================================================
# 3251. 单调数组对的数目 II - 方法一：动态规划 + 前缀和优化
# 【算法思路】
# 设 f[i][j] 表示构造前 i+1 个位置且 arr1[i] = j 时的单调数组对数目。由 arr1[i-1] <= arr1[i] 得 j' <= j，由 arr2[i-1] >= arr2[i] 即 nums[i-1] - j' >= nums[i] - j 得 j' <= j + nums[i-1] - nums[i]。
# 综合两约束得 j' <= k = min(j, j + nums[i-1] - nums[i])。对上一行 f[i-1] 预处理前缀和 g，即可 O(1) 转移 f[i][j] = g[k]（k >= 0）。
# 【图示推演】
# 以 nums = [2, 3, 2] 为例：
# i=0 (nums[0]=2): f[0] = [1, 1, 1, 0]
# i=1 (nums[1]=3): 前缀和 g = [1, 2, 3, 3]，k = min(j, j-1) = j-1 -> f[1] = [0, 1, 2, 3]
# i=2 (nums[2]=2): 前缀和 g = [0, 1, 3, 6]，k = min(j, j+1) = j -> f[2] = [0, 1, 3, 0]
# 答案 = sum(f[2][0..2]) = 0 + 1 + 3 = 4。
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
            # 预处理上一行 DP 状态的前缀和
            s = list(accumulate(f[i - 1]))
            for j in range(nums[i] + 1):
                # 计算前驱状态上界 k 并 O(1) 转移
                k = min(j, j + nums[i - 1] - nums[i])
                if k >= 0:
                    f[i][j] = s[k] % mod
        return sum(f[-1][: nums[-1] + 1]) % mod
