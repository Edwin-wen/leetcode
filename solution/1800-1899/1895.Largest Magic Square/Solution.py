# ============================================================================
# 1895. 最大的幻方 - 方法一：行列前缀和 + 从大到小枚举
#
# 【算法思路】
# 预处理每行的前缀和 rowsum 与每列的前缀和 colsum，以便 O(1) 查询任意子方阵中单行或单列的元素和。
# 从最大可能边长 k = min(m, n) 向下枚举到 2，遍历所有 k x k 子方阵的左上角 (i, j)，调用 check 依次验证所有行和、所有列和以及主副两条对角线和是否都等于第一行和。
# 一旦找到合法幻方立即返回当前 k；若均不满足，任意 1 x 1 格子都是幻方，返回 1。
#
# 【图示推演】
# 示例: grid = [[7,1,4,5,6],[2,5,1,6,4],[1,5,4,3,2],[1,2,7,3,4]]
# 枚举 k=4: 无合法幻方
# 枚举 k=3, 左上角 (1,1) 子阵 [[5,1,6],[5,4,3],[2,7,3]]:
#   行和均=12, 列和均=12, 主对角5+4+3=12, 副对角6+4+2=12 -> 返回 3
#
# 【复杂度分析】
# - 时间复杂度：O(m * n * min(m, n)^2)，其中 m、n 为矩阵行列数。
# - 空间复杂度：O(m * n)，用于存储行、列前缀和矩阵。
# ============================================================================

class Solution:
    def largestMagicSquare(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        rowsum = [[0] * (n + 1) for _ in range(m + 1)]
        colsum = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                # 预处理行前缀和 rowsum 与列前缀和 colsum
                rowsum[i][j] = rowsum[i][j - 1] + grid[i - 1][j - 1]
                colsum[i][j] = colsum[i - 1][j] + grid[i - 1][j - 1]

        def check(x1, y1, x2, y2):
            # 以子方阵首行和为基准，校验各行、各列与两条对角线
            val = rowsum[x1 + 1][y2 + 1] - rowsum[x1 + 1][y1]
            for i in range(x1 + 1, x2 + 1):
                if rowsum[i + 1][y2 + 1] - rowsum[i + 1][y1] != val:
                    return False
            for j in range(y1, y2 + 1):
                if colsum[x2 + 1][j + 1] - colsum[x1][j + 1] != val:
                    return False
            s, i, j = 0, x1, y1
            while i <= x2:
                s += grid[i][j]
                i += 1
                j += 1
            if s != val:
                return False
            s, i, j = 0, x1, y2
            while i <= x2:
                s += grid[i][j]
                i += 1
                j -= 1
            if s != val:
                return False
            return True

        # 从最大可能边长向下枚举，首次通过校验即返回 k
        for k in range(min(m, n), 1, -1):
            i = 0
            while i + k - 1 < m:
                j = 0
                while j + k - 1 < n:
                    i2, j2 = i + k - 1, j + k - 1
                    if check(i, j, i2, j2):
                        return k
                    j += 1
                i += 1
        return 1
