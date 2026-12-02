# ============================================================================
# 2132. 用邮票贴满网格图 - 方法一：二维前缀和 + 二维差分
# 【算法思路】
# 先构造二维前缀和数组 s，以便 O(1) 查询任意大小为 stampHeight x stampWidth 的子矩阵内是否存在被占据的格子（1）。
# 枚举所有不越界的邮票左上角 (i, j)，若该区域内 1 的数量为 0，则贪心贴上一张邮票，并用二维差分数组 d 在 O(1) 内将该区域覆盖次数 +1；最后对 d 求二维前缀和还原每个格子的覆盖次数，若存在空格子覆盖次数为 0 则返回 false。
# 【图示推演】
# 以 5x4 网格 (首列全 1，其余全 0) 和 4x3 邮票为例：
#   前缀和判定: (1,2)..(4,4) 和为 0 -> 差分标记覆盖区域 1
#               (2,2)..(5,4) 和为 0 -> 差分标记覆盖区域 2
#   还原差分矩阵: 所有 0 格子覆盖次数均 >= 1 -> 返回 true
# 【复杂度分析】
# 时间复杂度：O(m * n)，空间复杂度：O(m * n)，其中 m 和 n 分别为网格的行数和列数。
# ============================================================================

class Solution:
    def possibleToStamp(
        self, grid: list[list[int]], stampHeight: int, stampWidth: int
    ) -> bool:
        m, n = len(grid), len(grid[0])
        s = [[0] * (n + 1) for _ in range(m + 1)]
        for i, row in enumerate(grid, 1):
            for j, v in enumerate(row, 1):
                # 构建二维前缀和数组 s，用于 O(1) 查询子矩阵内 1 的数量
                s[i][j] = s[i - 1][j] + s[i][j - 1] - s[i - 1][j - 1] + v
        d = [[0] * (n + 2) for _ in range(m + 2)]
        for i in range(1, m - stampHeight + 2):
            for j in range(1, n - stampWidth + 2):
                x, y = i + stampHeight - 1, j + stampWidth - 1
                # 若当前邮票区域全为 0，则通过二维差分数组 d 将该区域覆盖次数 +1
                if s[x][y] - s[x][j - 1] - s[i - 1][y] + s[i - 1][j - 1] == 0:
                    d[i][j] += 1
                    d[i][y + 1] -= 1
                    d[x + 1][j] -= 1
                    d[x + 1][y + 1] += 1
        for i, row in enumerate(grid, 1):
            for j, v in enumerate(row, 1):
                # 还原二维差分数组，检查是否所有空格子都至少被覆盖一次
                d[i][j] += d[i - 1][j] + d[i][j - 1] - d[i - 1][j - 1]
                if v == 0 and d[i][j] == 0:
                    return False
        return True
