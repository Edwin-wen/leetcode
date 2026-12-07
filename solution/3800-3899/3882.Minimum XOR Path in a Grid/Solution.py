# ============================================================================
# 3882. 网格图中最小异或路径 - 方法一：动态规划
# 【算法思路】
# 按位异或不满足最优子结构，需记录到达每个格子时所有可能出现的路径异或值。设 mx 为大于网格最大值的最小 2 的幂，定义 f[i][j][k] 表示能否从 (0, 0) 走到 (i, j) 且路径异或和为 k。
# 按行优先顺序枚举格子 (i, j)（值 x）和异或值 k，由于 (k ^ x) ^ x = k，只需检查上方 f[i-1][j][k^x] 或左方 f[i][j-1][k^x] 是否可达；最终取 f[m-1][n-1] 中最小的可达 k。
# 【图示推演】
# 以 grid = [[1, 2], [3, 4]] 为例（最大值 4 -> mx = 8）：
#   (0,0): f[0][0][1] = true
#   (0,1): x=2 -> 由 (0,0) 异或 2 得 k=3 可达；(1,0): x=3 -> 由 (0,0) 异或 3 得 k=2 可达
#   (1,1): x=4 -> 由上(3^4=7)与左(2^4=6)转移，最小可达异或值为 6
# 【复杂度分析】
# 时间复杂度：O(m * n * mx)，空间复杂度：O(m * n * mx)，其中 mx <= 1024。
# ============================================================================

class Solution:
    def minCost(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        # 计算路径异或值的上界 mx（大于最大格值的最小 2 的幂）
        mx = 1 << (max(max(row) for row in grid)).bit_length()
        f = [[[False] * mx for _ in range(n)] for _ in range(m)]
        f[0][0][grid[0][0]] = True
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if i > 0 or j > 0:
                    for k in range(mx):
                        # 从正上方或正左方格子转移到当前异或值 k
                        if i > 0 and f[i - 1][j][k ^ x]:
                            f[i][j][k] = True
                        if j > 0 and f[i][j - 1][k ^ x]:
                            f[i][j][k] = True
        # 从小到大返回终点首个可达的异或值
        return next(k for k in range(mx) if f[m - 1][n - 1][k])
