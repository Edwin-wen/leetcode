# ============================================================================
# 63. 不同路径 II - 方法二：动态规划
#
# 【算法思路】
# 定义 f[i][j] 表示从左上角 (0, 0) 走到 (i, j) 的路径数。
# 第一列和第一行各自只能沿单一方向到达，一旦遇到障碍物，该格及其后续边界格均不可达（保持为 0）。
# 对于内部格子，若 obstacleGrid[i][j] == 0，则 f[i][j] = f[i - 1][j] + f[i][j - 1]；否则路径数为 0。
#
# 【图示推演】
# 以 obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]] 为例：
# 1. 边界初始化：        2. 填内部表（遇到 1 保持 0）：
#    1  1  1                1  1  1
#    1  0  .       ==>      1  0  1
#    1  .  .                1  1  2  => 返回 f[2][2] = 2
#
# 【复杂度分析】
# 时间复杂度：O(mn)；空间复杂度：O(mn)。
# ============================================================================

class Solution:
    def uniquePathsWithObstacles(self, obstacleGrid: list[list[int]]) -> int:
        m, n = len(obstacleGrid), len(obstacleGrid[0])
        f = [[0] * n for _ in range(m)]
        # 第一列遇障碍前路径数为 1，遇障碍即截断
        for i in range(m):
            if obstacleGrid[i][0] == 1:
                break
            f[i][0] = 1
        # 第一行遇障碍前路径数为 1，遇障碍即截断
        for j in range(n):
            if obstacleGrid[0][j] == 1:
                break
            f[0][j] = 1
        for i in range(1, m):
            for j in range(1, n):
                # 仅空位参与状态转移，障碍格保持为 0
                if obstacleGrid[i][j] == 0:
                    f[i][j] = f[i - 1][j] + f[i][j - 1]
        return f[-1][-1]
